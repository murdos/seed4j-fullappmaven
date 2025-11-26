package com.seed4j.fullappmaven.sample.infrastructure.secondary;

import static org.assertj.core.api.Assertions.*;
import static com.seed4j.fullappmaven.sample.domain.beer.BeersFixture.*;

import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.UnitTest;

@UnitTest
class BeerEntityTest {

  @Test
  void shouldConvertFromAndToDomain() {
    assertThat(BeerEntity.from(beer()).toDomain()).usingRecursiveComparison().isEqualTo(beer());
  }
}
