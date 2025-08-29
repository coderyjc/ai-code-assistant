package io.github.coderyjc.aicodeassistant.ai;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import io.github.coderyjc.aicodeassistant.ai.tools.ObsidianDataviewTool;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * ClassName: AiCodeAssistantServiceFactory
 * Package: io.github.coderyjc.aicodeassistant.ai
 * Description:
 *
 * @Author Yan Jingcun
 * @Create 2025/8/28 10:09
 * @Version 1.0
 */
@Configuration
public class AiCodeAssistantServiceFactory {

    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private EmbeddingModel qwenEmbeddingModel;

    @Resource
    private EmbeddingStore<TextSegment> embeddingStore;

    @Bean
    public AiCodeAssistantService aiCodeAssistantService() {
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
//        [====RAG====]
//        1. 加载文档
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("src/main/resources/docs");
//        2 切割文档, max: 1000char, overlap max: 200char
        DocumentByParagraphSplitter paragraphSplitter = new DocumentByParagraphSplitter(1000, 200);
//        3. 自定义文档加载器
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(paragraphSplitter)
//                每个textSegment添加文档名称
                .textSegmentTransformer(textSegment -> TextSegment.from(
                        textSegment.metadata().getString("file_name") + "\n" + textSegment.text(),
                        textSegment.metadata()
                ))
//                使用指定的向量模型
                .embeddingModel(qwenEmbeddingModel)
                .embeddingStore(embeddingStore)
                .build();
        ingestor.ingest(documents);
//        4.自定义内容查询器
        ContentRetriever contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(qwenEmbeddingModel)
                .maxResults(5) // 最多5个检索结果
                .minScore(0.75) // 过滤掉分数小于0.75的结果
                .build();
//        构造AI service
        AiCodeAssistantService aiCodeAssistantService = AiServices.builder(AiCodeAssistantService.class)
                .chatModel(qwenChatModel)
                .chatMemory(chatMemory)
                .contentRetriever(contentRetriever) // RAG
                .tools(new ObsidianDataviewTool()) // 工具调用
                .build();
        return aiCodeAssistantService;
    }

}