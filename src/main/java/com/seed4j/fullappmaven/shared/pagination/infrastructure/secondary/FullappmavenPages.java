package com.seed4j.fullappmaven.shared.pagination.infrastructure.secondary;

import java.util.function.Function;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.seed4j.fullappmaven.shared.error.domain.Assert;
import com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPage;
import com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPageable;

public final class FullappmavenPages {

  private FullappmavenPages() {}

  public static Pageable from(FullappmavenPageable pagination) {
    return from(pagination, Sort.unsorted());
  }

  public static Pageable from(FullappmavenPageable pagination, Sort sort) {
    Assert.notNull("pagination", pagination);
    Assert.notNull("sort", sort);

    return PageRequest.of(pagination.page(), pagination.pageSize(), sort);
  }

  public static <S, T> FullappmavenPage<T> from(Page<S> springPage, Function<S, T> mapper) {
    Assert.notNull("springPage", springPage);
    Assert.notNull("mapper", mapper);

    return FullappmavenPage.builder(springPage.getContent().stream().map(mapper).toList())
      .currentPage(springPage.getNumber())
      .pageSize(springPage.getSize())
      .totalElementsCount(springPage.getTotalElements())
      .build();
  }
}
