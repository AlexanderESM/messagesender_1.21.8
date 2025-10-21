package net.orekhov.database;

import net.orekhov.MessageSender;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class MockDatabaseManager {
    private static final ConcurrentHashMap<Long, MessageEntity> mockDatabase = new ConcurrentHashMap<>();
    private static final AtomicLong idCounter = new AtomicLong(1);
    
    public static void saveMessage(UUID playerUuid, String text) {
        long id = idCounter.getAndIncrement();
        MessageEntity entity = new MessageEntity(playerUuid, text);
        entity.setId(id);
        mockDatabase.put(id, entity);
        
        MessageSender.LOGGER.info("MOCK DB: Saved message #{} from {} - '{}'", id, playerUuid, text);
        MessageSender.LOGGER.info("MOCK DB: Total messages in database: {}", mockDatabase.size());
    }
    
    public static void printAllMessages() {
        MessageSender.LOGGER.info("=== MOCK DATABASE CONTENTS ===");
        mockDatabase.forEach((id, entity) -> 
            MessageSender.LOGGER.info("ID: {}, UUID: {}, Text: '{}'", 
                entity.getId(), entity.getUuid(), entity.getText())
        );
        MessageSender.LOGGER.info("=== END DATABASE CONTENTS ===");
    }
}