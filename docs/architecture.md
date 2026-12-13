# ResolveAI — System Architecture

## 1. Architectural Style

ResolveAI starts as a **Modular Monolith** with **Event-Driven** asynchronous processing and **Shared-Schema Multi-Tenancy**.

- **Why Modular Monolith first?** Easier to develop, test, refactor, and deploy while enforcing strict package/module boundaries.
- **Future Evolution (Optional Part 3)**: AI and Notification modules have independent workloads and can be extracted into separate microservices later if needed.

---

## 2. Technology Stack

| Category | Technology |
| :--- | :--- |
| **Backend Language** | Java 21 LTS |
| **Backend Framework** | Spring Boot (compatible release with Spring AI) |
| **Build Tool** | Maven |
| **ORM / Persistence** | Spring Data JPA, Hibernate |
| **Database** | PostgreSQL 17 |
| **Vector Database** | `pgvector` (PostgreSQL extension) |
| **Database Migrations** | Flyway |
| **Security** | Spring Security, JWT, RBAC |
| **Real-Time Communication** | WebSocket, STOMP (optional SockJS) |
| **File Storage** | MinIO (local) / AWS S3 (production) |
| **Caching & Rate Limiting** | Redis |
| **Message Broker** | Apache Kafka (with Transactional Outbox) |
| **AI Framework & Model** | Spring AI (Gemini or OpenAI) — RAG, embeddings, tool calling |
| **API Documentation** | Swagger / OpenAPI |
| **Frontend** | React, TypeScript, Vite |
| **UI & Styling** | Tailwind CSS, Shadcn UI, Lucide icons, Recharts |
| **State Management** | Redux Toolkit (client/auth), TanStack Query (server state), React Hook Form + Zod |
| **Testing** | JUnit 5, Mockito, MockMvc, Testcontainers, Vitest, Playwright |
| **Performance & Monitoring** | k6, Spring Boot Actuator, Micrometer, Prometheus, Grafana |
| **DevOps & Deployment** | Docker, Docker Compose, GitHub Actions, Nginx, Cloud VM / AWS |

---

## 3. Repository & Package Structure

### Monorepo Layout
```text
ResolveAI/
├── backend/
├── frontend/
├── infrastructure/
├── nginx/
├── monitoring/
├── docker/
├── docs/
├── .github/workflows/
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

### Backend Package Layout (`com.resolveai`)
- `common/` (`config/`, `exception/`, `response/`, `validation/`)
- `security/` (`SecurityConfig`, `JwtService`, `CustomUserDetailsService`, `AuthenticationEntryPoint`, `AccessDeniedHandler`)
- `auth/`
- `user/`
- `organization/`
- `ticket/`
- `conversation/`
- `attachment/`
- `knowledge/`
- `ai/` (`config/`, `controller/`, `service/`, `dto/`, `prompt/`, `exception/`)
- `notification/`
- `sla/`
- `analytics/`
- `event/`
- `audit/`

Each business module follows: `controller/`, `service/`, `repository/`, `entity/`, `dto/`, `mapper/`, `enums/`, `exception/`.

---

## 4. Request Lifecycle

```text
React Frontend
  └─> HTTP / WebSocket Request
        └─> Spring Security Filter Chain (JWT auth & RBAC)
              └─> Controller (DTO validation)
                    └─> Service (business logic, tenant isolation, @Transactional)
                          └─> Repository (tenant-scoped queries)
                                └─> Hibernate / JPA
                                      └─> PostgreSQL
```

---

## 5. Multi-Tenant Isolation Model

- **Strategy**: Shared database, shared schema with `organization_id` discriminator column on all tenant-owned tables.
- **Tenant Resolution**: Derived server-side from the authenticated user's verified `organization_members` record — never blindly trusted from client input.
- **Defense in Depth**:
  - Tenant-scoped repository methods (e.g., `findByIdAndOrganizationId(ticketId, organizationId)`).
  - Vector similarity searches filter by `organization_id` **during** retrieval, not post-generation.
  - WebSocket STOMP channel interceptor verifies tenant + ticket authorization on subscribe/send.
  - Attachment downloads verify ticket/org ownership before issuing short-lived signed URLs.

---

## 6. Event-Driven Architecture (Phase 4)

### Kafka Topics
| Topic | Purpose |
| :--- | :--- |
| `ticket.created` | New ticket processing (AI classification, SLA deadline setup) |
| `ticket.assigned` | Agent notification |
| `ticket.resolved` | Resolution processing & analytics |
| `message.created` | Conversation notifications |
| `document.uploaded` | Background text extraction & embedding indexing |
| `sla.breached` | SLA escalation |
| `notification.requested` | Notification delivery |

### Reliability Guarantees
- **Transactional Outbox**: Ticket/domain writes and `outbox_events` inserts happen in the same PostgreSQL transaction.
- **Idempotent Consumers**: `processed_events` (`event_id`, `consumer_name`) ensures duplicate deliveries do not cause duplicate side effects.
- **Retries & DLQ**: Consumer retry policies with dead-letter topics for poison messages.

---

## 7. Planned Architecture Decision Records (ADRs)

- `ADR-001`: Why modular monolith instead of microservices
- `ADR-002`: Why PostgreSQL instead of MongoDB
- `ADR-003`: Why shared-schema multi-tenancy
- `ADR-004`: How tenant isolation is enforced
- `ADR-005`: Why JWT and refresh token rotation
- `ADR-006`: Why `pgvector` for RAG
- `ADR-007`: Why Redis caching
- `ADR-008`: Why Kafka and transactional outbox
