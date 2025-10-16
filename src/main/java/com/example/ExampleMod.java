package com.example;

import com.example.db.HibernateUtil;
import com.example.db.MessageDao;
import com.example.net.MessagePayload;
import com.example.proto.MessageOuterClass;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "modid";
	private MessageDao dao;

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		dao = new MessageDao(HibernateUtil.getSessionFactory());

		PayloadTypeRegistry.playC2S().register(MessagePayload.TYPE, MessagePayload.CODEC);
		ServerPlayNetworking.registerGlobalReceiver(
				MessagePayload.TYPE,
				(payload, context) -> {
					var player = context.player();
					try {
						var msg  = MessageOuterClass.Message.parseFrom(payload.bytes());
                        var text = msg.getText();
						LOGGER.info("Raw protobuf bytes: {}", java.util.Arrays.toString(payload.bytes()));
						LOGGER.info("Got message from {}: \"{}\"",
								player.getStringUUID(), text);

						dao.save(player.getUUID(), text);

					} catch (Exception e) {
						LOGGER.error("Failed to handle message: {}", e.toString());
					}
				}
		);

		LOGGER.info("[modid] loaded");
	}
}