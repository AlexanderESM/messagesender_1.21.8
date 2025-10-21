package net.orekhov.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.orekhov.MessageSender;

public record MessagePacket(byte[] data) implements CustomPacketPayload {
    public static final Type<MessagePacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MessageSender.MOD_ID, "message"));
    
    public static final StreamCodec<FriendlyByteBuf, MessagePacket> CODEC = StreamCodec.of(
        (buf, packet) -> buf.writeByteArray(packet.data),
        buf -> new MessagePacket(buf.readByteArray())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}