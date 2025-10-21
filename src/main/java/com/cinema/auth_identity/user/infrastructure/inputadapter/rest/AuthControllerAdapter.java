package com.cinema.auth_identity.user.infrastructure.inputadapter.rest;


import com.cinema.auth_identity.common.infrastructure.annotation.WebAdapter;
import com.cinema.auth_identity.user.application.ports.input.AuthenticatingUserInputPort;
import com.cinema.auth_identity.user.application.ports.input.ConfirmationCodeInputPort;
import com.cinema.auth_identity.user.application.ports.input.CreatingUserInputPort;
import com.cinema.auth_identity.user.application.usecase.authentication.AuthUserDto;
import com.cinema.auth_identity.user.application.usecase.confirmcode.ConfirmCodeUseDto;
import com.cinema.auth_identity.user.application.usecase.createuser.CreateUserDto;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.*;
import com.cinema.auth_identity.user.infrastructure.inputadapter.mapper.UserInputAdapterMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/auth")
@WebAdapter
@RequiredArgsConstructor
public class AuthControllerAdapter {

    private final ConfirmationCodeInputPort confirmationCodeInputPort;
    private final AuthenticatingUserInputPort authenticatingUserInputPort;
    private final CreatingUserInputPort creatingUserInputPort;
    private final UserInputAdapterMapper userMapper;

    @PostMapping("/sign-up")
    @Transactional
    public ResponseEntity<UserResponseDto> creatRegisterUserEmployee(@RequestBody @Valid UserRequest createUserRequest) {
        CreateUserDto objectAdapterFromToDomain = createUserRequest.toDomain();

        UserEntityDomain userEmployee = this.creatingUserInputPort.createUser(objectAdapterFromToDomain);

        UserResponseDto userEmployeeResponse = userMapper.toResponseDto(userEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(userEmployeeResponse);
    }

    @PutMapping("/sign-up")
    @Transactional
    public ResponseEntity<TokenDto> confirmCodeUserSingUp(@RequestBody @Valid ConfirmUserDto confirmUserDto) {

        ConfirmCodeUseDto objectAdapter = confirmUserDto.toDomain();

        UserEntityDomain userEntityDomain = this.confirmationCodeInputPort.confirmCode(objectAdapter);

        UserResponseDto userResponseDto = this.userMapper.toResponseDto(userEntityDomain);

        TokenDto tokenDto = TokenDto.builder().token(userEntityDomain.getToken()).user(userResponseDto).build();

        return ResponseEntity.status(HttpStatus.OK).body(tokenDto);
    }

    @PostMapping("/sign-in")
    @Transactional
    public ResponseEntity<TokenDto> signIn(@RequestBody @Valid UserSignIn userSignIn) {

        AuthUserDto objectAdapter = userSignIn.toDomain();

        UserEntityDomain userEntityDomain = authenticatingUserInputPort.authenticationUser(objectAdapter);

        UserResponseDto userResponseDto = this.userMapper.toResponseDto(userEntityDomain);

        TokenDto tokenDto = TokenDto.builder().token(userEntityDomain.getToken()).user(userResponseDto).build();

        return ResponseEntity.status(HttpStatus.OK).body(tokenDto);

    }

}
