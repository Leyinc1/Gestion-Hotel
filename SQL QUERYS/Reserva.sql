--Cliente sql7(proced1)
CREATE PROCEDURE proced1
	@DNI NVARCHAR (100),
	@nombre NVARCHAR(100),
	@Fecha_de_nacimiento DATE,
	@Genero NVARCHAR(100),
	@Telefono NVARCHAR(20),
	@Email NVARCHAR(100)
AS
BEGIN
	INSERT INTO Cliente(DNI,Nombre,FechaNacimiento,Sexo,Telefono,Email)
	VALUES (@DNI,@Nombre,@Fecha_de_nacimiento,@Genero,@Telefono,@Email)
	RETURN SCOPE_IDENTITY()
END
--Cliente sql8(proced2)
CREATE PROCEDURE proced2_1
	@DNI NVARCHAR (100),
	@Nombre NVARCHAR (100),
	@Fecha_de_nacimiento DATE,
	@Fecha_inicio_contrato DATE,
	@Genero NVARCHAR(100),
	@Salario DECIMAL(10, 2),
	@Rol NVARCHAR(100),
	@Activo BIT
AS 
BEGIN
	INSERT INTO Empleado(DNI,Nombre,FechaNacimiento,FechaInicioContrato,Sexo,Salario,Rol,Activo)
	Values (@DNI,@Nombre,@Fecha_de_nacimiento,@Fecha_inicio_contrato,@Genero,@Salario,@Rol,@Activo)
	RETURN SCOPE_IDENTITY()
END
--Cliente sql9(proced3)
CREATE PROCEDURE proced3
	@Numero NVARCHAR(10),
	@Piso int,
	@Tipo_de_Abitacion NVARCHAR(50),
	@Precio decimal(10,2),
	@Estado NVARCHAR(20)
AS
BEGIN
	INSERT INTO Habitacion(Numero,Piso,Tipo_Abitacion,Precio,Estado)
	VALUES (@Numero,@Piso,@Tipo_de_Abitacion,@Precio,@Estado)
	RETURN SCOPE_IDENTITY()
END
--Cliente sql10(proced4)
create procedure proced4
	@Nombre NVARCHAR(100),
	@Categoria NVARCHAR(50),
	@Precio Decimal(10,2),
	@Disponible bit
AS
BEGIN
	INSERT INTO Menu(nombre,categoria,precio,disponible)
	values (@Nombre,@Categoria,@Precio,@Disponible)
	return SCOPE_IDENTITY()
END
--Cliente sql11(proced5)
create procedure proced5
	@Numero int,
	@Capacidad int,
	@ubicacion NVARCHAR(50),
	@estado nvarchar(20)
as 
begin
	insert into Mesa(numero,capacidad,ubicacion,estado)
	values (@Numero,@Capacidad,@ubicacion,@estado)
	return SCOPE_IDENTITY()
END
--Cliente sql12(proced6)
CREATE PROCEDURE proced6
	@FechaEntrada date,
    @FechaSalida date,
    @id_habitacion int,
    @id_servicio int,
    @DNI_cliente NVARCHAR(20),
    @id_empleado int,
    @CantidadPersonas int,
    @MetodoPago NVARCHAR(50),
    @Comentarios text,
    @Estado NVARCHAR(20)
AS
BEGIN
    INSERT INTO ReservaHabitacion(FechaEntrada, FechaSalida, id_habitacion, id_servicio, DNI_cliente, id_empleado, CantidadPersonas, MetodoPago, Comentarios, Estado)
    VALUES (@FechaEntrada, @FechaSalida, @id_habitacion, @id_servicio, @DNI_cliente,@id_empleado, @CantidadPersonas, @MetodoPago, @Comentarios, @Estado)
END
--Cliente sql13(proced7)
create procedure proced7
	@id_mesa int,
	@id_Menu int,
	@DNI_Cliente nvarchar(20),
	@id_empleado int,
	@fechahora datetime,
	@cantidadpersonas int,
	@estado nvarchar(20),
	@Comentarios text
as 
begin 
	insert into ReservaMesa(id_mesa,id_Menu,DNI_cliente,id_empleado,fecha_hora,cantidad_personas,estado,Comentarios)
	values (@id_mesa,@id_Menu,@DNI_Cliente,@id_empleado,@fechahora,@cantidadpersonas,@estado,@Comentarios)
