package com.seed4j.fullappmaven.sample.infrastructure.primary.beer;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.JsonHelper;
import com.seed4j.fullappmaven.UnitTest;
import com.seed4j.fullappmaven.sample.domain.beer.Beers;
import com.seed4j.fullappmaven.sample.domain.beer.BeersFixture;

@UnitTest
class RestBeersTest {

  @Test
  void shouldSerializeToJson() {
    assertThat(JsonHelper.writeAsString(RestBeers.from(new Beers(List.of(BeersFixture.beer()))))).isEqualTo(json());
  }

  private String json() {
    return "{\"beers\":[" + RestBeerTest.json() + "]}";
  }
}
