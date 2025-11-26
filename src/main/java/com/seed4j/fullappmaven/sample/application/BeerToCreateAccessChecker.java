package com.seed4j.fullappmaven.sample.application;

import org.springframework.stereotype.Component;
import com.seed4j.fullappmaven.sample.domain.beer.BeerToCreate;
import com.seed4j.fullappmaven.shared.kipe.application.AccessChecker;
import com.seed4j.fullappmaven.shared.kipe.application.AccessContext;
import com.seed4j.fullappmaven.shared.kipe.application.FullappmavenAuthorizations;

@Component
class BeerToCreateAccessChecker implements AccessChecker<BeerToCreate> {

  private final FullappmavenAuthorizations authorizations;

  public BeerToCreateAccessChecker(FullappmavenAuthorizations authorizations) {
    this.authorizations = authorizations;
  }

  @Override
  public boolean can(AccessContext<BeerToCreate> access) {
    return authorizations.allAuthorized(access.authentication(), access.action(), BeerResource.BEERS);
  }
}
