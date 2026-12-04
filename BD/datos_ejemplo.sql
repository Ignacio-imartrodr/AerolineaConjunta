INSERT OR IGNORE INTO aeropuertos (codigo_iata, nombre, ciudad, pais)
VALUES ('QAI', 'Aeropuerto Demo Copilot Norte', 'Ciudad Demo Norte', 'España');

INSERT OR IGNORE INTO aeropuertos (codigo_iata, nombre, ciudad, pais)
VALUES ('QAJ', 'Aeropuerto Demo Copilot Sur', 'Ciudad Demo Sur', 'España');

INSERT OR IGNORE INTO aeropuertos (codigo_iata, nombre, ciudad, pais)
VALUES ('QAK', 'Aeropuerto Demo Copilot Este', 'Ciudad Demo Este', 'España');

INSERT OR IGNORE INTO aeropuertos (codigo_iata, nombre, ciudad, pais)
VALUES ('QAL', 'Aeropuerto Demo Copilot Oeste', 'Ciudad Demo Oeste', 'España');

INSERT OR IGNORE INTO aeropuertos (codigo_iata, nombre, ciudad, pais)
VALUES ('QAM', 'Aeropuerto Demo Copilot Central', 'Ciudad Demo Central', 'España');

INSERT OR IGNORE INTO modelos_avion
    (modelo_id, fabricante, nombre, num_filas, asientos_por_fila, autonomia_km)
SELECT COALESCE(MAX(modelo_id), 0) + 1,
       'Fabricante Demo', 'Modelo Demo Copilot', 30, 6, 6000
