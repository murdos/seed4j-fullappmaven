package com.seed4j.fullappmaven.shared.error.infrastructure.primary;

import com.seed4j.fullappmaven.shared.error.domain.FullappmavenException;

public final class FullappmavenExceptionFactory {

  private FullappmavenExceptionFactory() {}

  public static FullappmavenException buildEmptyException() {
    return FullappmavenException.builder(null).build();
  }
}
