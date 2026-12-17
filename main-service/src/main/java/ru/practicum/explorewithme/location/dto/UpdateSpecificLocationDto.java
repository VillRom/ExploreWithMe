package ru.practicum.explorewithme.location.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import ru.practicum.explorewithme.events.model.Event;

import java.util.List;

/**
 * A DTO for the {@link ru.practicum.explorewithme.location.model.SpecificLocation} entity
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateSpecificLocationDto {

    String name;

    Double longitude;

    Double latitude;

    Integer radius;

    List<Event> events;
}