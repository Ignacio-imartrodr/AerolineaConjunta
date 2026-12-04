CREATE UNIQUE INDEX IF NOT EXISTS uk_billetes_vuelo_asiento
    ON billetes (vuelo_id, asiento);

CREATE UNIQUE INDEX IF NOT EXISTS uk_billetes_vuelo_pasajero
    ON billetes (vuelo_id, pasajero_id);
