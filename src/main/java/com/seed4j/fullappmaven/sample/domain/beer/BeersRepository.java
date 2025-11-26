package com.seed4j.fullappmaven.sample.domain.beer;

import java.util.Optional;
import com.seed4j.fullappmaven.sample.domain.BeerId;

public interface BeersRepository {
  void save(Beer beer);

  Beers catalog();

  Optional<Beer> get(BeerId beer);
}
