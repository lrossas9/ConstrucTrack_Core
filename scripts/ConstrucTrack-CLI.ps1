# Script para interactuar con la API de ConstrucTrack
$baseUrl = "http://localhost:8080/api"

function Show-Menu {
    Clear-Host
    Write-Host "=== ConstrucTrack - Menu Principal ===" -ForegroundColor Cyan
    Write-Host "1. Gestionar Obras"
    Write-Host "2. Gestionar Usuarios"
    Write-Host "3. Gestionar Empleados"
    Write-Host "4. Gestionar Materiales"
    Write-Host "0. Salir"
    Write-Host "=================================="
}

function Show-SubMenu {
    param ($entidad)
    Clear-Host
    Write-Host "=== Gestión de $entidad ===" -ForegroundColor Cyan
    Write-Host "1. Listar todos"
    Write-Host "2. Buscar por ID"
    Write-Host "3. Crear nuevo"
    Write-Host "4. Actualizar"
    Write-Host "5. Eliminar"
    Write-Host "0. Volver al menú principal"
    Write-Host "=================================="
}

function Invoke-ApiRequest {
    param (
        [string]$endpoint,
        [string]$method = "Get",
        $body = $null
    )
    
    try {
        $params = @{
            Uri = "$baseUrl/$endpoint"
            Method = $method
            ContentType = "application/json"
        }
        
        if ($body) {
            $params.Body = ($body | ConvertTo-Json)
        }
        
        $response = Invoke-RestMethod @params
        return $response
    }
    catch {
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
        return $null
    }
}

function Get-UserInput {
    param ($prompt)
    Write-Host $prompt -ForegroundColor Yellow
    return Read-Host
}

function Handle-Obras {
    $continuar = $true
    while ($continuar) {
        Show-SubMenu "Obras"
        $opcion = Read-Host "Seleccione una opción"
        
        switch ($opcion) {
            1 {
                $obras = Invoke-ApiRequest "obras"
                Write-Host "`nLista de Obras:" -ForegroundColor Green
                $obras | Format-Table -Property id, nombre, descripcion -AutoSize
                pause
            }
            2 {
                $id = Get-UserInput "Ingrese el ID de la obra"
                $obra = Invoke-ApiRequest "obras/$id"
                if ($obra) {
                    Write-Host "`nDetalles de la Obra:" -ForegroundColor Green
                    $obra | Format-List
                }
                pause
            }
            3 {
                $obra = @{
                    nombre = Get-UserInput "Ingrese el nombre de la obra"
                    descripcion = Get-UserInput "Ingrese la descripción"
                }
                $result = Invoke-ApiRequest "obras" -method "Post" -body $obra
                if ($result) {
                    Write-Host "Obra creada exitosamente" -ForegroundColor Green
                }
                pause
            }
            4 {
                $id = Get-UserInput "Ingrese el ID de la obra a actualizar"
                $obra = @{
                    nombre = Get-UserInput "Ingrese el nuevo nombre"
                    descripcion = Get-UserInput "Ingrese la nueva descripción"
                }
                $result = Invoke-ApiRequest "obras/$id" -method "Put" -body $obra
                if ($result) {
                    Write-Host "Obra actualizada exitosamente" -ForegroundColor Green
                }
                pause
            }
            5 {
                $id = Get-UserInput "Ingrese el ID de la obra a eliminar"
                Invoke-ApiRequest "obras/$id" -method "Delete"
                Write-Host "Obra eliminada exitosamente" -ForegroundColor Green
                pause
            }
            0 { $continuar = $false }
        }
    }
}

function Handle-Usuarios {
    $continuar = $true
    while ($continuar) {
        Show-SubMenu "Usuarios"
        $opcion = Read-Host "Seleccione una opción"
        
        switch ($opcion) {
            1 {
                $usuarios = Invoke-ApiRequest "usuarios"
                Write-Host "`nLista de Usuarios:" -ForegroundColor Green
                $usuarios | Format-Table -Property id, username, nombre, apellido, email, rol -AutoSize
                pause
            }
            2 {
                $id = Get-UserInput "Ingrese el ID del usuario"
                $usuario = Invoke-ApiRequest "usuarios/$id"
                if ($usuario) {
                    Write-Host "`nDetalles del Usuario:" -ForegroundColor Green
                    $usuario | Format-List
                }
                pause
            }
            3 {
                $usuario = @{
                    username = Get-UserInput "Ingrese el nombre de usuario"
                    password = Get-UserInput "Ingrese la contraseña"
                    nombre = Get-UserInput "Ingrese el nombre"
                    apellido = Get-UserInput "Ingrese el apellido"
                    email = Get-UserInput "Ingrese el email"
                    rol = Get-UserInput "Ingrese el rol (ADMIN/SUPERVISOR/EMPLEADO)"
                }
                $result = Invoke-ApiRequest "usuarios" -method "Post" -body $usuario
                if ($result) {
                    Write-Host "Usuario creado exitosamente" -ForegroundColor Green
                }
                pause
            }
            4 {
                $id = Get-UserInput "Ingrese el ID del usuario a actualizar"
                $usuario = @{
                    username = Get-UserInput "Ingrese el nuevo nombre de usuario"
                    nombre = Get-UserInput "Ingrese el nuevo nombre"
                    apellido = Get-UserInput "Ingrese el nuevo apellido"
                    email = Get-UserInput "Ingrese el nuevo email"
                    rol = Get-UserInput "Ingrese el nuevo rol (ADMIN/SUPERVISOR/EMPLEADO)"
                }
                $result = Invoke-ApiRequest "usuarios/$id" -method "Put" -body $usuario
                if ($result) {
                    Write-Host "Usuario actualizado exitosamente" -ForegroundColor Green
                }
                pause
            }
            5 {
                $id = Get-UserInput "Ingrese el ID del usuario a eliminar"
                Invoke-ApiRequest "usuarios/$id" -method "Delete"
                Write-Host "Usuario eliminado exitosamente" -ForegroundColor Green
                pause
            }
            0 { $continuar = $false }
        }
    }
}

