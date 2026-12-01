/** 2.5.2 : control maestro en multiinstancia */
CREATE TABLE "LIB_PROCES"
(
    "PROC_IDENT" VARCHAR2(20 BYTE) NOT NULL ENABLE,
    "PROC_INSTAN" VARCHAR2(50 BYTE),
    "PROC_FECHA" DATE
);

ALTER TABLE "LIB_PROCES" ADD CONSTRAINT "LIB_PROCES_PK" PRIMARY KEY ("PROC_IDENT");

COMMENT ON COLUMN "LIB_PROCES"."PROC_IDENT" IS 'Identificador fijo';
COMMENT ON COLUMN "LIB_PROCES"."PROC_INSTAN" IS 'Id instancia';
COMMENT ON COLUMN "LIB_PROCES"."PROC_FECHA" IS 'Fecha ultima verificación';
COMMENT ON TABLE "LIB_PROCES"  IS 'Control ejecución procesos background.Para que una sola instancia se autoconfigure como maestro.';

Insert into LIB_PROCES (PROC_IDENT,PROC_INSTAN,PROC_FECHA) values ('MAESTRO','X',to_date('01/01/26','DD/MM/RR'));
