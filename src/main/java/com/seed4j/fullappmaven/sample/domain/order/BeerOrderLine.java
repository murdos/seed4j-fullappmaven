package com.seed4j.fullappmaven.sample.domain.order;

import com.seed4j.fullappmaven.sample.domain.Amount;
import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record BeerOrderLine(OrderedBeer beer, int quantity) {
  public BeerOrderLine {
    Assert.notNull("beer", beer);
    Assert.field("quantity", quantity).min(1);
  }

  Amount amount() {
    return beer().unitPrice().times(quantity());
  }
}
