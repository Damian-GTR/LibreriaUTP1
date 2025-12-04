CREATE SEQUENCE seq_usuario
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE usuario (
	id_usuario      int NOT NULL DEFAULT nextval('seq_usuario'::regclass),
	correo 	   varchar(100) NOT NULL,
	clave  varchar(200) NOT NULL,
	estado 				  int NOT NULL,
	CONSTRAINT pk_usuario PRIMARY KEY (id_usuario)
);

CREATE SEQUENCE seq_cliente
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE cliente (
	id_cliente      int NOT NULL DEFAULT nextval('seq_cliente'::regclass),
	dni 	   varchar(8) NOT NULL,
	nombres 	   varchar(100) NOT NULL,
	apellidos 	   varchar(100) NOT NULL,
	direccion 	   varchar(200) NULL,
	distrito 	   varchar(200) NULL,
	correo 	   varchar(100) NOT NULL,
	celular 	   varchar(9) NULL,
	CONSTRAINT pk_cliente PRIMARY KEY (id_cliente)
);

CREATE SEQUENCE seq_categoria
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE categoria (
	id_categoria      int NOT NULL DEFAULT nextval('seq_categoria'::regclass),
	nombre 	   varchar(100) NOT NULL,
	descripcion 	   varchar(300) NOT NULL,
	CONSTRAINT pk_categoria PRIMARY KEY (id_categoria)
);

CREATE SEQUENCE seq_producto
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE producto (
	id_producto      int NOT NULL DEFAULT nextval('seq_producto'::regclass),
	nombre 	   varchar(100) NOT NULL,
	precio 	   numeric(10, 2) NOT NULL,
	stock 	int NOT NULL,
	id_categoria 	int NOT NULL,
	color 	varchar(50) NOT NULL,
	dimensiones 	varchar(50) NOT NULL,
	num_serie 	varchar(50) NOT NULL,
	descripcion 	varchar(300) NOT NULL,
	CONSTRAINT pk_producto PRIMARY KEY (id_producto),
	CONSTRAINT fk_producto_cate FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria)
);

CREATE SEQUENCE seq_delevery
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE delevery (
	id_delevery      int NOT NULL DEFAULT nextval('seq_delevery'::regclass),
	dni 	   varchar(8) NOT NULL,
	nombres 	   varchar(100) NOT NULL,
	apellidos 	   varchar(100) NOT NULL,
	CONSTRAINT pk_delevery PRIMARY KEY (id_delevery)
);

CREATE SEQUENCE seq_pedido
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE pedido (
	id_pedido      int NOT NULL DEFAULT nextval('seq_pedido'::regclass),
	numero_pedido 	   varchar(100) NULL,
	fecha_pedido 	   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
	fecha_entrega 	TIMESTAMP NULL,
	id_delevery 	int NULL,
	id_cliente 	int NOT NULL,
	id_usuario int NOT NULL,
	observacion 	varchar(300) NULL,
	subtotal 	numeric(10, 2) NULL,
	igv 	numeric(10, 2) NULL,
	total 	numeric(10, 2) NULL,
	CONSTRAINT pk_pedido PRIMARY KEY (id_pedido),
	CONSTRAINT fk_pedido_dele FOREIGN KEY (id_delevery) REFERENCES delevery(id_delevery),
	CONSTRAINT fk_pedido_clie FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),
	CONSTRAINT fk_pedido_usua FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

CREATE SEQUENCE seq_detalle_pedido
   INCREMENT 1
   START 1
   MINVALUE 1
   MAXVALUE 99999
   CACHE 1;

CREATE TABLE detalle_pedido (
	id_detalle_pedido      int NOT NULL DEFAULT nextval('seq_detalle_pedido'::regclass),
	id_pedido 	int NOT NULL,
	id_producto 	int NOT NULL,
	precio_unitario 	   numeric(10, 2) NOT NULL,
	cantidad 	   int NOT NULL,
	precio_total 	numeric(10, 2) NULL,
	CONSTRAINT pk_detalle_pedido PRIMARY KEY (id_detalle_pedido),
	CONSTRAINT fk_detalle_pedido_pedi FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido),
	CONSTRAINT fk_detalle_pedido_prod FOREIGN KEY (id_producto) REFERENCES producto(id_producto)
);
