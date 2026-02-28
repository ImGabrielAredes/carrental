-- Initialize the 'usuario' table with the required columns if it doesn't exist
CREATE TABLE IF NOT EXISTS usuario (
  id BIGINT NOT NULL AUTO_INCREMENT,
  cpf VARCHAR(11) NOT NULL,
  senha VARCHAR(255) NOT NULL,
  nome VARCHAR(100) NOT NULL,
  email VARCHAR(40) NOT NULL,
  telefone VARCHAR(11) NOT NULL,
  tipo_usuario VARCHAR(20) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_usuario_email (email)
);