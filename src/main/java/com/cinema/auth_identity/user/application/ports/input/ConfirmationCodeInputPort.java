package com.cinema.auth_identity.user.application.ports.input;


import com.cinema.auth_identity.user.application.usecase.confirmcode.ConfirmCodeUseDto;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface ConfirmationCodeInputPort {
    UserEntityDomain confirmCode(ConfirmCodeUseDto confirmCodeUseDto);

}
