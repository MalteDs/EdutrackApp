  package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "userrole")
public class Userrole {
    @EmbeddedId
    private UserroleId id;

    @MapsId("userCourseId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_course_id", nullable = false)
    private User userCourse;

    @MapsId("roleRoleId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_role_id", nullable = false)
    private Role roleRole;

	public UserroleId getId() {
		return id;
	}

	public void setId(UserroleId id) {
		this.id = id;
	}

	public User getUserCourse() {
		return userCourse;
	}

	public void setUserCourse(User userCourse) {
		this.userCourse = userCourse;
	}

	public Role getRoleRole() {
		return roleRole;
	}

	public void setRoleRole(Role roleRole) {
		this.roleRole = roleRole;
	}

}