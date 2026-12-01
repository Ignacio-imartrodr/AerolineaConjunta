INSERT OR IGNORE INTO aeropuertos (codigolata, nombre, ciudad, pais)
VALUES ('QAI', 'Aeropuerto Demo Copilot Norte', 'Ciudad Demo Norte', 'España');

INSERT OR IGNORE INTO aeropuertos (codigolata, nombre, ciudad, pais)
VALUES ('QAJ', 'Aeropuerto Demo Copilot Sur', 'Ciudad Demo Sur', 'España');

INSERT OR IGNORE INTO modelos_avion
    (fabricante, nombre, num_filas, asientos_por_fila, autonomia_km)
VALUES ('Fabricante Demo', 'Modelo Demo Copilot', 30, 6, 6000);

INSERT OR IGNORE INTO aviones (matricula, fecha_fabricacion, activo, modelo_id)
VALUES (
    'DEMO-IA01',
    '2022-05-01',
    1,
    (SELECT modelo_id FROM modelos_avion WHERE nombre = 'Modelo Demo Copilot')
);

INSERT INTO vuelos
    (codigo_vuelo, salida_programada, llegada_programada, puerta_embarque, estado,
     avion_id, origen_id, destino_id)
SELECT
    'IA2001',
    '2027-01-15 08:00:00',
    '2027-01-15 10:00:00',
    'A12',
    0,
    (SELECT id FROM aviones WHERE matricula = 'DEMO-IA01'),
    (SELECT id FROM aeropuertos WHERE codigolata = 'QAI'),
    (SELECT id FROM aeropuertos WHERE codigolata = 'QAJ')
WHERE NOT EXISTS (
    SELECT 1
    FROM vuelos
    WHERE codigo_vuelo = 'IA2001' AND salida_programada = '2027-01-15 08:00:00'
);

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA001', 'Ana', 'Ejemplo Norte', 'Española', '1990-04-12', 'ana.demo@example.com');

INSERT OR IGNORE INTO pasajeros
    (num_pasaporte, nombre, apellidos, nacionalidad, fecha_nacimiento, email)
VALUES ('DEMOIA002', 'Luis', 'Ejemplo Sur', 'Española', '1988-09-23', 'luis.demo@example.com');

INSERT OR IGNORE INTO reservas (localizador, fecha_reserva, email_contacto, importe_total)
VALUES ('IADEMO01', '2026-12-01 12:00:00', 'contacto.demo@example.com', 600.00);

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-CM01', 'Carlos', 'Piloto Demo', 0);

INSERT OR IGNORE INTO tripulantes (codigo_empleado, nombre, apellidos, puesto)
VALUES ('DEMO-CP01', 'Marta', 'Copiloto Demo', 1);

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

INSERT INTO billetes
    (asiento, clase, precio, facturado, embarcado, reserva_id, pasajero_id, vuelo_id)
SELECT
    '12A', 0, 250.00, 1, 0, r.id, p.id, v.id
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
    '12B', 2, 350.00, 1, 0, r.id, p.id, v.id
FROM reservas r
JOIN pasajeros p ON p.num_pasaporte = 'DEMOIA002'
JOIN vuelos v ON v.codigo_vuelo = 'IA2001' AND v.salida_programada = '2027-01-15 08:00:00'
WHERE r.localizador = 'IADEMO01'
  AND NOT EXISTS (
      SELECT 1 FROM billetes b WHERE b.vuelo_id = v.id AND b.pasajero_id = p.id
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG01', 8.5, 0, b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA001'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2001' AND salida_programada = '2027-01-15 08:00:00'
  );

INSERT OR IGNORE INTO equipajes (etiqueta, peso_kg, tipo, billete_id)
SELECT 'DEMO-IA-BAG02', 20.0, 1, b.id
FROM billetes b
JOIN pasajeros p ON p.id = b.pasajero_id
WHERE p.num_pasaporte = 'DEMOIA002'
  AND b.vuelo_id = (
      SELECT id FROM vuelos
      WHERE codigo_vuelo = 'IA2001' AND salida_programada = '2027-01-15 08:00:00'
  );
