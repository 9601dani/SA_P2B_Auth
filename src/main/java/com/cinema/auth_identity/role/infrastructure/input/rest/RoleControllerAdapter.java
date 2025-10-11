package com.cinema.auth_identity.role.infrastructure.input.rest;

import com.cinema.auth_identity.common.infrastructure.annotation.WebAdapter;
import com.cinema.auth_identity.role.application.ports.input.ListAllRolesWithoutAdminInputPort;
import com.cinema.auth_identity.role.infrastructure.input.rest.dto.RolesResponseDto;
import com.cinema.auth_identity.role.infrastructure.input.rest.mapper.RoleMapperRest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/roles")
@WebAdapter
@RequiredArgsConstructor
public class RoleControllerAdapter {

    private final RoleMapperRest mapperRest;
    private final ListAllRolesWithoutAdminInputPort listAllRolesWithoutAdminInputPort;

    @GetMapping()
    public ResponseEntity<List<RolesResponseDto>> listAllRoles() {
        List<RolesResponseDto> roles = listAllRolesWithoutAdminInputPort.listAllRoles()
                .stream()
                .map(mapperRest::toResponseDto)
                .toList();
        
        return ResponseEntity.ok(roles);
    }

}
