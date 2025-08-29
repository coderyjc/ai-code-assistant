package io.github.coderyjc.aicodeassistant.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * ClassName: AiCodeAssistantServiceTest
 * Package: io.github.coderyjc.aicodeassistant.ai
 * Description:
 *
 * @Author Jingcun Yan
 * @Create 2025/8/28 10:12
 * @Version 1.0
 */
@SpringBootTest
public class AiCodeAssistantServiceTest {

    @Resource
    private AiCodeAssistantService aiCodeAssistantService;

    @Test
    void chat() {
        String result = aiCodeAssistantService.chat("你好，你是什么模型？");
        System.out.println(result);
    }

    @Test
    void chatWithMemory() {
        String result = aiCodeAssistantService.chat("Hello, I am coderyan!");
        System.out.println(result);
        result = aiCodeAssistantService.chat("Hey, Who am I?");
        System.out.println(result);
    }

    @Test
    void chatForReport() {
        String userMessage = "你好，请为我定制一份学习SpringCloud的学习路线";
        AiCodeAssistantService.Report report = aiCodeAssistantService.chatForReport(userMessage);
        System.out.println(report);
    }

    @Test
    void chatWithRAG() {
        String result = aiCodeAssistantService.chat("为我列举Obsidian的Dataview有哪些查询类型？");
        System.out.println(result);
    }

    @Test
    void chatWithTools() {
        String result = aiCodeAssistantService.chat("为我列举Dataview的函数集合");
        System.out.println(result);
    }

    @Test
    void chatWithMcp(){
        String result = aiCodeAssistantService.chat("Obsidian的Dataview函数比原生的js有什么优势?");
        System.out.println(result);
    }
}
