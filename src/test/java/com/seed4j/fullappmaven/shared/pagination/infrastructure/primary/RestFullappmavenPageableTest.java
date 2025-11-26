package com.seed4j.fullappmaven.shared.pagination.infrastructure.primary;

import static org.assertj.core.api.Assertions.*;
import static com.seed4j.fullappmaven.BeanValidationAssertions.*;

import org.junit.jupiter.api.Test;
import com.seed4j.fullappmaven.UnitTest;
import com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPageable;

@UnitTest
class RestFullappmavenPageableTest {

  @Test
  void shouldConvertToDomain() {
    FullappmavenPageable pageable = pageable().toPageable();

    assertThat(pageable.page()).isEqualTo(1);
    assertThat(pageable.pageSize()).isEqualTo(15);
  }

  @Test
  void shouldNotValidateWithPageUnderZero() {
    RestFullappmavenPageable pageable = pageable();
    pageable.setPage(-1);

    assertThatBean(pageable).hasInvalidProperty("page");
  }

  @Test
  void shouldNotValidateWithSizeAtZero() {
    RestFullappmavenPageable pageable = pageable();
    pageable.setPageSize(0);

    assertThatBean(pageable).hasInvalidProperty("pageSize").withParameter("value", 1L);
  }

  @Test
  void shouldNotValidateWithPageSizeOverHundred() {
    RestFullappmavenPageable pageable = pageable();
    pageable.setPageSize(101);

    assertThatBean(pageable).hasInvalidProperty("pageSize");
  }

  private RestFullappmavenPageable pageable() {
    return new RestFullappmavenPageable(1, 15);
  }
}
