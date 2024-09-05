package com.example.demo.services.interfaces;

import com.example.demo.model.*;
import java.util.List;

public interface RoleService {
	public List<Role> showAllRoles();
	public Role findByName(String name);
	public void saveRole(Role rol);
	public void delete(Role rol);
	
	//managa permission
	public void  addPermission(Rolepermission rolPer);
	public List<Rolepermission>  searchRolebyPermission(Permission permissionsPermissions);
	public List<Rolepermission>  findByRoleRole(Role roleRole);
}
