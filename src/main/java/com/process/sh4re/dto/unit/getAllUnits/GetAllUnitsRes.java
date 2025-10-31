package com.process.sh4re.dto.unit.getAllUnits;

import com.process.sh4re.domain1.tenant.Unit;
import java.util.List;

public record GetAllUnitsRes(List<Unit> units) {}