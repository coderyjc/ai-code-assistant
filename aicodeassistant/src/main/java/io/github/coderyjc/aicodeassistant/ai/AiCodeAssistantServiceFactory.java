package io.github.coderyjc.aicodeassistant.ai;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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

    @Bean
    public AiCodeAssistantService aiCodeAssistantService() {
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        AiCodeAssistantService aiCodeAssistantService = AiServices.builder(AiCodeAssistantService.class)
                .chatModel(qwenChatModel)
                .chatMemory(chatMemory)
                .build();
        return aiCodeAssistantService;
    }
}
