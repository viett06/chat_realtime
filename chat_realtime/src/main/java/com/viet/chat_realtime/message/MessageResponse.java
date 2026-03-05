package com.viet.chat_realtime.message;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MessageResponse {

    private Long id;
    private String content;
    private MessageType type;
    private MessageState messageState;
    private String senderId;
    private String receiverId;
    private LocalDateTime createAt;
    private byte[] media;
}
