package io.github.coderyjc.aicodeassistant.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import reactor.core.publisher.Flux;

import java.util.List;


/**
 * ClassName: AiCodeAssistantService
 * Package: io.github.coderyjc.aicodeassistant.ai
 * Description:
 *
 * @Author Yan Jingcun
 * @Create 2025/8/28 10:02
 * @Version 1.0
 */
//@AiService
// 改成手动创建，更加灵活
public interface AiCodeAssistantService {

    @SystemMessage(fromResource =  "system_prompt.txt")
    String chat(String userMessage);

    @SystemMessage(fromResource =  "system_prompt.txt")
    Report chatForReport(String userMessage);
//    学习报告
    record Report(String name, List<String> suggestionList) {}

    @SystemMessage(fromResource = "system_prompt.txt")
    Result<String> chatWithRag(String userMessage);

//    流式对话
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String userMessage);
}
