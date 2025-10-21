package com.cinema.auth_identity.user.infrastructure.inputadapter.rest;

import com.cinema.auth_identity.user.application.ports.input.*;
import com.cinema.auth_identity.user.application.usecase.createuser.CreateUserDto;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import com.cinema.auth_identity.user.domain.model.UserUpdateDomain;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.UserResponseDto;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.userVRequestDto;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.userVResponseDto;
import com.cinema.auth_identity.user.infrastructure.inputadapter.mapper.UserInputAdapterMapper;
import com.cinema.auth_identity.user.infrastructure.inputadapter.mapper.UserMapperRest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class userControllerAdapter {

    private final CreatingUserInputPort createUserInputPort;
    private final GetUserByIdInputPort getUserByIdInputPort;
    private final ListAllUserInputPort listAllUserInputPort;
    private final DeleteUserInputPort deleteUserInputPort;
    private final UpdateUserInputPort updateUserInputPort;
    private final ListAllUserCustomersInputPort listAllUserCustomersInputPort;
    private final UserInputAdapterMapper userMapper;

    @PostMapping
    public userVResponseDto create(@RequestBody userVRequestDto req) {
        CreateUserDto dto = new CreateUserDto(
                req.getEmail(),
                req.getPassword(),
                req.getFullName(),
                req.getRoleName()
        );

        UserEntityDomain created = createUserInputPort.createUser(dto);
        return UserMapperRest.toResponse(created);
    }

    @GetMapping
    public List<userVResponseDto> listAll() {
        return listAllUserInputPort.listAll().stream()
                .map(UserMapperRest::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public userVResponseDto getById(@PathVariable UUID id) {
        return getUserByIdInputPort.getById(id)
                .map(UserMapperRest::toResponse)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PutMapping("/{id}")
    public userVResponseDto update(@PathVariable UUID id, @RequestBody userVRequestDto req) {
        UserUpdateDomain d = UserMapperRest.toDomain(req); // nuevo método que devuelve UserUpdateDomain
        d.setId(id);
        UserUpdateDomain updated = updateUserInputPort.update(d);
        return UserMapperRest.toResponse(updated);
    }

    @GetMapping("/customers")
    public ResponseEntity<List<UserResponseDto>> listAllCustomersForUser() {
        List<UserResponseDto> customers = listAllUserCustomersInputPort.listAllCustomers()
                .stream()
                .map(userMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(customers);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        deleteUserInputPort.delete(id);
    }
}