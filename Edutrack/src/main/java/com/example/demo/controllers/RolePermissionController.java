import com.example.demo.model.Permission;
import com.example.demo.model.Role;
import com.example.demo.model.RolepermissionId;
import com.example.demo.model.Rolepermission;
import com.example.demo.services.interfaces.RoleService;
import com.example.demo.services.interfaces.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
public class RolePermissionController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private PermissionService permissionService;

    // Endpoint para asociar un permiso a un rol
    @PostMapping("/assignPermission")
    public ResponseEntity<String> assignPermissionToRole(
            @RequestParam String roleName, 
            @RequestParam String permissionName) {
        try {
            Role role = roleService.findByName(roleName);
            Permission permission = permissionService.findByName(permissionName);

            if (role == null || permission == null) {
                return new ResponseEntity<>("Rol o permiso no encontrado", HttpStatus.NOT_FOUND);
            }

            // Crear la clave compuesta
            RolepermissionId rolePermissionId = new RolepermissionId();
            rolePermissionId.setRoleId(role.getId());
            rolePermissionId.setPermissionId(permission.getId());

            // Crear la relación entre el rol y el permiso
            Rolepermission rolePermission = new Rolepermission();
            rolePermission.setId(rolePermissionId);
            rolePermission.setRole(role);
            rolePermission.setPermission(permission);

            // Guardar la relación
            roleService.addPermission(rolePermission);

            return new ResponseEntity<>("Permiso asignado exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al asignar permiso: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
