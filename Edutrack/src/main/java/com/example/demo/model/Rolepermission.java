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

	public RolepermissionId getId() {
		return id;
	}

	public void setId(RolepermissionId id) {
		this.id = id;
	}

	public Role getRoleRole() {
		return roleRole;
	}

	public void setRoleRole(Role roleRole) {
		this.roleRole = roleRole;
	}

	public Permission getPermissionsPermissions() {
		return permissionsPermissions;
	}

	public void setPermissionsPermissions(Permission permissionsPermissions) {
		this.permissionsPermissions = permissionsPermissions;
	}

}