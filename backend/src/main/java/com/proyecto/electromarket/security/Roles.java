package com.proyecto.electromarket.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

/**
 * Fuente única de los nombres de rol. Deben coincidir con los valores de la columna
 * {@code usuario.rol} en la base de datos y con la documentación del proyecto.
 */
public final class Roles {

    public static final String ADMINISTRADOR = "Administrador";
    public static final String ALMACEN = "Almacén";

    // Nombres usados en hasRole()/hasAnyRole() (Spring agrega el prefijo ROLE_).
    public static final String ADMINISTRADOR_AUTH = "ADMINISTRADOR";
    public static final String ALMACEN_AUTH = "ALMACEN";

    private Roles() {
    }

    /** "Almacén" -> ROLE_ALMACEN, "Administrador" -> ROLE_ADMINISTRADOR (sin tildes, en mayúsculas). */
    public static List<GrantedAuthority> authoritiesOf(String rol) {
        if (rol == null || rol.isBlank()) {
            return List.of();
        }
        String sinTildes = Normalizer.normalize(rol.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        String authority = "ROLE_" + sinTildes.toUpperCase(Locale.ROOT).replace(' ', '_');
        return List.of(new SimpleGrantedAuthority(authority));
    }
}
