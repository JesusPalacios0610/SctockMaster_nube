-- Unifica los nombres de rol con la documentación: "Administrador" y "Almacén".
-- El administrador inicial se había creado con el valor "ADMIN".
UPDATE usuario SET rol = 'Administrador' WHERE UPPER(TRIM(rol)) IN ('ADMIN', 'ADMINISTRADOR');
UPDATE usuario SET rol = 'Almacén'       WHERE UPPER(TRIM(rol)) IN ('ALMACEN', 'ALMACÉN');
