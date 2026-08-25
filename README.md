# Sistema Automotivo 🚗

> Sistema web para gestão de estoque de veículos desenvolvido como projeto acadêmico, permitindo o gerenciamento de marcas, modelos e veículos.

## 📋 Sobre o projeto

O **Sistema Automotivo** é uma aplicação CRUD desenvolvida para realizar o gerenciamento de um estoque de veículos. O sistema permite cadastrar marcas e modelos relacionados, além de cadastrar, consultar, editar, excluir e filtrar veículos de acordo com diferentes critérios.

O projeto foi desenvolvido utilizando uma arquitetura em camadas, separando as responsabilidades entre **Controllers, Services, Repositories, Entities e DTOs**.

## ✨ Funcionalidades

### Marcas
- Cadastro de marcas
- Listagem de marcas
- Consulta, atualização e exclusão

### Modelos
- Cadastro de modelos vinculados a uma marca
- Listagem e consulta de modelos
- Filtragem de modelos por marca
- Atualização e exclusão

### Veículos
- Cadastro de veículos vinculados a um modelo
- Listagem de veículos cadastrados
- Atualização de informações
- Exclusão de veículos
- Filtros por marca, modelo, preço máximo, ano e status
- Controle de status: **Disponível, Reservado e Vendido**

### Interface Web
- Interface desenvolvida com HTML, CSS e JavaScript
- Integração direta com a API REST
- Formulários para cadastro de marcas, modelos e veículos
- Visualização do estoque
- Edição e exclusão de veículos

## 🛠️ Tecnologias utilizadas

### Back-end
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Jakarta Validation
- Maven

### Banco de dados
- MySQL

### Front-end
- HTML5
- CSS3
- JavaScript

### Infraestrutura
- Docker e Docker Compose

## 🏗️ Arquitetura do projeto

O projeto segue uma arquitetura em camadas:

```text
src/main/java/br/com/sistemaautomotivo
├── controller     # Endpoints da API REST
├── dto            # Objetos de transferência de dados
├── entity         # Entidades do banco de dados
├── repository     # Acesso aos dados
└── service        # Regras de negócio
🔗 Relacionamento entre entidades

O sistema possui três entidades principais:

Marca
  └── Modelo
        └── Veículo
Uma Marca pode possuir vários Modelos.
Um Modelo pertence a uma Marca e pode estar associado a vários Veículos.
Um Veículo está associado a um Modelo.

🚀 Como executar o projeto
Pré-requisitos

Antes de começar, é necessário ter instalado:
Java 21
Maven
Docker e Docker Compose

1. Clone o repositório
git clone <(https://github.com/Emylssa/SistemaAutomotivo.git)>
2. Acesse a pasta do projeto
cd SistemaAutomotivo

3. Inicie o banco de dados com Docker
docker compose up -d

4. Execute a aplicação
mvn spring-boot:run

5. Acesse a aplicação
Abra o navegador e acesse:

http://localhost:8080
🗄️ Banco de dados

O projeto utiliza MySQL. O banco de dados é executado através do Docker Compose.

Configuração	Valor
Banco de dados	sistema_automotivo
Usuário	root
Senha	root
Porta	3306

As tabelas são criadas e atualizadas automaticamente pelo Hibernate através da configuração:

spring.jpa.hibernate.ddl-auto=update
🌐 Endpoints da API
Marcas
Método	Endpoint	Descrição
GET	/api/marcas	Lista todas as marcas
GET	/api/marcas/{id}	Busca uma marca por ID
POST	/api/marcas	Cadastra uma marca
PUT	/api/marcas/{id}	Atualiza uma marca
DELETE	/api/marcas/{id}	Remove uma marca

Modelos
Método	Endpoint	Descrição
GET	/api/modelos	Lista todos os modelos
GET	/api/modelos?marcaId={id}	Lista modelos por marca
GET	/api/modelos/{id}	Busca um modelo por ID
POST	/api/modelos	Cadastra um modelo
PUT	/api/modelos/{id}	Atualiza um modelo
DELETE	/api/modelos/{id}	Remove um modelo

Veículos
Método	Endpoint	Descrição
GET	/api/veiculos	Lista todos os veículos
GET	/api/veiculos/{id}	Busca um veículo por ID
GET	/api/veiculos/filtro	Filtra veículos
POST	/api/veiculos	Cadastra um veículo
PUT	/api/veiculos/{id}	Atualiza um veículo
DELETE	/api/veiculos/{id}	Remove um veículo

Exemplo de filtro
/api/veiculos/filtro?marcaId=1&modeloId=1&precoMax=100000&ano=2024&status=DISPONIVEL
📦 Exemplo de requisição para cadastrar um veículo
{
  "modeloId": 1,
  "ano": 2024,
  "cor": "Preto",
  "preco": 89990.00,
  "quilometragem": 15000,
  "status": "DISPONIVEL"
}
🖥️ Demonstração

O sistema possui uma interface web integrada à API REST, permitindo o gerenciamento completo do estoque de veículos, marcas e modelos.

🎓 Projeto acadêmico
Projeto desenvolvido para fins acadêmicos com o objetivo de aplicar conceitos de desenvolvimento back-end com Java e Spring Boot, APIs REST, CRUD, persistência de dados com JPA/Hibernate, banco de dados relacional e integração com uma interface web.
