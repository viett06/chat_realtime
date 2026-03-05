package com.viet.chat_realtime.chat;

import com.viet.chat_realtime.common.BaseAuditingEntity;
import com.viet.chat_realtime.message.Message;

import com.viet.chat_realtime.message.MessageState;
import com.viet.chat_realtime.message.MessageType;
import com.viet.chat_realtime.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "chat")
@NamedQuery(name = ChatConstants.FIND_CHAT_BY_SENDER_ID,
        query = "SELECT DISTINCT c FROM Chat c WHERE c.sender.id = :senderId OR c.recipient.id = :senderId ORDER BY createdDate DESC"
)
@NamedQuery(name = ChatConstants.FIND_CHAT_BY_SENDER_ID_AND_RECEIVER,
        query = "SELECT DISTINCT c FROM Chat c WHERE (c.sender.id = :senderId AND c.recipient.id = :recipientId) OR (c.sender.id = :recipientId AND c.recipient.id = :senderId) ORDER BY createdDate DESC"
)
public class Chat extends BaseAuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne
    @JoinColumn(name = "recipient_id")
    private User recipient;

    @OneToMany(mappedBy = "chat", fetch = FetchType.EAGER)
    @OrderBy("createdDate DESC")
    private List<Message> messages;

    // logic hiển thị
    // hiển thị tên ngừoi còn lại dùng cho hiên thị chat
    @Transient
    public String getChatName(String currentUserId) {
        if (recipient.getId().equals(currentUserId)){
            return sender.getFirstName() + " " + sender.getLastName();
        }
        return recipient.getFirstName() + " " + recipient.getLastName();
    }

    // logic này là để hiển thị chính tên của ngừoi đang auth cho noti để hiển thị ngừoi gửi tin nhắn đi
    @Transient
    public String getTargetChatName(String currentUserId) {
        if (sender.getId().equals(currentUserId)) {
            return sender.getFirstName() + " " + sender.getLastName();
        }
        return recipient.getFirstName() + " " + recipient.getLastName();
    }

    @Transient
    public Long getUnreadMessages(final String currentUserId) {
        return messages.stream()
                .filter(m -> m.getReceiverId().equals(currentUserId))
                .filter(m -> MessageState.SENT == m.getStateMessage())
                .count();
    }

    @Transient
    public String getLastMessage(){
        if (messages != null && !messages.isEmpty()){
            if(messages.get(0).getType() != MessageType.TEXT){
                return "Attachment";
            }
            return messages.get(0).getContent();
        }
        return null;
    }

    @Transient
    public LocalDateTime getLastMessageTime(){
        if (messages.get(0).getType() != MessageType.TEXT){
            return messages.get(0).getCreatedDate();
        }
        return null;
    }

}
