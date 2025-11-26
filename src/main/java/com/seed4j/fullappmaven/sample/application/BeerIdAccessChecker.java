package com.seed4j.fullappmaven.sample.application;

import org.springframework.stereotype.Component;
import com.seed4j.fullappmaven.sample.domain.BeerId;
import com.seed4j.fullappmaven.shared.kipe.application.AccessChecker;
import com.seed4j.fullappmaven.shared.kipe.application.AccessContext;
import com.seed4j.fullappmaven.shared.kipe.application.FullappmavenAuthorizations;

@Component
class BeerIdAccessChecker implements AccessChecker<BeerId> {

  private final FullappmavenAuthorizations authorizations;

  public BeerIdAccessChecker(FullappmavenAuthorizations authorizations) {
    this.authorizations = authorizations;
  }

  @Override
  public boolean can(AccessContext<BeerId> access) {
    return authorizations.allAuthorized(access.authentication(), access.action(), BeerResource.BEERS);
  }
}