END
--Cliente sql14(proced)
create procedure proced8
	@Tipo nvarchar (50),
	@Descripcion text ,
	@Precio decimal (10,2),
	@Disponible bit
as 
begin 
	insert into ServiciosExtra(Tipo,Descripcion,Precio,Disponible)
	values (@Tipo,@Descripcion,@Precio,@Disponible)
end
exec proced8 'aaa','aaa','2.00','1'
--Procedimientos complejos:
CREATE PROCEDURE sp_ObtenerHabitaciones
AS
BEGIN
    SELECT id_habitacion FROM Habitacion
    ORDER BY id_habitacion;
END;
GO
----------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerDetallesHabitacion_1
    @IdHabitacion INT
AS
BEGIN
    SELECT 
        Numero,
        Piso,
        Tipo_Abitacion,
        Precio,
        Estado
    FROM Habitaciones
    WHERE id_habitacion = @IdHabitacion;
END;
GO
--------------------------------------------------------------------------------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerUltimoIdHabitacion
AS
BEGIN
    SELECT ISNULL(MAX(id_habitacion), 0) AS UltimoId FROM Habitacion;
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerHabitacionPorId
    @idHabitacion INT
AS
BEGIN
    SELECT 
        id_habitacion,
        Numero,
        piso,
        Tipo_Abitacion,
        precio,
        estado
    FROM Habitacion
    WHERE id_habitacion = @idHabitacion
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerTodosIdsHabitaciones
AS
BEGIN
    SELECT id_habitacion 
    FROM Habitacion 
    ORDER BY id_habitacion
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerTodosIdsServicios
AS
BEGIN
    SELECT id_servicio 
    FROM ServiciosExtra 
    ORDER BY id_servicio
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerUltimoIdServicio
AS
BEGIN
    SELECT ISNULL(MAX(id_servicio), 0) AS UltimoId FROM ServiciosExtra;
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_ObtenerServicioPorId
    @idservicio INT
AS
BEGIN
    SELECT 
        id_servicio,
        Tipo,
        Descripcion,
        Precio,
        Disponible
    FROM ServiciosExtra
    WHERE id_servicio = @idservicio
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_ActualizarHabitacion
    @id_habitacion INT,
    @Numero NVARCHAR(10),
    @Piso INT,
    @Tipo_Abitacion NVARCHAR(50),
    @Precio DECIMAL(10,2),
    @Estado VARCHAR(20)
AS
BEGIN
    UPDATE Habitacion
    SET 
        Numero = @Numero,
        Piso = @Piso,
        Tipo_Abitacion = @Tipo_Abitacion,
        Precio = @Precio,
        Estado = @Estado
    WHERE id_habitacion = @id_habitacion;
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_EliminarHabitacionPorId
    @id_habitacion INT
AS
BEGIN
    DELETE FROM Habitacion
    WHERE id_habitacion = @id_habitacion;
END;
----------------------------------------------------------------------
CREATE PROCEDURE sp_AgregarServicioExtra
    @Tipo VARCHAR(50),
    @Descripcion TEXT,
    @Precio DECIMAL(10,2),
    @Disponible BIT
AS
BEGIN
    INSERT INTO ServiciosExtra (Tipo, Descripcion, Precio, Disponible)
    VALUES (@Tipo, @Descripcion, @Precio, @Disponible);
END;
----------------------------------------------------------------------
CREATE PROCEDURE sp_ActualizarServicio
    @id_servicio INT,
    @Tipo VARCHAR(50),
    @Descripcion TEXT,
    @Precio DECIMAL(10,2),
    @Disponible BIT
AS
BEGIN
    UPDATE ServiciosExtra
    SET 
        Tipo = @Tipo,
        Descripcion = @Descripcion,
        Precio = @Precio,
        Disponible = @Disponible
    WHERE id_servicio = @id_servicio;
END
----------------------------------------------------------------------
CREATE PROCEDURE sp_EliminarServicioPorId
    @id_servicio	 INT
AS
BEGIN
    DELETE FROM ServiciosExtra
    WHERE id_servicio = @id_servicio;
END;
----------------------------------------------------------------------
