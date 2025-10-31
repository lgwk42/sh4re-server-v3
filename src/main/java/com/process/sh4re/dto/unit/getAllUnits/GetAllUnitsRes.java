package com.process.sh4re.dto.unit.getAllUnits;

import com.process.sh4re.domain.unit.domain.Unit;
import java.util.List;

public record GetAllUnitsRes(List<Unit> units) {}