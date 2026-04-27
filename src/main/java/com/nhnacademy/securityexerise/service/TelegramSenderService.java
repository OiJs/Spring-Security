package com.nhnacademy.securityexerise.service;

import com.nhnacademy.securityexerise.model.TelegramMessageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class TelegramSenderService implements SendService{
    private final RestTemplate restTemplate = new RestTemplate();
    private final String botToken = "8433605880:AAHw4WZobE5L-x1gMZuiTMMqSAlJhEm37fM";
    private final String chatId = "8576633958";

    @Override
    public void send(String message) {

        String url = "https://api.telegram.org/bot" + botToken + "/sendMessage";

        TelegramMessageRequest request = new TelegramMessageRequest(chatId, message);

        try {
            restTemplate.postForEntity(url, request, String.class);
        } catch (RestClientException e) {
            System.err.println("전송 실패");
        }

    }
}
