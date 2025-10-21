package com.cinema.auth_identity.user.application.ports.input;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import java.util.List;

public interface ListAllUserCustomersInputPort {
    List<UserEntityDomain> listAllCustomers();
}
