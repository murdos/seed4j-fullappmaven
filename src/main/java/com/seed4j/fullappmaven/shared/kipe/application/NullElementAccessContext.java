package com.seed4j.fullappmaven.shared.kipe.application;

import org.springframework.security.core.Authentication;
import com.seed4j.fullappmaven.shared.error.domain.Assert;
import com.seed4j.fullappmaven.shared.generation.domain.ExcludeFromGeneratedCodeCoverage;

@ExcludeFromGeneratedCodeCoverage(reason = "Untested null object structure")
record NullElementAccessContext<T>(Authentication authentication, String action) implements AccessContext<T> {
  public NullElementAccessContext {
    Assert.notNull("authentication", authentication);
    Assert.notBlank("action", action);
  }

  @Override
  public T element() {
    return null;
  }
}
