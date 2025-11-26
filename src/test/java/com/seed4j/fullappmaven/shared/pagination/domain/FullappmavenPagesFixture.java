package com.seed4j.fullappmaven.shared.pagination.domain;

import java.util.List;
import com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPage.FullappmavenPageBuilder;

public final class FullappmavenPagesFixture {

  private FullappmavenPagesFixture() {}

  public static FullappmavenPage<String> page() {
    return pageBuilder().build();
  }

  public static FullappmavenPageBuilder<String> pageBuilder() {
    return FullappmavenPage.builder(List.of("test")).currentPage(2).pageSize(10).totalElementsCount(21);
  }
}
