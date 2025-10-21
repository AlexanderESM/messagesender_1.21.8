package net.orekhov;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.orekhov.database.DatabaseManager;
import net.orekhov.database.MockDatabaseManager;
import net.orekhov.network.MessagePacket;
import net.orekhov.proto.MessageProto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MessageSender implements ModInitializer {
	public static final String MOD_ID = "messagesender";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing MessageSender mod");
		
		boolean useRealDB = false;
		try {
			DatabaseManager.initialize();
			useRealDB = true;
			LOGGER.info("Connected to PostgreSQL database");
		} catch (Exception e) {
			LOGGER.warn("PostgreSQL not available, using mock database for testing");
		}
		
		// Регистрируем тип пакета
		net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry.playS2C().register(MessagePacket.TYPE, MessagePacket.CODEC);
		net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry.playC2S().register(MessagePacket.TYPE, MessagePacket.CODEC);
		
		final boolean finalUseRealDB = useRealDB;
		ServerPlayNetworking.registerGlobalReceiver(MessagePacket.TYPE, (packet, context) -> {
			context.server().execute(() -> {
				try {
					MessageProto.Message message = MessageProto.Message.parseFrom(packet.data());
					
					if (finalUseRealDB) {
						DatabaseManager.saveMessage(context.player().getUUID(), message.getText());
						LOGGER.info("Saved to PostgreSQL - Player: {}, Message: '{}'", 
							context.player().getName().getString(), message.getText());
					} else {
						MockDatabaseManager.saveMessage(context.player().getUUID(), message.getText());
					}
				} catch (Exception e) {
					LOGGER.error("Failed to process message", e);
				}
			});
		});
		
		ServerLifecycleEvents.SERVER_STOPPING.register(server -> DatabaseManager.shutdown());
	}
}