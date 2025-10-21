package net.orekhov.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.orekhov.proto.MessageProto;

public class NetworkHandler {
    public static void sendMessage(String text) {
        try {
            MessageProto.Message message = MessageProto.Message.newBuilder()
                .setText(text)
                .build();
            
            MessagePacket packet = new MessagePacket(message.toByteArray());
            ClientPlayNetworking.send(packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}