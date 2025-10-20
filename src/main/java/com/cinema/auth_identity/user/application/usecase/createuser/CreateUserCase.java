package com.cinema.auth_identity.user.application.usecase.createuser;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.common.application.exception.EntityAlreadyExistsException;
import com.cinema.auth_identity.role.application.ports.output.FindingRoleByName;
import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.user.application.ports.input.CreatingUserInputPort;
import com.cinema.auth_identity.user.application.ports.output.event.UserRegisteredEventPort;
import com.cinema.auth_identity.user.application.ports.output.notification.ConfirmationRegisterUseNotificationPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.FindingUserByEmailOutputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.StoringUserOutputPort;
import com.cinema.auth_identity.user.application.ports.output.security.encript.PasswordEncoderPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreateUserCase implements CreatingUserInputPort {

    private final FindingUserByEmailOutputPort findingUserByEmailOutputPort;
    private final StoringUserOutputPort storingUserOutputPort;
    private final FindingRoleByName findingRoleByName;
    private final PasswordEncoderPort passwordEncoderPort;
    private final ConfirmationRegisterUseNotificationPort confirmationRegisterUseNotificationPort;
    private final UserRegisteredEventPort userRegisteredEventPort;



    @Override
    public UserEntityDomain createUser(CreateUserDto userDto) {

        UserEntityDomain userDomain = userDto.toDomain();

        // validar si existe un usuario con ese email
        if (this.findingUserByEmailOutputPort.findByEmail(userDomain.getEmail()).isPresent()){
            throw new EntityAlreadyExistsException("Ya existe un usuario con ese email");
        }

        // validar si existe el rol que se envio
        RoleDomainEntity role = findingRoleByName.existsByName(userDto.getRole());
        userDomain.setRoleDomainEntity(role);

        // encriptar la contrass
        userDomain.setPassword(passwordEncoderPort.encode(userDomain.getPassword()));

        // persistencia
        UserEntityDomain newUser = storingUserOutputPort.save(userDomain);

        // Envio de Evento
//        confirmationRegisterUseNotificationPort.notifyConfirmRegister(newUser);
        userRegisteredEventPort.publishUserRegistered(newUser);
        return newUser;

    }
}
