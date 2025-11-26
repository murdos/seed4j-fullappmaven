package com.seed4j.fullappmaven.shared.kipe.domain;

import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record Action(String action) {
  public Action {
    Assert.notBlank("action", action);
  }

  @Override
  public String toString() {
    return action();
  }
}
