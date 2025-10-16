package com.example.net;

import com.example.proto.MessageOuterClass;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record MessagePayload(byte[] bytes) implements CustomPacketPayload {


    public static final Type<MessagePayload> TYPE =
            new Type<>(Channels.CLIENT_TO_SERVER_MESSAGE);

    public static final StreamCodec<FriendlyByteBuf, MessagePayload> CODEC =
            StreamCodec.of(
                    (buf, payload) -> buf.writeByteArray(payload.bytes),
                    buf -> new MessagePayload(buf.readByteArray())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static MessagePayload fromProto(MessageOuterClass.Message msg) {
        return new MessagePayload(msg.toByteArray());
    }
}