FROM modelos_avion
WHERE NOT EXISTS (SELECT 1 FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot');

INSERT OR IGNORE INTO modelos_avion
    (modelo_id, fabricante, nombre, num_filas, asientos_por_fila, autonomia_km)
SELECT COALESCE(MAX(modelo_id), 0) + 1,
       'Fabricante Demo', 'Modelo Demo Copilot 2', 28, 6, 5500
FROM modelos_avion
WHERE NOT EXISTS (SELECT 1 FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 2');

INSERT OR IGNORE INTO modelos_avion
    (modelo_id, fabricante, nombre, num_filas, asientos_por_fila, autonomia_km)
SELECT COALESCE(MAX(modelo_id), 0) + 1,
       'Fabricante Demo', 'Modelo Demo Copilot 3', 32, 6, 6500
FROM modelos_avion
WHERE NOT EXISTS (SELECT 1 FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 3');

INSERT OR IGNORE INTO modelos_avion
    (modelo_id, fabricante, nombre, num_filas, asientos_por_fila, autonomia_km)
SELECT COALESCE(MAX(modelo_id), 0) + 1,
       'Fabricante Demo', 'Modelo Demo Copilot 4', 25, 4, 4800
FROM modelos_avion
WHERE NOT EXISTS (SELECT 1 FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 4');

INSERT OR IGNORE INTO modelos_avion
    (modelo_id, fabricante, nombre, num_filas, asientos_por_fila, autonomia_km)
SELECT COALESCE(MAX(modelo_id), 0) + 1,
       'Fabricante Demo', 'Modelo Demo Copilot 5', 35, 6, 7200
FROM modelos_avion
WHERE NOT EXISTS (SELECT 1 FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 5');

INSERT OR IGNORE INTO aviones (matricula, fecha_fabricacion, activo, modelo_id)
VALUES (
    'DEMO-IA01',
    '2022-05-01',
    1,
    (SELECT modelo_id FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot')
);

INSERT OR IGNORE INTO aviones (matricula, fecha_fabricacion, activo, modelo_id)
VALUES ('DEMO-IA02', '2021-08-15', 1,
        (SELECT modelo_id FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 2'));

INSERT OR IGNORE INTO aviones (matricula, fecha_fabricacion, activo, modelo_id)
VALUES ('DEMO-IA03', '2020-03-20', 1,
        (SELECT modelo_id FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 3'));

INSERT OR IGNORE INTO aviones (matricula, fecha_fabricacion, activo, modelo_id)
VALUES ('DEMO-IA04', '2019-11-05', 1,
        (SELECT modelo_id FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 4'));

INSERT OR IGNORE INTO aviones (matricula, fecha_fabricacion, activo, modelo_id)
VALUES ('DEMO-IA05', '2023-02-10', 1,
        (SELECT modelo_id FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot 5'));

INSERT INTO vuelos
    (codigo_vuelo, salida_programada, llegada_programada, puerta_embarque, estado,
     avion_id, origen_id, destino_id)
SELECT
    'IA2001',
    '2027-01-15 08:00:00',
    '2027-01-15 10:00:00',
    'A12',
    'PROGRAMADO',
    (SELECT id FROM aviones WHERE matricula = 'DEMO-IA01'),
    (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAI'),
    (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAJ')
WHERE NOT EXISTS (
    SELECT 1
    FROM vuelos
    WHERE codigo_vuelo = 'IA2001' AND salida_programada = '2027-01-15 08:00:00'
);

INSERT INTO vuelos
    (codigo_vuelo, salida_programada, llegada_programada, puerta_embarque, estado,
     avion_id, origen_id, destino_id)
SELECT 'IA2002', '2027-01-16 09:00:00', '2027-01-16 11:15:00', 'B04', 'PROGRAMADO',
       (SELECT id FROM aviones WHERE matricula = 'DEMO-IA02'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAJ'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAK')
WHERE NOT EXISTS (
    SELECT 1 FROM vuelos
    WHERE codigo_vuelo = 'IA2002' AND salida_programada = '2027-01-16 09:00:00'
);

INSERT INTO vuelos
    (codigo_vuelo, salida_programada, llegada_programada, puerta_embarque, estado,
     avion_id, origen_id, destino_id)
SELECT 'IA2003', '2027-01-17 10:30:00', '2027-01-17 13:00:00', 'C08', 'PROGRAMADO',
       (SELECT id FROM aviones WHERE matricula = 'DEMO-IA03'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAK'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAL')
WHERE NOT EXISTS (
    SELECT 1 FROM vuelos
    WHERE codigo_vuelo = 'IA2003' AND salida_programada = '2027-01-17 10:30:00'
);

INSERT INTO vuelos
    (codigo_vuelo, salida_programada, llegada_programada, puerta_embarque, estado,
     avion_id, origen_id, destino_id)
SELECT 'IA2004', '2027-01-18 12:00:00', '2027-01-18 14:30:00', 'D02', 'PROGRAMADO',
       (SELECT id FROM aviones WHERE matricula = 'DEMO-IA04'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAL'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAM')
WHERE NOT EXISTS (
    SELECT 1 FROM vuelos
    WHERE codigo_vuelo = 'IA2004' AND salida_programada = '2027-01-18 12:00:00'
);

INSERT INTO vuelos
    (codigo_vuelo, salida_programada, llegada_programada, puerta_embarque, estado,
     avion_id, origen_id, destino_id)
SELECT 'IA2005', '2027-01-19 14:00:00', '2027-01-19 16:45:00', 'E06', 'PROGRAMADO',
       (SELECT id FROM aviones WHERE matricula = 'DEMO-IA05'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAM'),
       (SELECT id FROM aeropuertos WHERE codigo_iata = 'QAI')
WHERE NOT EXISTS (
    SELECT 1 FROM vuelos
    WHERE codigo_vuelo = 'IA2005' AND salida_programada = '2027-01-19 14:00:00'
);

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA001', 'Ana', 'Ejemplo Norte', 'Española', '1990-04-12', 'ana.demo@example.com');

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA002', 'Luis', 'Ejemplo Sur', 'Española', '1988-09-23', 'luis.demo@example.com');

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA003', 'Lucia', 'Ejemplo Este', 'Española', '1995-02-18', 'lucia.demo@example.com');

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA004', 'Diego', 'Ejemplo Oeste', 'Española', '1987-07-09', 'diego.demo@example.com');

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA005', 'Elena', 'Ejemplo Central', 'Española', '1992-11-30', 'elena.demo@example.com');

INSERT OR IGNORE INTO reservas (localizador, fecha_reserva, email_contacto, importe_total)
VALUES ('IADEMO01', '2026-12-01 12:00:00', 'contacto.demo@example.com', 600.00);

INSERT OR IGNORE INTO reservas (localizador, fecha_reserva, email_contacto, importe_total)
VALUES ('IADEMO02', '2026-12-02 09:15:00', 'lucia.demo@example.com', 275.00);

INSERT OR IGNORE INTO reservas (localizador, fecha_reserva, email_contacto, importe_total)
VALUES ('IADEMO03', '2026-12-02 10:30:00', 'diego.demo@example.com', 320.00);

INSERT OR IGNORE INTO reservas (localizador, fecha_reserva, email_contacto, importe_total)
VALUES ('IADEMO04', '2026-12-02 11:45:00', 'elena.demo@example.com', 290.00);

INSERT OR IGNORE INTO reservas (localizador, fecha_reserva, email_contacto, importe_total)
VALUES ('IADEMO05', '2026-12-02 13:00:00', 'ana.demo@example.com', 310.00);

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-CM01', 'Carlos', 'Piloto Demo', 'COMANDANTE');

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-CP01', 'Marta', 'Copiloto Demo', 'COPILOTO');

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-SC01', 'Sofia', 'Sobrecargo Demo', 'SOBRECARGO');

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-AU01', 'Pablo', 'Auxiliar Demo', 'AUXILIAR');

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-AU02', 'Nora', 'Auxiliar Demo', 'AUXILIAR');

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-CM01'
WHERE v.codigo_vuelo = 'IA2001' AND v.salida_programada = '2027-01-15 08:00:00';

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-CP01'
WHERE v.codigo_vuelo = 'IA2001' AND v.salida_programada = '2027-01-15 08:00:00';

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-SC01'
WHERE v.codigo_vuelo = 'IA2002' AND v.salida_programada = '2027-01-16 09:00:00';

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-AU01'
WHERE v.codigo_vuelo = 'IA2003' AND v.salida_programada = '2027-01-17 10:30:00';

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-AU02'
WHERE v.codigo_vuelo = 'IA2004' AND v.salida_programada = '2027-01-18 12:00:00';

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-CM01'
WHERE v.codigo_vuelo = 'IA2005' AND v.salida_programada = '2027-01-19 14:00:00';

INSERT OR IGNORE INTO vuelo_tripulacion (vuelo_id, tripulantes_id)
SELECT v.id, t.id
FROM vuelos v
JOIN tripulantes t ON t.codigo_empleado = 'DEMO-CP01'
WHERE v.codigo_vuelo = 'IA2005' AND v.salida_programada = '2027-01-19 14:00:00';

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT
    '12A', 'TURISTA', 250.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA001'
JOIN vuelos v ON v.codigo_vuelo = 'IA2001' AND v.salida_programada = '2027-01-15 08:00:00'
WHERE r.localizador = 'IADEMO01'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT
    '12B', 'BUSINESS', 350.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA002'
JOIN vuelos v ON v.codigo_vuelo = 'IA2001' AND v.salida_programada = '2027-01-15 08:00:00'
WHERE r.localizador = 'IADEMO01'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT '14A', 'TURISTA', 275.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA003'
JOIN vuelos v ON v.codigo_vuelo = 'IA2002' AND v.salida_programada = '2027-01-16 09:00:00'
WHERE r.localizador = 'IADEMO02'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT '15C', 'PREMIUM', 320.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA004'
JOIN vuelos v ON v.codigo_vuelo = 'IA2003' AND v.salida_programada = '2027-01-17 10:30:00'
WHERE r.localizador = 'IADEMO03'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT '08D', 'TURISTA', 290.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA005'
JOIN vuelos v ON v.codigo_vuelo = 'IA2004' AND v.salida_programada = '2027-01-18 12:00:00'
WHERE r.localizador = 'IADEMO04'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT '09F', 'BUSINESS', 310.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA001'
JOIN vuelos v ON v.codigo_vuelo = 'IA2005' AND v.salida_programada = '2027-01-19 14:00:00'
WHERE r.localizador = 'IADEMO05'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG01', 8.5, 'CABINA', b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA001'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2001' AND salida_programada = '2027-01-15 08:00:00'
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG03', 12.0, 'BODEGA', b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA003'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2002' AND salida_programada = '2027-01-16 09:00:00'
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG04', 7.0, 'CABINA', b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA004'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2003' AND salida_programada = '2027-01-17 10:30:00'
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG05', 18.0, 'BODEGA', b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA005'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2004' AND salida_programada = '2027-01-18 12:00:00'
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG06', 9.0, 'CABINA', b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA001'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2005' AND salida_programada = '2027-01-19 14:00:00'
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG02', 20.0, 'BODEGA', b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA002'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2001' AND salida_programada = '2027-01-15 08:00:00'
  );
