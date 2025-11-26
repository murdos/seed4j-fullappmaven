package com.seed4j.fullappmaven.account.infrastructure.primary;

import static org.assertj.core.api.Assertions.*;
import static com.seed4j.fullappmaven.account.domain.TokensFixture.*;

import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.JsonHelper;
import com.seed4j.fullappmaven.UnitTest;

@UnitTest
class RestTokenTest {

  @Test
  void shouldConvertFromDomain() {
    assertThat(JsonHelper.writeAsString(RestToken.from(token()))).isEqualTo(json());
  }

  private String json() {
    return "{\"id_token\":\"token\"}";
  }
}
