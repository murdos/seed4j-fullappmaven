package com.seed4j.fullappmaven.account.infrastructure.primary;

import static org.assertj.core.api.Assertions.*;

import java.util.Set;
import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.JsonHelper;
import com.seed4j.fullappmaven.UnitTest;

@UnitTest
class RestAccountTest {

  @Test
  void shouldSerializeToJson() {
    assertThat(JsonHelper.writeAsString(new RestAccount("user", Set.of("ROLE_USER")))).isEqualTo(json());
  }

  private String json() {
    return """
    {\
    "login":"user",\
    "authorities":[\
    "ROLE_USER"\
    ]\
    }\
    """;
  }
}
