package io.github.coderyjc.aicodeassistant.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiCodeAssistantTest {

    @Resource
    private AiCodeAssistant aiCodeAssistant;

    @Test
    void chat() {
        aiCodeAssistant.chat("hello");
    }
}
