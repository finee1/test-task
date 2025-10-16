package com.example.ui;

import com.example.net.MessagePayload;
import com.example.proto.MessageOuterClass;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MessageScreen extends Screen {
    private EditBox input;

    public MessageScreen() {
        super(Component.literal("Отправьте сообщение"));
    }

    @Override
    protected void init() {
        int w = 260, h = 20;
        int cx = this.width / 2 - w / 2;
        int cy = this.height / 2 - h / 2 - 12;

        input = new EditBox(this.font, cx, cy, w, h, Component.literal("message"));
        input.setMaxLength(256);
        input.setHint(Component.literal("Type message..."));
        this.addRenderableWidget(input);

        Button sendBtn = Button.builder(Component.literal("Send"), b -> send())
                .pos(cx, cy + 28).size(120, 20)
                .build();
        this.addRenderableWidget(sendBtn);
    }

    private void send() {
        String text = input.getValue();
        var msg = MessageOuterClass.Message.newBuilder()
                .setText(text)
                .build();

        ClientPlayNetworking.send(
                MessagePayload.fromProto(msg)
        );

        Minecraft.getInstance().setScreen(null);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);

        g.drawCenteredString(
                this.font,
                this.title.getString(),
                this.width / 2,
                this.height / 2 - 40,
                0xFFFFFF
        );
    }

    @Override public boolean isPauseScreen() { return false; }
}
