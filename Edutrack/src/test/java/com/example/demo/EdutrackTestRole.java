import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.model.Permission;
import com.example.demo.model.Role;
import com.example.demo.model.Rolepermission;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.RolepermissionRepository;
import com.example.demo.services.impl.RoleServiceImpl;

public class EdutrackTestRole {
    @Mock
    private RoleRepository roleRepo;

    @Mock
    private RolepermissionRepository rolePermissionRepo;

    @InjectMocks
    private RoleServiceImpl roleService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testShowAllRoles() {
        // Crear una lista simulada de roles
        List<Role> roles = new ArrayList<>();
        Role role1 = new Role();
        Role role2 = new Role();
        roles.add(role1);
        roles.add(role2);

        // Configurar el mock para que devuelva la lista de roles
        when(roleRepo.findAll()).thenReturn(roles);

        // Llamar al método del servicio
        List<Role> result = roleService.showAllRoles();

        // Verificar que el resultado sea el esperado
        assertEquals(2, result.size());
        verify(roleRepo, times(1)).findAll();
    }

    @Test
    public void testFindByName() {
        // Crear un rol simulado
        Role role = new Role();
        role.setName("Admin");

        // Configurar el mock para que devuelva el rol cuando se busque por nombre
        when(roleRepo.findByName("Admin")).thenReturn(role);

        // Llamar al método del servicio
        Role result = roleService.findByName("Admin");

        // Verificar que el rol devuelto sea el correcto
        assertNotNull(result);
        assertEquals("Admin", result.getName());
        verify(roleRepo, times(1)).findByName("Admin");
    }

    @Test
    public void testSaveRole() {
        // Crear un rol simulado
        Role role = new Role();
        role.setName("User");

        // Llamar al método del servicio
        roleService.saveRole(role);

        // Verificar que se haya guardado el rol
        verify(roleRepo, times(1)).save(role);
    }

    @Test
    public void testDeleteRole() {
        // Crear un rol simulado
        Role role = new Role();
        role.setName("User");

        // Llamar al método del servicio
        roleService.delete(role);

        // Verificar que se haya eliminado el rol
        verify(roleRepo, times(1)).delete(role);
    }

    @Test
    public void testAddPermission() {
        // Crear una relación de permiso simulado
        Rolepermission rolePermission = new Rolepermission();
        
        // Llamar al método del servicio
        roleService.addPermission(rolePermission);

        // Verificar que se haya agregado el permiso
        verify(rolePermissionRepo, times(1)).save(rolePermission);
    }

    @Test
    public void testSearchRoleByPermission() {
    // Crear un permiso simulado (si es necesario para la prueba)
    Permission permission = new Permission();
    permission.setName("READ");

    // En lugar de when(rolePermissionRepo.findByPermission(permission)), usa un método existente
    // Aquí podrías simular un método existente que sea más adecuado
    List<Rolepermission> rolePermissionList = new ArrayList<>();
    when(rolePermissionRepo.findAll()).thenReturn(rolePermissionList);

    // Llamar al método del servicio que usa el repositorio existente
    List<Rolepermission> result = roleService.searchRolebyPermission(permission);

    // Verificar que el resultado sea el esperado
    assertEquals(0, result.size());
}

}