function Handle-Empleados {
    $continuar = $true
    while ($continuar) {
        Show-SubMenu "Empleados"
        $opcion = Read-Host "Seleccione una opción"
        
        switch ($opcion) {
            1 {
                $empleados = Invoke-ApiRequest "empleados"
                Write-Host "`nLista de Empleados:" -ForegroundColor Green
                $empleados | Format-Table -Property id, nombre, apellido, documento, cargo -AutoSize
                pause
            }
            2 {
                $id = Get-UserInput "Ingrese el ID del empleado"
                $empleado = Invoke-ApiRequest "empleados/$id"
                if ($empleado) {
                    Write-Host "`nDetalles del Empleado:" -ForegroundColor Green
                    $empleado | Format-List
                }
                pause
            }
            3 {
                $empleado = @{
                    nombre = Get-UserInput "Ingrese el nombre"
                    apellido = Get-UserInput "Ingrese el apellido"
                    documento = Get-UserInput "Ingrese el documento"
                    tipoDocumento = Get-UserInput "Ingrese el tipo de documento"
                    cargo = Get-UserInput "Ingrese el cargo"
                    salario = [double](Get-UserInput "Ingrese el salario")
                }
                $result = Invoke-ApiRequest "empleados" -method "Post" -body $empleado
                if ($result) {
                    Write-Host "Empleado creado exitosamente" -ForegroundColor Green
                }
                pause
            }
            4 {
                $id = Get-UserInput "Ingrese el ID del empleado a actualizar"
                $empleado = @{
                    nombre = Get-UserInput "Ingrese el nuevo nombre"
                    apellido = Get-UserInput "Ingrese el nuevo apellido"
                    documento = Get-UserInput "Ingrese el nuevo documento"
                    tipoDocumento = Get-UserInput "Ingrese el nuevo tipo de documento"
                    cargo = Get-UserInput "Ingrese el nuevo cargo"
                    salario = [double](Get-UserInput "Ingrese el nuevo salario")
                }
                $result = Invoke-ApiRequest "empleados/$id" -method "Put" -body $empleado
                if ($result) {
                    Write-Host "Empleado actualizado exitosamente" -ForegroundColor Green
                }
                pause
            }
            5 {
                $id = Get-UserInput "Ingrese el ID del empleado a eliminar"
                Invoke-ApiRequest "empleados/$id" -method "Delete"
                Write-Host "Empleado eliminado exitosamente" -ForegroundColor Green
                pause
            }
            0 { $continuar = $false }
        }
    }
}

function Handle-Materiales {
    $continuar = $true
    while ($continuar) {
        Show-SubMenu "Materiales"
        $opcion = Read-Host "Seleccione una opción"
        
        switch ($opcion) {
            1 {
                $materiales = Invoke-ApiRequest "materiales"
                Write-Host "`nLista de Materiales:" -ForegroundColor Green
                $materiales | Format-Table -Property id, nombre, unidadMedida, precioUnitario, stockActual -AutoSize
                pause
            }
            2 {
                $id = Get-UserInput "Ingrese el ID del material"
                $material = Invoke-ApiRequest "materiales/$id"
                if ($material) {
                    Write-Host "`nDetalles del Material:" -ForegroundColor Green
                    $material | Format-List
                }
                pause
            }
            3 {
                $material = @{
                    nombre = Get-UserInput "Ingrese el nombre"
                    unidadMedida = Get-UserInput "Ingrese la unidad de medida"
                    precioUnitario = [double](Get-UserInput "Ingrese el precio unitario")
                    descripcion = Get-UserInput "Ingrese la descripción"
                    stockActual = [int](Get-UserInput "Ingrese el stock actual")
                    stockMinimo = [int](Get-UserInput "Ingrese el stock mínimo")
                }
                $result = Invoke-ApiRequest "materiales" -method "Post" -body $material
                if ($result) {
                    Write-Host "Material creado exitosamente" -ForegroundColor Green
                }
                pause
            }
            4 {
                $id = Get-UserInput "Ingrese el ID del material a actualizar"
                $material = @{
                    nombre = Get-UserInput "Ingrese el nuevo nombre"
                    unidadMedida = Get-UserInput "Ingrese la nueva unidad de medida"
                    precioUnitario = [double](Get-UserInput "Ingrese el nuevo precio unitario")
                    descripcion = Get-UserInput "Ingrese la nueva descripción"
                    stockActual = [int](Get-UserInput "Ingrese el nuevo stock actual")
                    stockMinimo = [int](Get-UserInput "Ingrese el nuevo stock mínimo")
                }
                $result = Invoke-ApiRequest "materiales/$id" -method "Put" -body $material
                if ($result) {
                    Write-Host "Material actualizado exitosamente" -ForegroundColor Green
                }
                pause
            }
            5 {
                $id = Get-UserInput "Ingrese el ID del material a eliminar"
                Invoke-ApiRequest "materiales/$id" -method "Delete"
                Write-Host "Material eliminado exitosamente" -ForegroundColor Green
                pause
            }
            0 { $continuar = $false }
        }
    }
}

# Menú principal
$continuar = $true
while ($continuar) {
    Show-Menu
    $opcion = Read-Host "Seleccione una opción"
    
    switch ($opcion) {
        1 { Handle-Obras }
        2 { Handle-Usuarios }
        3 { Handle-Empleados }
        4 { Handle-Materiales }
        0 { $continuar = $false }
    }
}