package com.seed4j.fullappmaven.account.domain;

import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record Token(String token) {
  public Token {
    Assert.notBlank("token", token);
  }

  public String get() {
    return token();
  }

  public String bearer() {
    return "Bearer " + token();
  }
}
