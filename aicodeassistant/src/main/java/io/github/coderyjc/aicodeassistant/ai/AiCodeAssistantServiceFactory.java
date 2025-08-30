package io.github.coderyjc.aicodeassistant.ai;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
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
    private ChatModel myQwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;

    @Resource
    private McpToolProvider mcpToolProvider;

    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    @Bean
    public AiCodeAssistantService aiCodeAssistantService() {
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
//        构造AI service
        AiCodeAssistantService aiCodeAssistantService = AiServices.builder(AiCodeAssistantService.class)
                .chatModel(myQwenChatModel)
                .streamingChatModel(qwenStreamingChatModel)
                .chatMemory(chatMemory)
                .chatMemoryProvider(memoryId ->
                        MessageWindowChatMemory.withMaxMessages(10)) // 每个会话独立存储
                .contentRetriever(contentRetriever) // RAG
                .tools(new ObsidianDataviewTool()) // 工具调用
                .toolProvider(mcpToolProvider) // MCP
                .build();
        return aiCodeAssistantService;
    }



}