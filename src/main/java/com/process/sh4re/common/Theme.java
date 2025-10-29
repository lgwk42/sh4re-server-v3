package com.process.sh4re.common;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Theme {
  DARK("dark"),
  LIGHT("light");

  private final String name;
}
