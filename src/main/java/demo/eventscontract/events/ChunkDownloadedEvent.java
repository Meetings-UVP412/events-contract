package demo.eventscontract.events;

import java.util.UUID;

public record ChunkDownloadedEvent(
        UUID uuid,
        Integer ord,
        Boolean isLast,
        Integer duration
) { }
