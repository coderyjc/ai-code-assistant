package io.github.coderyjc.aicodeassistant.ai;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;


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
}
