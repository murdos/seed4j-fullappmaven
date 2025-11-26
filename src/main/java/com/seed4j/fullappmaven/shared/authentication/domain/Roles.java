package com.seed4j.fullappmaven.shared.authentication.domain;

import java.util.Set;
import java.util.stream.Stream;
import com.seed4j.fullappmaven.shared.collection.domain.FullappmavenCollections;
import com.seed4j.fullappmaven.shared.error.domain.Assert;

public record Roles(Set<Role> roles) {
  public static final Roles EMPTY = new Roles(null);

  public Roles(Set<Role> roles) {
    this.roles = FullappmavenCollections.immutable(roles);
  }

  public boolean hasRole() {
    return !roles.isEmpty();
  }

  public boolean hasRole(Role role) {
    Assert.notNull("role", role);

    return roles.contains(role);
  }

  public Stream<Role> stream() {
    return get().stream();
  }

  public Set<Role> get() {
    return roles();
  }
}
