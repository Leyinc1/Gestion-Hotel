CREATE TABLE Usuario (
    id_usuario INT PRIMARY KEY IDENTITY(1,1),
    usuario VARCHAR(50) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    id_empleado INT NOT NULL,
    activo BIT DEFAULT 1,
    FOREIGN KEY (id_empleado) REFERENCES Empleado(id_empleado)
);

CREATE PROCEDURE sp_ValidarLogin
    @usuario VARCHAR(50),
    @contrasena VARCHAR(50)
AS
BEGIN
    SET NOCOUNT ON;

    SELECT E.id_empleado, E.Nombre
    FROM Usuario U
    INNER JOIN Empleado E ON U.id_empleado = E.id_empleado
    WHERE U.usuario = @usuario
      AND U.contrasena = @contrasena
      AND E.Activo = 1
END

ALTER TABLE Usuario ADD es_superusuario BIT DEFAULT 0
ALTER TABLE Habitacion ADD Activo BIT DEFAULT 0

ALTER PROCEDURE sp_ValidarLogin
    @usuario VARCHAR(50),
    @contrasena VARCHAR(50)
AS
BEGIN
    SET NOCOUNT ON;

    SELECT 
        E.id_empleado,
        E.Nombre,
        U.es_superusuario
    FROM Usuario U
    INNER JOIN Empleado E ON U.id_empleado = E.id_empleado
    WHERE U.usuario = @usuario
      AND U.contrasena = @contrasena
      AND E.Activo = 1
END

CREATE PROCEDURE sp_ValidarLoginConRol
    @usuario VARCHAR(50),
    @contrasena VARCHAR(50)
AS
BEGIN
    SET NOCOUNT ON;

    SELECT 
        E.id_empleado, 
        E.Nombre,
        U.es_superusuario -- Se asume que esta columna existe en la tabla Usuario
    FROM Usuario U
    INNER JOIN Empleado E ON U.id_empleado = E.id_empleado
    WHERE U.usuario = @usuario
      AND U.contrasena = @contrasena
      AND E.Activo = 1
END
select * from Empleado;
INSERT INTO Empleado (DNI, Nombre, FechaNacimiento, FechaInicioContrato, Sexo, Salario, Rol) VALUES
('12345678', 'Juan Pérez', '1985-05-12', '2020-01-15', 'M', 1500.00, 'Recepcionista'),
('87654321', 'Yoel Miranda', '1990-08-23', '2018-06-01', 'M', 2500.00, 'Gerente'),
('11223344', 'Carlos Rodríguez', '1988-11-30', '2021-03-20', 'M', 1200.00, 'Conserje');

INSERT INTO Usuario (usuario, contrasena, id_empleado, activo, es_superusuario) VALUES
('juanp', 'contrasena1', 1, 1, 0),
('yoelm', '123456789', 2, 1, 1),
('carlosr', 'contrasena3', 3, 1, 0);

SET IDENTITY_INSERT Habitacion ON;

-- Ahora puedes insertar con IDs explícitos
INSERT INTO Habitacion (id_habitacion, Numero, Piso, Tipo_Abitacion, Precio, Estado) 
VALUES
(2, '103', 1, 'nada', 100, 1),
(3, '104', 1, 'nada', 100, 1);

-- No olvides desactivar IDENTITY_INSERT después
SET IDENTITY_INSERT Habitacion OFF;
CREATE PROCEDURE sp_ObtenerSiguienteIdHabitacion
AS
BEGIN
    DECLARE @SiguienteId INT = 1
    
    -- Busca el primer hueco disponible
    SELECT @SiguienteId = MIN(t1.id_habitacion + 1)
    FROM Habitacion t1
    WHERE NOT EXISTS (
        SELECT 1 FROM Habitacion t2 
        WHERE t2.id_habitacion = t1.id_habitacion + 1
    )
    
    -- Si no hay huecos, toma el máximo + 1
    IF @SiguienteId IS NULL
        SELECT @SiguienteId = ISNULL(MAX(id_habitacion), 0) + 1 FROM Habitacion
    
    SELECT @SiguienteId AS SiguienteId
END

select * from Habitacion

