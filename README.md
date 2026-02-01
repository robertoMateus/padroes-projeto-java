# Padrões de Projeto em Java

Repositório com exemplos práticos de padrões de design (GOF) em Java puro e Spring Boot.

## 📚 Padrões Java Puro

### Singleton
Garante uma única instância de uma classe com acesso global.
- **SingletonEager**: Instancia na carga da classe
- **SingletonLazy**: Instancia sob demanda
- **SingletonLazyHolder**: Melhor prática em Java

### Facade
Fornece interface simplificada para subsistemas complexos. Exemplo: `Facade.migrarCliente()` orquestra `CrmService` e `CepApi`.

### Strategy
Define algoritmos intercambiáveis. Exemplo: `Robo` muda comportamento em runtime (Normal/Defensivo).

## 🚀 Spring Boot - CRUD de Clientes

**Stack:** Spring Boot 4.0.2 | Java 17 | Spring Data JPA | OpenFeign | H2 Database

**Arquitetura:**
```
Controller → Service → Repository → H2 Database
```

**Componentes principais:**
- **Entities**: `Cliente`, `Endereco`
- **Repositories**: Herdam `CrudRepository` (CRUD automático)
- **Service**: `ClienteService` orquestra lógica de negócio
- **Controller**: Endpoints REST
- **OpenFeign**: Integração com API ViaCep

**Fluxo de inserção:**
1. Recebe cliente com CEP
2. Consulta ViaCep (OpenFeign)
3. Salva/busca endereço
4. Associa ao cliente
5. Persiste no banco

**Padrões aplicados:** Dependency Injection, Repository Pattern, Service Layer, MVC, REST

## 📋 Requisitos
- Java 17+
- Maven 3.6+
- Conexão internet (ViaCep)

## 🚀 Como Executar

### Java Puro
```bash
cd padroes-projeto-java
javac -d bin padroes-projeto-java/main/java/one/digitalinnovation/gof/**/*.java
java -cp bin one.digitalinnovation.gof.Test
```

### Spring Boot
```bash
cd padroes-projeto-spring
mvn spring-boot:run
```

Acesso: `http://localhost:8080`  
H2 Console: `http://localhost:8080/h2-console`

## 📝 Endpoints

```bash
# Listar clientes
GET /clientes

# Buscar por ID
GET /clientes/{id}

# Criar cliente
POST /clientes
{ "nome": "João", "endereco": { "cep": "01310100" } }

# Atualizar
PUT /clientes/{id}

# Deletar
DELETE /clientes/{id}
```

## 📁 Estrutura

```
padroes-projeto-java/
├── padroes-projeto-java/
│   └── main/java/one/digitalinnovation/gof/
│       ├── facade/
│       ├── singleton/
│       └── strategy/
└── padroes-projeto-spring/
    └── src/main/java/one/digital/innovation/gof/
        ├── controller/
        ├── model/
        └── service/
```

---

## 👨‍💻 Autor

**Roberto Mateus**  
📱 LinkedIn: [www.linkedin.com/in/roberto-mateus-de-melo-silva](www.linkedin.com/in/roberto-mateus-de-melo-silva)

---

**Última atualização:** Janeiro de 2026

