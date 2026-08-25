USE sistema_automotivo;

-- Dados de demonstração. Execute após iniciar a aplicação pela primeira vez,
-- ou use os endpoints POST para cadastrar os dados pela interface/API.
INSERT INTO marcas (nome) VALUES ('Toyota'), ('Honda'), ('Volkswagen');
INSERT INTO modelos (nome, marca_id) VALUES ('Corolla', 1), ('Yaris', 1), ('Civic', 2), ('HR-V', 2), ('T-Cross', 3);