CREATE OR ALTER PROCEDURE sp_ObtenerSiguienteIdHabitacion
AS
BEGIN
    DECLARE @SiguienteId INT = 1
    
    -- Busca el primer ID faltante en la secuencia
    SELECT @SiguienteId = MIN(t1.id_habitacion + 1)
    FROM Habitacion t1
    WHERE NOT EXISTS (
        SELECT 1 FROM Habitacion t2 
        WHERE t2.id_habitacion = t1.id_habitacion + 1
    )
    AND t1.id_habitacion < (SELECT MAX(id_habitacion) FROM Habitacion)
    
    -- Si no hay huecos o la tabla está vacía
    IF @SiguienteId IS NULL
        SELECT @SiguienteId = ISNULL(MAX(id_habitacion), 0) + 1 FROM Habitacion
    
    SELECT @SiguienteId AS SiguienteId
END

CREATE PROCEDURE sp_ObtenerSiguienteIdEmpleado
AS
BEGIN
    SELECT ISNULL(MAX(id_empleado), 0) + 1 AS SiguienteId
    FROM Empleado;
END

CREATE PROCEDURE sp_ObtenerEmpleadoPorDNI
    @DNI VARCHAR(20)
AS
BEGIN
    SELECT 
        id_empleado,
        DNI,
        Nombre,
        CONVERT(VARCHAR(10), FechaNacimiento, 120) AS FechaNacimiento,
        CONVERT(VARCHAR(10), FechaInicioContrato, 120) AS FechalnicioContrato,
        Sexo,
        Salario,
        Rol,
        Activo
    FROM Empleado
    WHERE DNI = @DNI;
END

CREATE OR ALTER PROCEDURE sp_ActualizarEmpleado
    @DNI VARCHAR(20),
    @Rol VARCHAR(50),
    @Activo BIT,
    @Salario DECIMAL(10,2)
AS
BEGIN
    BEGIN TRY
        BEGIN TRANSACTION;
        
        UPDATE Empleado
        SET 
            Rol = @Rol,
            Activo = @Activo,
            Salario = @Salario
        WHERE DNI = @DNI;
        
        COMMIT TRANSACTION;
        RETURN 1; -- Éxito
    END TRY
    BEGIN CATCH
        ROLLBACK TRANSACTION;
        RETURN 0; -- Fallo
    END CATCH
END
select * from Empleado

--========================================
CREATE PROCEDURE ModificarCliente
    @DNI NVARCHAR(20),
    @Nombre NVARCHAR(100) = NULL,
    @FechaNacimiento DATE = NULL,
    @Sexo NVARCHAR(10) = NULL,
    @Telefono NVARCHAR(20) = NULL,
    @Email NVARCHAR(100) = NULL
AS
BEGIN
    IF NOT EXISTS (SELECT 1 FROM dbo.Cliente WHERE DNI = @DNI)
    BEGIN
        SELECT 'Error: Cliente no encontrado' AS Mensaje;
        RETURN;
    END
    
    UPDATE dbo.Cliente
    SET 
        Nombre = ISNULL(@Nombre, Nombre),
        FechaNacimiento = ISNULL(@FechaNacimiento, FechaNacimiento),
        Sexo = ISNULL(@Sexo, Sexo),
        Telefono = ISNULL(@Telefono, Telefono),
        Email = ISNULL(@Email, Email)
    WHERE 
        DNI = @DNI;
    
    SELECT 'Cliente actualizado correctamente' AS Mensaje;
END

CREATE PROCEDURE ModificarReservaHabitacion
    @id_reserva INT,
    @FechaEntrada DATE = NULL,
    @FechaSalida DATE = NULL,
    @id_habitacion INT = NULL,
    @id_servicio INT = NULL,
    @DNI_cliente NVARCHAR(20) = NULL,
    @id_empleado INT = NULL,
    @CantidadPersonas INT = NULL,
    @MetodoPago NVARCHAR(50) = NULL,
    @Comentarios TEXT = NULL,
    @Estado NVARCHAR(20) = NULL
AS
BEGIN
    UPDATE dbo.ReservaHabitacion
    SET 
        FechaEntrada = ISNULL(@FechaEntrada, FechaEntrada),
        FechaSalida = ISNULL(@FechaSalida, FechaSalida),
        id_habitacion = ISNULL(@id_habitacion, id_habitacion),
        id_servicio = ISNULL(@id_servicio, id_servicio),
        DNI_cliente = ISNULL(@DNI_cliente, DNI_cliente),
        id_empleado = ISNULL(@id_empleado, id_empleado),
        CantidadPersonas = ISNULL(@CantidadPersonas, CantidadPersonas),
        MetodoPago = ISNULL(@MetodoPago, MetodoPago),
        Comentarios = ISNULL(@Comentarios, Comentarios),
        Estado = ISNULL(@Estado, Estado)
    WHERE 
        id_reserva = @id_reserva;
    SELECT 'Reserva actualizada correctamente' AS Mensaje;
END