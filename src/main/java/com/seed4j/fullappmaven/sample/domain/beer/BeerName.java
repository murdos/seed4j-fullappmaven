package com.seed4j.fullappmaven.sample.domain.beer;

import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record BeerName(String name) {
  public BeerName {
    Assert.field("name", name).notBlank().maxLength(255);
  }

  public String get() {
    return name();
  }
}
