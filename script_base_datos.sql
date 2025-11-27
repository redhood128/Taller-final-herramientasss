CREATE TABLE IF NOT EXISTS moneda (
    id SERIAL PRIMARY KEY,
    moneda VARCHAR(100) NOT NULL UNIQUE,
    simbolo VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS cambiomoneda (
    id SERIAL PRIMARY KEY,
    idmoneda INTEGER NOT NULL,
    fecha DATE NOT NULL,
    valor DECIMAL(18, 6) NOT NULL,
    CONSTRAINT fk_moneda FOREIGN KEY (idmoneda) REFERENCES moneda(id) ON DELETE CASCADE
);

INSERT INTO moneda (moneda, simbolo) VALUES 
    ('Dólar Estadounidense', 'USD'),
    ('Euro', 'EUR'),
    ('Peso Colombiano', 'COP');

INSERT INTO cambiomoneda (idmoneda, fecha, valor) VALUES 
    (1, '2024-01-15', 3950.50),
    (1, '2024-02-15', 3980.75),
    (1, '2024-03-15', 4020.30),
    (1, '2024-06-15', 4150.60);
