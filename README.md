# 🏥 PortClinic - Sistema de Gerenciamento de Consultas Médicas

> **Projeto Final da Residência Porto Digital**  
> Parceria: **SENAC / Capgemini**  
> Contexto: 3º Semestre - Desenvolvimento Web Full Stack  

---

## 📌 1. Sobre o Projeto

O **PortClinic** é uma aplicação web completa desenvolvida para solucionar a gestão operacional de uma clínica médica. O sistema permite o gerenciamento completo de **Profissionais de Saúde**, **Pacientes** e **Agendamentos de Consultas**, garantindo a integridade dos dados e eliminando conflitos de agenda através de regras de negócio automatizadas no back-end.

A solução é composta por uma **API RESTful** construída com **Java e Spring Boot** e uma aplicação front-end desenvolvida em **Angular**, comunicando-se via JSON e seguindo as melhores práticas da indústria.

---

## 👥 2. Integrantes da Equipe

| Arthur Andrey | Back-end | [@thurzzinho](https://github.com/thurzzinho) |

| Jean phillip | Back-end | [@jean-jpss](https://github.com/jean-jpss) |

| Laiza maria | Fromt-end | [@laizalay](https://github.com/laizalay) |

| João victor | Front-end | [@jvsantino](https://github.com/jvsantino) |

| ibson Gomes | Documentação | [@ibsongomes](https://github.com/ibsongomes) |

| gabriel Roberto | Documentação | [@GABRIELR480](https://github.com/GABRIELR48O) |


---

## 🛠️ 3. Tecnologias e Versões Utilizadas

### Back-End:
- **Linguagem:** Java 21 (LTS)
- **Framework:** Spring Boot
- **Acesso a Dados:** Spring Data JPA / Hibernate
- **Banco de Dados:** H2 Database (In-Memory para desenvolvimento e testes rápidos)
- **Documentação de API:** OpenAPI 3 / Swagger (Springdoc UI 2.8.0)
- **Gerenciador de Dependências:** Apache Maven

### Front-End:
- **Framework:** Angular
- **Comunicação HTTP:** Angular HttpClient (Consumo da API REST)

---

## 🏛️ 4. Arquitetura da Aplicação (Back-End)

A API foi projetada seguindo o padrão de **Arquitetura em Camadas (Layered Architecture)**, garantindo a separação de responsabilidades e alta coesão:

```
src/main/java/br/com/api
├── config/             # Configurações globais (CORS para Angular)
│   └── CorsConfig.java
├── controller/         # Porta de entrada da API (Endpoints REST)
│   ├── ProfissionalController.java
│   ├── PacienteController.java
│   └── AgendamentoController.java
├── model/              # Entidades JPA mapeadas para o banco de dados
│   ├── Profissional.java
│   ├── Paciente.java
│   └── Agendamento.java
├── repository/         # Interfaces Spring Data JPA e consultas derivadas
│   ├── ProfissionalRepository.java
│   ├── PacienteRepository.java
│   └── AgendamentoRepository.java
└── service/            # Regras de negócio, validações e integridade
    ├── ProfissionalService.java
    ├── PacienteService.java
    └── AgendamentoService.java
```

---

## 📋 5. Regras de Negócio Implementadas

1. **Unicidade de CRM:** O sistema impede o cadastro de dois profissionais com o mesmo número de CRM (validação na Service e constraint no banco).
2. **Unicidade de CPF:** O sistema impede o cadastro de dois pacientes com o mesmo CPF.
3. **Bloqueio de Conflito de Horário (Regra Principal):**
   - Um profissional **não pode ter dois agendamentos ativos** na mesma data e no mesmo horário.
   - Status `AGENDADO`: ocupa a vaga na agenda do profissional.
   - Status `CANCELADO`: libera imediatamente o horário para novas marcações.
4. **Validação de Existência Prévia:** Uma consulta só pode ser agendada se o Profissional e o Paciente informados existirem previamente no banco de dados.

---

## 🌐 6. Mapeamento de Endpoints REST

A documentação interativa completa pode ser acessada em tempo de execução via **Swagger UI**.

### 🩺 Módulo: Profissionais (`/profissional`)
| Método | Endpoint | Descrição | Status de Sucesso |
|---|---|---|:---:|
| `GET` | `/profissional` | Lista todos os profissionais cadastrados | `200 OK` |
| `GET` | `/profissional/{id}` | Busca profissional por identificador | `200 OK` |
| `POST` | `/profissional` | Cadastra novo profissional (valida CRM único) | `200 OK` |
| `PUT` | `/profissional/{id}` | Atualiza dados do profissional | `200 OK` |
| `DELETE` | `/profissional/{id}` | Remove profissional existente | `200 OK` |

### 🧑‍⚕️ Módulo: Pacientes (`/pacientes`)
| Método | Endpoint | Descrição | Status de Sucesso |
|---|---|---|:---:|
| `GET` | `/pacientes` | Lista todos os pacientes cadastrados | `200 OK` |
| `GET` | `/pacientes/{id}` | Busca paciente por identificador | `200 OK` |
| `POST` | `/pacientes` | Cadastra novo paciente (valida CPF único) | `200 OK` |
| `PUT` | `/pacientes/{id}` | Atualiza dados cadastrais do paciente | `200 OK` |
| `DELETE` | `/pacientes/{id}` | Remove paciente existente | `200 OK` |

### 📅 Módulo: Agendamentos (`/agendamentos`)
| Método | Endpoint | Descrição | Status de Sucesso |
|---|---|---|:---:|
| `GET` | `/agendamentos` | Lista todos os agendamentos | `200 OK` |
| `GET` | `/agendamentos/{id}` | Busca agendamento por identificador | `200 OK` |
| `POST` | `/agendamentos` | Cria agendamento com validação de conflito | `200 OK` |
| `PUT` | `/agendamentos/{id}/cancelar` | Cancela consulta e libera o horário | `200 OK` |

---

## 🚀 7. Como Executar o Projeto Localmente

### Pré-requisitos:
- **Java JDK 21** instalado e configurado nas variáveis de ambiente (`JAVA_HOME`).
- **Git** instalado.
- **Maven** (ou utilizar o Maven Wrapper `./mvnw` incluso no projeto).

### Passo a passo para execução do Back-End:

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/thurzzinho/Backend-Portclinic.git
   cd Backend-Portclinic
   ```

2. **Executar via IntelliJ IDEA (Recomendado):**
   - Abra a pasta do projeto no IntelliJ.
   - Aguarde o Maven sincronizar as dependências.
   - Localize a classe `src/main/java/br/com/api/ApiResidenciaApplication.java`.
   - Clique com o botão direito e selecione **Run 'ApiResidenciaApplication'**.

3. **Executar via Linha de Comando (Terminal):**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Acessar a Documentação Interativa (Swagger):**
   - Abra o navegador em: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

5. **Acessar o Banco de Dados H2 Console:**
   - URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
   - JDBC URL: `jdbc:h2:mem:clinicadb`
   - User Name: `sa`
   - Password: *(deixar em branco)*

---

## 🔗 8. Integração com o Front-End (Angular)

- A API está configurada com suporte a **CORS (Cross-Origin Resource Sharing)** via `CorsConfig.java`.
- Permite requisições vindas da origem do Angular (`http://localhost:4200`) para todos os métodos (`GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`).
- O Angular consome as rotas REST padronizadas, enviando e recebendo dados estruturados em JSON.
