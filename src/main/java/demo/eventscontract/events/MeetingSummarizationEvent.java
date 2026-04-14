package demo.eventscontract.events;

import java.time.LocalDateTime;

public record MeetingSummarizationEvent(
        String uuid,
        Integer ord,
        String summary,
        Boolean success,
        LocalDateTime timestamp
) { }
