-- Taula de preguntes tipus test (PostgreSQL)

DROP TABLE IF EXISTS preguntes;

CREATE TABLE preguntes (
    id        SERIAL PRIMARY KEY,
    pregunta  TEXT NOT NULL,
    op1       TEXT NOT NULL,
    op2       TEXT NOT NULL,
    op3       TEXT NOT NULL,
    op4       TEXT NOT NULL,
    resposta  SMALLINT NOT NULL CHECK (resposta BETWEEN 1 AND 4)
);

INSERT INTO preguntes (pregunta, op1, op2, op3, op4, resposta) VALUES
(
    'Quina interfície de JDBC s''utilitza per executar consultes SQL parametritzades i evitar la injecció SQL?',
    'Statement',
    'PreparedStatement',
    'ResultSet',
    'DriverManager',
    2
),
(
    'En Hibernate, quina anotació JPA s''utilitza per indicar que una classe Java és una entitat mapada a una taula?',
    '@Table',
    '@Column',
    '@Entity',
    '@Id',
    3
),
(
    'Quin mètode de JDBC permet obtenir una connexió a la base de dades a partir d''una URL, un usuari i una contrasenya?',
    'DriverManager.getConnection()',
    'Statement.executeQuery()',
    'Connection.createStatement()',
    'ResultSet.getConnection()',
    1
),
(
    'En Hibernate, quin objecte s''utilitza per obrir sessions i es crea normalment una sola vegada per aplicació?',
    'Session',
    'Transaction',
    'SessionFactory',
    'Query',
    3
);
