package com.yang.mydemo.controller;

import com.yang.mydemo.config.AiConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController("/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiConfig aiConfig;

//    @GetMapping("/chat")
//    public String chat(@RequestParam(name = "message",defaultValue = "你是谁") String message) {
//        ChatModel chatModel = DashScopeChatModel.builder()
//                .dashScopeApi(aiConfig.dashScopeApi())
//                .build();
//        return chatModel.call(message);
//    }


}
