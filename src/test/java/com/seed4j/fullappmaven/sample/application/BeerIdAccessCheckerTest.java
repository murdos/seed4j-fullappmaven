package com.seed4j.fullappmaven.sample.application;

import static org.assertj.core.api.Assertions.*;
import static com.seed4j.fullappmaven.sample.domain.BeersIdentityFixture.*;
import static com.seed4j.fullappmaven.shared.kipe.application.TestAuthentications.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.UnitTest;
import com.seed4j.fullappmaven.shared.kipe.application.AccessContext;
import com.seed4j.fullappmaven.shared.kipe.application.FullappmavenAuthorizations;

@UnitTest
class BeerIdAccessCheckerTest {

  private static final BeerIdAccessChecker checker = new BeerIdAccessChecker(
    new FullappmavenAuthorizations(List.of(new BeersAccessesConfiguration().beersAccesses()))
  );

  @Test
  void shouldNotAuthorizedUnauthorizedAction() {
    assertThat(checker.can(AccessContext.of(admin(), "unauthorized", cloackOfFeathersId()))).isFalse();
  }

  @Test
  void shouldAuthorizedAuthorizedAction() {
    assertThat(checker.can(AccessContext.of(admin(), "create", cloackOfFeathersId()))).isTrue();
  }
}
