📘 JobMatch — Plataforma de Recrutamento Ético e Inclusivo

Integrantes do Grupo:
- Arthur Candido de Abreu — RM 98283
- Giuliano Romaneto Marques — RM 99694
- Bianca Carvalho Dancs Firsoff — RM 551645

======================================================================
OBJETIVO DO PROJETO
======================================================================

O JobMatch é uma plataforma de recrutamento ético e inclusivo desenvolvida com Java + Spring Boot, seguindo todos os requisitos da atividade:

- Entities completas
- Value Object (EmailVO)
- DTOs
- Enums
- Regras de negócio na camada Service
- Repositórios JPA
- Controllers REST
- Segurança com JWT
- Tratamento Global de Erros
- Banco de Dados H2 em memória
- CRUD completo de Vagas e Candidaturas
- Controle de acesso baseado em Roles (Admin / Empresa / Candidato)

======================================================================
ARQUITETURA DO PROJETO
======================================================================

O projeto segue uma arquitetura limpa e organizada em camadas:

com/jobmatch
│
├── domain
│   ├── entity        -> Classes JPA (User, Role, Job, Application, Skill)
│   ├── dto           -> Classes para entrada/saída de dados (Register, Login, etc.)
│   ├── enums         -> Constantes (Roles, Status)
│   ├── repository    -> Interfaces que extendem JpaRepository
│   └── service       -> Regras de negócio
│
├── security          -> JWT, filtros, configurações do Spring Security
│
└── web
├── controller    -> Entradas HTTP da API
├── advice        -> Tratamento global de exceções
└── response      -> Padrão de resposta da API (ApiResponse)

======================================================================
AVISO IMPORTANTE SOBRE TOKENS (BEARER)
======================================================================

A API utiliza autenticação JWT.  
Cada tipo de usuário tem permissões diferentes, então é essencial utilizar o token correto em cada requisição.

Use sempre no Postman:

Authorization: Bearer SEU_TOKEN_AQUI

TOKENS NECESSÁRIOS:

🔵 Token do ADMIN
- Consultar candidaturas
- Alterar status
- Ver vagas

🟡 Token da EMPRESA (ROLE_COMPANY)
- Criar vaga
- Atualizar vaga
- Deletar vaga
- Aprovar/rejeitar candidatura

🟢 Token do CANDIDATO (ROLE_CANDIDATE)
- Aplicar para vaga
- Ver suas candidaturas

Se usar o token errado:
- 403 Forbidden → sem permissão
- 401 Unauthorized → token ausente/expirado/incorreto

======================================================================
MODELAGEM DAS ENTITIES
======================================================================

● User  
Armazena todos os usuários do sistema, independentemente do papel (Admin, Empresa ou Candidato).  
Relacionamento ManyToMany com Role.

● Role  
Define os níveis de acesso:
- ROLE_ADMIN
- ROLE_COMPANY
- ROLE_CANDIDATE

● Job  
Representa uma vaga criada por uma empresa.

● Application  
Representa a candidatura de um usuário a uma vaga.

● Skill  
Entidade opcional de habilidades.

======================================================================
VALUE OBJECT (VO)
======================================================================

● EmailVO  
Usado como objeto isolado para validação e padronização de emails.

======================================================================
ENUMS DO SISTEMA
======================================================================

● ApplicationStatus
- PENDING
- APPROVED
- REJECTED

● RoleName
- ROLE_ADMIN
- ROLE_COMPANY
- ROLE_CANDIDATE

======================================================================
DTOS UTILIZADOS
======================================================================

● RegisterDTO  
● LoginDTO  
● CreateJobDTO  
● CreateApplicationDTO  
● UpdateApplicationStatusDTO  
● CreateSkillDTO

======================================================================
SEGURANÇA (JWT + SPRING SECURITY)
======================================================================

✔ JwtTokenProvider  
✔ JwtAuthenticationFilter  
✔ SecurityConfig

Regras:
- /api/auth/** → público
- /h2-console/** → público
- /api/jobs/** → COMPANY ou ADMIN
- /api/applications/** → COMPANY, CANDIDATE ou ADMIN

======================================================================
TRATAMENTO GLOBAL DE ERROS
======================================================================

Classe: GlobalExceptionHandler  
Trata:
- EntityNotFoundException
- Validation
- RuntimeException
- Erros internos

======================================================================
H2 DATABASE
======================================================================

H2 é resetado a cada reinicialização.  
É necessário recriar:
✔ ADMIN  
✔ Empresa  
✔ Candidato  
✔ Roles

======================================================================
FLUXO COMPLETO DE TESTES (POSTMAN)
======================================================================

1) Criar ADMIN  
   POST /api/auth/register
   {
   "name": "Admin",
   "email": "admin@jobmatch.com",
   "password": "123456",
   "role": "ROLE_ADMIN"
   }

2) Criar Empresa  
   POST /api/auth/register
   {
   "name": "Empresa XPTO",
   "email": "empresa@jobmatch.com",
   "password": "123456",
   "role": "ROLE_COMPANY"
   }

3) Criar Candidato  
   POST /api/auth/register
   {
   "name": "João Candidato",
   "email": "joaocand@jobmatch.com",
   "password": "123456",
   "role": "ROLE_CANDIDATE"
   }

4) Login Empresa  
   POST /api/auth/login

5) Criar vaga (TOKEN EMPRESA)
   POST /api/jobs
   {
   "title": "Estágio Java",
   "description": "Suporte no JobMatch.",
   "location": "Remoto"
   }

6) Login Candidato  
   POST /api/auth/login

7) Aplicar para vaga  
   POST /api/applications
   {
   "candidateId": 3,
   "jobId": 1
   }

8) Ver candidaturas  
   GET /api/applications/user/3

9) Empresa muda status  
   PUT /api/applications/status
   {
   "applicationId": 1,
   "status": "APPROVED"
   }

10) Empresa remove candidatura  
    DELETE /api/applications/1

======================================================================
CONCLUSÃO
======================================================================

O JobMatch cumpre TODOS os requisitos exigidos:
✔ Entities  
✔ VO  
✔ DTOs  
✔ Enums  
✔ Controllers  
✔ Services  
✔ Repositories  
✔ JWT completo  
✔ ExceptionHandler  
✔ CRUD de Vagas  
✔ CRUD de Candidaturas  
✔ Testado via Postman  
✔ Estrutura profissional  


