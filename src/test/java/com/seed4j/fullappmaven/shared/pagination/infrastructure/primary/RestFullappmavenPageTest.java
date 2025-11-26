package com.seed4j.fullappmaven.shared.pagination.infrastructure.primary;

import static org.assertj.core.api.Assertions.*;
import static com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPagesFixture.*;

import java.util.function.Function;
import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.JsonHelper;
import com.seed4j.fullappmaven.UnitTest;
import com.seed4j.fullappmaven.shared.error.domain.MissingMandatoryValueException;

@UnitTest
class RestFullappmavenPageTest {

  @Test
  void shouldNotConvertWithoutSourcePage() {
    assertThatThrownBy(() -> RestFullappmavenPage.from(null, source -> "test")).isExactlyInstanceOf(
      MissingMandatoryValueException.class
    );
  }

  @Test
  void shouldNotConvertWithoutMappingFunction() {
    assertThatThrownBy(() -> RestFullappmavenPage.from(page(), null)).isExactlyInstanceOf(
      MissingMandatoryValueException.class
    );
  }

  @Test
  void shouldMapFromDomainPage() {
    RestFullappmavenPage<String> page = RestFullappmavenPage.from(page(), Function.identity());

    assertThat(page.getContent()).containsExactly("test");
    assertThat(page.getCurrentPage()).isEqualTo(2);
    assertThat(page.getPageSize()).isEqualTo(10);
    assertThat(page.getTotalElementsCount()).isEqualTo(21);
    assertThat(page.getPagesCount()).isEqualTo(3);
  }

  @Test
  void shouldGetPageCountForPageLimit() {
    RestFullappmavenPage<String> page = RestFullappmavenPage.from(
      pageBuilder().totalElementsCount(3).pageSize(3).build(),
      Function.identity()
    );

    assertThat(page.getPagesCount()).isEqualTo(1);
  }

  @Test
  void shouldSerializeToJson() {
    assertThat(JsonHelper.writeAsString(RestFullappmavenPage.from(page(), Function.identity()))).isEqualTo(json());
  }

  private String json() {
    return """
    {"content":["test"],\
    "currentPage":2,\
    "pageSize":10,\
    "totalElementsCount":21,\
    "pagesCount":3,\
    "hasPrevious":true,\
    "hasNext":false\
    }\
    """;
  }
}
