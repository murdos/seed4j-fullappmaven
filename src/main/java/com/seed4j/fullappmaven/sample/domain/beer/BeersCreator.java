package com.seed4j.fullappmaven.sample.domain.beer;

import com.seed4j.fullappmaven.shared.error.domain.Assert;

public class BeersCreator {

  private final BeersRepository beers;

  public BeersCreator(BeersRepository beers) {
    Assert.notNull("beers", beers);

    this.beers = beers;
  }

  public Beer create(BeerToCreate beerToCreate) {
    var createdBeer = beerToCreate.create();

    beers.save(createdBeer);

    return createdBeer;
  }
}
