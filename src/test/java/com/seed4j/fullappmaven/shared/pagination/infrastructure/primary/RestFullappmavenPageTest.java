package com.seed4j.fullappmaven.shared.pagination.infrastructure.primary;

import static com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPagesFixture.*;
import static org.assertj.core.api.Assertions.*;

import com.seed4j.fullappmaven.JsonHelper;
import com.seed4j.fullappmaven.UnitTest;
import com.seed4j.fullappmaven.shared.error.domain.MissingMandatoryValueException;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

@UnitTest
class RestFullappmavenPageTest {

  @Test
  void shouldNotConvertWithoutSourcePage() {
    assertThatThrownBy(() -> RestFullappmavenPage.from(null, source -> "test")).isExactlyInstanceOf(MissingMandatoryValueException.class);
  }

  @Test
  void shouldNotConvertWithoutMappingFunction() {
    assertThatThrownBy(() -> RestFullappmavenPage.from(page(), null)).isExactlyInstanceOf(MissingMandatoryValueException.class);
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
    "hasNext":false,\
    "hasPrevious":true,\
    "pageSize":10,\
    "pagesCount":3,\
    "totalElementsCount":21\
    }\
    """;
  }
}
