CREATE DATABASE Hotel
USE Hotel
CREATE TABLE Cliente (
    DNI NVARCHAR(20) CONSTRAINT pk_dni_cliente PRIMARY KEY,
    Nombre NVARCHAR(100) NOT NULL,
    FechaNacimiento DATE,
    Sexo NVARCHAR(10),
    Telefono NVARCHAR(20),
    Email NVARCHAR(100)
);

CREATE TABLE Empleado (
    id_empleado INT IDENTITY(1,1) CONSTRAINT pk_id_empleado PRIMARY KEY,
    DNI NVARCHAR(20) NOT NULL,
    Nombre NVARCHAR(100) NOT NULL,
    FechaNacimiento DATE,
    FechaInicioContrato DATE NOT NULL,
    Sexo NVARCHAR(10),
    Salario DECIMAL(10,2),
    Rol NVARCHAR(50) NOT NULL,       -- Recepcionista, Camarero, Limpieza, etc.
    Activo BIT DEFAULT 1
);
CREATE TABLE Habitacion (
    id_habitacion INT IDENTITY(1,1) PRIMARY KEY,
    Numero NVARCHAR(10),             
    Piso INT,                        
    Tipo_Abitacion NVARCHAR(50),                
    Precio DECIMAL(10,2),            
    Estado VARCHAR(20)               
);

CREATE TABLE ServiciosExtra (
    id_servicio INT IDENTITY(1,1) CONSTRAINT pk_id_servicio PRIMARY KEY,
    Tipo VARCHAR(50),                
    Descripcion TEXT,                
    Precio DECIMAL(10,2),            
    Disponible BIT                
);


CREATE TABLE ReservaHabitacion (
    id_reserva INT IDENTITY(1,1) CONSTRAINT pk_id_reserva PRIMARY KEY,
    FechaEntrada DATE,
    FechaSalida DATE,
    id_habitacion INT CONSTRAINT fk_id_habitacion REFERENCES Habitacion(id_habitacion),
    id_servicio INT CONSTRAINT fk_id_servicio REFERENCES ServiciosExtra(id_servicio),
    DNI_cliente NVARCHAR(20) CONSTRAINT fk_dni_cliente REFERENCES Cliente(DNI),
    id_empleado INT CONSTRAINT fk_id_empleado REFERENCES Empleado(id_empleado),
    CantidadPersonas INT,            
    MetodoPago NVARCHAR(50),         
    Comentarios TEXT,                
    Estado NVARCHAR(20) DEFAULT 'Confirmada' -- Confirmada, Cancelada, En curso, Finalizada
);


CREATE TABLE Mesa (
    id_mesa INT IDENTITY(1,1) PRIMARY KEY,
    numero INT NOT NULL,
    capacidad INT NOT NULL,          
    ubicacion NVARCHAR(50),          
    estado NVARCHAR(20) DEFAULT 'Libre' 
);

-- Tabla Menu
CREATE TABLE Menu (
    id_Menu INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(100) NOT NULL,
    categoria NVARCHAR(50),          
    precio DECIMAL(10,2) NOT NULL,
    disponible BIT DEFAULT 1
);


CREATE TABLE ReservaMesa (
    id_reserva INT IDENTITY(1,1) PRIMARY KEY,
    id_mesa INT NOT NULL FOREIGN KEY REFERENCES Mesa(id_mesa),
	id_Menu INT NOT NULL FOREIGN KEY REFERENCES Menu(id_Menu),
    DNI_cliente NVARCHAR(20) FOREIGN KEY REFERENCES Cliente(DNI),
    id_empleado INT FOREIGN KEY REFERENCES Empleado(id_empleado),
    fecha_hora DATETIME NOT NULL,    
    cantidad_personas INT NOT NULL,
    estado NVARCHAR(20) DEFAULT 'Confirmada',
    Comentarios TEXT
);

