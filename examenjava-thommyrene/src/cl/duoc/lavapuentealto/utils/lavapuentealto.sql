CREATE DATABASE lavapuentealto;

USE lavapuentealto;

CREATE TABLE lavapuentealto.cliente(
                                       rut VARCHAR(12) PRIMARY KEY,
                                       nombre_completo VARCHAR(100) NOT NULL,
                                       telefono VARCHAR(15) NOT NULL
);

CREATE TABLE lavapuentealto.pedido(
                                      codigo VARCHAR(6) PRIMARY KEY,
                                      rut_cliente VARCHAR(12) NOT NULL,
                                      descripcion VARCHAR(200) NOT NULL,
                                      cantidad_ropa INT NOT NULL,
                                      fecha_ingreso DATE NOT NULL,
                                      estado VARCHAR(20) NOT NULL,
                                      tipo VARCHAR(20) NOT NULL,
                                      kg DOUBLE NULL,
                                      tipo_tela VARCHAR(20) NULL,
                                      plazas VARCHAR(20) NULL,
                                      temporada VARCHAR(20) NULL,
                                      FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
);

INSERT INTO cliente VALUES('11111111-1','Juan Perez','911111111');
INSERT INTO cliente VALUES('22222222-2','Maria Soto','922222222');
INSERT INTO cliente VALUES('33333333-3','Pedro Gonzalez','933333333');

INSERT INTO pedido VALUES('RP0001','11111111-1','Lavado de poleras',5,'2026-12-10','Recibido','Ropa',3,'algodón',null,null);
INSERT INTO pedido VALUES('RP0002','22222222-2','Lavado de chalecos',4,'2026-12-10','Recibido','Ropa',5,'lana',null,null);
INSERT INTO pedido VALUES('CB0003','33333333-3','Lavado de cobertor',1,'2026-12-11','Recibido','Cobertor',null,null,'2 plazas','invierno');
INSERT INTO pedido VALUES('CB0004','11111111-1','Lavado de cobertor grande',1,'2026-12-11','Recibido','Cobertor',null,null,'King','verano');