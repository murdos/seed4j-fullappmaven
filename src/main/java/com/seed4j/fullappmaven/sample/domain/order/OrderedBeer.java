package com.seed4j.fullappmaven.sample.domain.order;

import com.seed4j.fullappmaven.sample.domain.Amount;
import com.seed4j.fullappmaven.sample.domain.BeerId;
import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record OrderedBeer(BeerId beer, Amount unitPrice) {
  public OrderedBeer {
    Assert.notNull("beer", beer);
    Assert.notNull("unitPrice", unitPrice);
  }
}
