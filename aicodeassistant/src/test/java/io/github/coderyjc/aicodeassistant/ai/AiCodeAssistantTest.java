package io.github.coderyjc.aicodeassistant.ai;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiCodeAssistantTest {

    @Resource
    private AiCodeAssistant aiCodeAssistant;

    @Test
    void chat() {
        aiCodeAssistant.chat("你好，你是谁？");
    }

    @Test
    void chatWithMessage(){
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("https://www.codefather.cn/logo.png")
        );
        aiCodeAssistant.chatWithMessage(userMessage);
    }
}
