package demo.eventscontract.events;

public record CleanupMeetingEvent(
        String meetingUuid,
        Integer ord
) { }
