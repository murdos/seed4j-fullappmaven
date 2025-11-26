package com.seed4j.fullappmaven.sample.domain.beer;

import com.seed4j.fullappmaven.sample.domain.BeerId;

class UnknownBeerException extends RuntimeException {

  public UnknownBeerException(BeerId id) {
    super("Beer " + id.get() + " is unknown");
  }
}
