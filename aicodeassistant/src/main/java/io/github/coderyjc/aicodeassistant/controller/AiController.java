package io.github.coderyjc.aicodeassistant.controller;

import io.github.coderyjc.aicodeassistant.ai.AiCodeAssistantService;
import jakarta.annotation.Resource;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * ClassName: AiController
 * Package: io.github.coderyjc.aicodeassistant.controller
 * Description:
 *
 * @Author Jingcun Yan
 * @Create 2025/8/30 10:41
 * @Version 1.0
 */

@RestController
@RequestMapping("/ai")
public class AiController {

    @Resource
    private AiCodeAssistantService aiCodeAssistantService;

    @GetMapping("/chat")
    public Flux<ServerSentEvent<String>> chat(int memoryId, String message) {
        return aiCodeAssistantService.chatStream(memoryId, message)
                .map(chunk -> ServerSentEvent.<String>builder()
                        .data(chunk)
                        .build());
    }


}