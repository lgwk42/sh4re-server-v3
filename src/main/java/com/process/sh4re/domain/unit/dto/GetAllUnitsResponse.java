package com.process.sh4re.domain.unit.dto;

import com.process.sh4re.domain.unit.domain.Unit;

import java.util.List;

public record GetAllUnitsResponse(List<Unit> units) {
}