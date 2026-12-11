package com.myhealth.api.dtos;

import java.time.Instant;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.myhealth.api.enums.DeviceState;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ReadingDTO(
        @JsonProperty("device_id") UUID id,
        DeviceState state,
        Double bpm,
        Instant time) {

}
