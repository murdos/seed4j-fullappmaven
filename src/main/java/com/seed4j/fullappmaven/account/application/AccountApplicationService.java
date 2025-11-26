package com.seed4j.fullappmaven.account.application;

import org.springframework.stereotype.Service;
import com.seed4j.fullappmaven.account.domain.AuthenticationQuery;
import com.seed4j.fullappmaven.account.domain.Token;
import com.seed4j.fullappmaven.account.domain.TokensRepository;

@Service
public class AccountApplicationService {

  private final TokensRepository tokens;

  public AccountApplicationService(TokensRepository tokens) {
    this.tokens = tokens;
  }

  public Token createToken(AuthenticationQuery query) {
    return tokens.buildToken(query);
  }
}
