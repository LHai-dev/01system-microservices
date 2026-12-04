package com.mptc.traning.ecommerce.notification.controller;

import apache.rocketmq.v2.Message;
import com.mptc.traning.ecommerce.notification.dto.NotificationDto;
import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.common.message.MessageConst;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final RocketMQTemplate rocketMQTemplate;

    @PostMapping
    public NotificationDto send(@RequestBody NotificationDto notificationDto) {
        notificationDto.setKey(UUID.randomUUID().toString());

        NotificationDto.builder().key(notificationDto.getKey()).message(notificationDto.getMessage()).build();
        var message = MessageBuilder.withPayload(notificationDto)
                .setHeader(MessageConst.PROPERTY_KEYS, notificationDto.getKey())
                .setHeader(MessageConst.PROPERTY_TAGS, "created")
                .build();
        rocketMQTemplate.syncSend("ecommerce_notification:created", message);
        return notificationDto;
    }

}
