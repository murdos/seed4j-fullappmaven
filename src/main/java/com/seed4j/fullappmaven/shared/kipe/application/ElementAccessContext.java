package com.seed4j.fullappmaven.shared.kipe.application;

import org.springframework.security.core.Authentication;
import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record ElementAccessContext<T>(Authentication authentication, String action, T element) implements AccessContext<T> {
  public ElementAccessContext {
    Assert.notNull("authentication", authentication);
    Assert.notBlank("action", action);
    Assert.notNull("element", element);
  }
}
