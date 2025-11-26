package com.seed4j.fullappmaven.shared.pagination.infrastructure.primary;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import com.seed4j.fullappmaven.shared.generation.domain.ExcludeFromGeneratedCodeCoverage;
import com.seed4j.fullappmaven.shared.pagination.domain.FullappmavenPageable;

@Schema(name = "FullappmavenPageable", description = "Pagination information")
public class RestFullappmavenPageable {

  private int page;
  private int pageSize = 10;

  @ExcludeFromGeneratedCodeCoverage
  public RestFullappmavenPageable() {}

  public RestFullappmavenPageable(int page, int pageSize) {
    this.page = page;
    this.pageSize = pageSize;
  }

  @Min(value = 0)
  @Schema(description = "Page to display (starts at 0)", example = "0")
  public int getPage() {
    return page;
  }

  public void setPage(int page) {
    this.page = page;
  }

  @Min(value = 1)
  @Max(value = 100)
  @Schema(description = "Number of elements on each page", example = "10")
  public int getPageSize() {
    return pageSize;
  }

  public void setPageSize(int pageSize) {
    this.pageSize = pageSize;
  }

  public FullappmavenPageable toPageable() {
    return new FullappmavenPageable(page, pageSize);
  }
}
