package demo.eventscontract.events;

import java.time.LocalDateTime;

public record MeetingSummarizationEvent(
        String uuid,
        String summary,
        Boolean success,
        LocalDateTime timestamp
) { }
