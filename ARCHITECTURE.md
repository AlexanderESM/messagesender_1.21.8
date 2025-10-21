# MessageSender Architecture

## Overview
Fabric mod for Minecraft 1.21.8 that sends messages to PostgreSQL via Protobuf.

## Components

### Client Side
- **MessageScreen** - GUI with text input and send button
- **NetworkHandler** - Sends Protobuf messages to server
- **MessageSenderClient** - Registers keybind 'M'

### Server Side  
- **MessageSender** - Main mod class, registers network packets
- **MessagePacket** - CustomPacketPayload for Protobuf data
- **DatabaseManager** - PostgreSQL connection via Hibernate
- **MessageEntity** - JPA Entity for messages table

### Data Flow
1. Player presses 'M' → Opens MessageScreen
2. Player types message → Validates (max 256 chars)
3. Click Send → Encodes to Protobuf
4. Client → Server via Fabric Networking API
5. Server decodes Protobuf → Saves to PostgreSQL

## Database Schema
```sql
CREATE TABLE messages (
    id SERIAL PRIMARY KEY,
    uuid UUID NOT NULL,
    text VARCHAR(256) NOT NULL
);
```

## Technologies
- Minecraft 1.21.8 + Fabric API
- Protobuf 3.25.1
- PostgreSQL + Hibernate 6.4.1
- HikariCP connection pooling