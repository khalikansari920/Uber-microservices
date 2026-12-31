package org.example.ubersocketserver.controller;

import org.example.ubersocketserver.dtos.ChatRequest;
import org.example.ubersocketserver.dtos.TestRequestdto;
import org.example.ubersocketserver.dtos.TestResponseDto;
import org.example.ubersocketserver.dtos.ChatResponse;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;

@Controller
public class TestController {

    private final SimpMessagingTemplate simpMessagingTemplate;

    public TestController(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @MessageMapping("/ping")
    @SendTo("/topic/ping")
    public TestResponseDto pingCheck(TestRequestdto testRequestdto){
        System.out.println("received message from client" + testRequestdto.getData());
        return new TestResponseDto("ping is something");
    }

    @Scheduled(fixedDelay = 2000) // will send message to client after every 2000 milliseconds
    public void periodicMessage(){
        simpMessagingTemplate.convertAndSend("/topic/scheduled","this is the scheduled message"+System.currentTimeMillis());
    }

    //this is kind of group chat
    @MessageMapping("/chat")
    @SendTo("/topic/message")
    public ChatResponse chatMessage(ChatRequest chatRequest){
        return new ChatResponse(chatRequest.getName(),chatRequest.getMessage(),""+System.currentTimeMillis());
    }

    //this is for one-on-one chat , every chat received on a room_id should only be sent to the same room_id and userId
    @MessageMapping("/privateChat/{roomId}/{userId}")
//    @SendTo("/topic/privateMessage/roomId/userId") //if we return to this then it will broadcast to all the client , so use messageTemplate
    public void  privateChatMessage(@DestinationVariable String roomId ,@DestinationVariable String userId, ChatRequest chatRequest){
        ChatResponse response= new ChatResponse(chatRequest.getName(),chatRequest.getMessage(),""+System.currentTimeMillis());

        simpMessagingTemplate.convertAndSendToUser(userId,"/queue/privateMessage/roomId/userId",response);
    }
}
