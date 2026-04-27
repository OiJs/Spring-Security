package com.nhnacademy.securityexerise.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TelegramMessageRequest {
    @JsonProperty("chat_id")
    private String chatId;
    private String text;
}