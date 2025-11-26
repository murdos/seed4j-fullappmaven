package com.seed4j.fullappmaven.account.domain;

public interface TokensRepository {
  Token buildToken(AuthenticationQuery query);
}
