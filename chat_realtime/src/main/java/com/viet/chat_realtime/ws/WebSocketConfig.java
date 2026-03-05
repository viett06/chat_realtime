//package com.viet.whatsappclone.ws;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.viet.whatsappclone.message.Message;
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.Ordered;
//import org.springframework.core.annotation.Order;
//import org.springframework.messaging.converter.DefaultContentTypeResolver;
//import org.springframework.messaging.converter.MappingJackson2MessageConverter;
//import org.springframework.messaging.converter.MessageConverter;
//import org.springframework.messaging.handler.annotation.MessageMapping;
//import org.springframework.messaging.handler.invocation.HandlerMethodArgumentResolver;
//import org.springframework.messaging.simp.config.MessageBrokerRegistry;
//
//import org.springframework.security.messaging.handler.invocation.AuthenticationPrincipalArgumentResolver;
//import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
//import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
//import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
//
//import java.security.Principal;
//import java.util.List;
//
//import static org.springframework.http.MediaType.APPLICATION_JSON;
//
//@Configuration
//@EnableWebSocketMessageBroker
//@Order(Ordered.HIGHEST_PRECEDENCE + 99)
//@RequiredArgsConstructor
//public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
//
//    @Override
//    public void configureMessageBroker(MessageBrokerRegistry registry) {
//        registry.enableSimpleBroker("/user");
//        registry.setApplicationDestinationPrefixes("/app");
//        registry.setUserDestinationPrefix("/user");
//    }
//
//    @Override
//    public void registerStompEndpoints(StompEndpointRegistry registry) {
//        registry
//                .addEndpoint("/ws")
//                .setAllowedOrigins("http://localhost:4200")
//                .withSockJS();
//    }
//
//    @Override
//    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
//        argumentResolvers.add(new AuthenticationPrincipalArgumentResolver());
//    }
////@MessageMapping("/chat.send")
////public void sendMessage(Principal principal, Message message) {
////    String username = principal.getName();
////}
//
//
//    @Override
//    public boolean configureMessageConverters(List<MessageConverter> messageConverters) {
//        DefaultContentTypeResolver resolver = new DefaultContentTypeResolver();
//        resolver.setDefaultMimeType(APPLICATION_JSON);
//        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
//        converter.setObjectMapper(new ObjectMapper());
//        converter.setContentTypeResolver(resolver);
//        messageConverters.add(converter);
//        return false;
//    }
//
//}
package com.viet.chat_realtime.ws;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.messaging.converter.DefaultContentTypeResolver;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.converter.MessageConverter;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Configuration
@EnableWebSocketMessageBroker
@Order(Ordered.HIGHEST_PRECEDENCE + 99)
@RequiredArgsConstructor
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * Cấu hình message broker
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {

        // Bất kỳ tin nhắn nào bắt đầu bằng /user sẽ được broker đẩy ngược về phía Client"
        registry.enableSimpleBroker("/user");

        // Các tin nhắn đi từ Client lên Server (để xử lý logic như gửi tin nhắn mới) phải bắt đầu bằng /app
        registry.setApplicationDestinationPrefixes("/app");

        // định nghĩa tiền tố cho các "hộp thư cá nhân", cấu hình bổ trợ cho hàm convertAndSendToUser
        registry.setUserDestinationPrefix("/user");
    }

    /**
     * Đăng ký endpoint WebSocket
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry
                //Client sẽ kết nối tới địa chỉ: ws://localhost:8080/ws
                .addEndpoint("/ws")
                // cho phép cấu hình bảo mật CORS.
                .setAllowedOrigins("http://localhost:4200")
                .withSockJS();
    }

    /**
     * Cấu hình JSON converter cho message
     */
    @Override
    public boolean configureMessageConverters(List<MessageConverter> messageConverters) {

        // Tự động chuyển đổi các đối tượng Java (như class Message hay Notification) sang chuỗi JSON khi gửi đi, và ngược lại khi nhận về.
        DefaultContentTypeResolver resolver = new DefaultContentTypeResolver();
        resolver.setDefaultMimeType(APPLICATION_JSON);

        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
        converter.setObjectMapper(new ObjectMapper());
        converter.setContentTypeResolver(resolver);

        messageConverters.add(converter);
        return false;
    }
}
