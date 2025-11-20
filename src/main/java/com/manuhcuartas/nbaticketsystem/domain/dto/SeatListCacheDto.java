package com.manuhcuartas.nbaticketsystem.domain.dto;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.io.Serializable;
import java.util.List;

@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "@class")
public record SeatListCacheDto(List<SeatCacheDto> seats) implements Serializable {
}