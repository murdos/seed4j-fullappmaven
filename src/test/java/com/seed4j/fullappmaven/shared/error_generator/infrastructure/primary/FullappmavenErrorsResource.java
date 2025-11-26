package com.seed4j.fullappmaven.shared.error_generator.infrastructure.primary;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.seed4j.fullappmaven.shared.error.domain.FullappmavenException;
import com.seed4j.fullappmaven.shared.error.domain.StandardErrorKey;

@RestController
@RequestMapping("/api/errors")
class FullappmavenErrorsResource {

  @GetMapping("bad-request")
  void getBadRequest() {
    throw FullappmavenException.badRequest(StandardErrorKey.BAD_REQUEST).addParameter("code", "400").build();
  }
}
