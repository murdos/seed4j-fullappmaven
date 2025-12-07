package com.seed4j.fullappmaven.shared.error.infrastructure.primary;

import static org.mockito.Mockito.mock;

import ch.qos.logback.classic.Level;
import com.seed4j.fullappmaven.Logs;
import com.seed4j.fullappmaven.LogsSpy;
import com.seed4j.fullappmaven.LogsSpyExtension;
import com.seed4j.fullappmaven.UnitTest;
import com.seed4j.fullappmaven.shared.error.domain.FullappmavenException;
import com.seed4j.fullappmaven.shared.error.domain.StandardErrorKey;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.context.MessageSource;

@UnitTest
@ExtendWith(LogsSpyExtension.class)
class FullappmavenErrorsHandlerTest {

  private static final FullappmavenErrorsHandler handler = new FullappmavenErrorsHandler(mock(MessageSource.class));

  @Logs
  private LogsSpy logs;

  @Test
  void shouldLogServerErrorAsError() {
    handler.handleFullappmavenException(
      FullappmavenException.internalServerError(StandardErrorKey.INTERNAL_SERVER_ERROR).message("Oops").build()
    );

    logs.shouldHave(Level.ERROR, "Oops");
  }

  @Test
  void shouldLogClientErrorAsInfo() {
    handler.handleFullappmavenException(FullappmavenException.badRequest(StandardErrorKey.BAD_REQUEST).message("Oops").build());

    logs.shouldHave(Level.INFO, "Oops");
  }
}
