package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "rolepermissions")
public class Rolepermission {
    @EmbeddedId
    private RolepermissionId id;

    @MapsId("roleRoleId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_role_id", nullable = false)
    private Role roleRole;

    @MapsId("permissionsPermissionsId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "permissions_permissions_id", nullable = false)
    private Permission permissionsPermissions;

}