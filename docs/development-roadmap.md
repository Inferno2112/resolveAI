# ResolveAI — Development Roadmap (25 Modules / 90 Days)

> **Rule**: Complete, test, and commit one module before moving to the next. Never commit `.env`, `node_modules/`, `target/`, or API keys.

---

## Milestones

- **V1 — Core SaaS Application** (Modules 01–12 | Days 1–38)
- **V2 — AI-Powered SaaS Application** (Modules 13–17 | Days 39–57)
- **V3 — Enterprise-Grade Application** (Modules 18–21 | Days 58–73)
- **V4 — Production & Portfolio Release** (Modules 22–25 | Days 74–90)

---

## Module Tracker

### Phase 1: Project Foundation (10 days | Days 1–10)
- [x] **Module 01**: Project planning and requirements (1d) — *Completed (Day 1)*
- [x] **Module 02**: Development environment setup (2d) — *Monorepo initialized & tools installed*
- [x] **Module 03**: Spring Boot backend architecture (2d) — *Completed*
- [ ] **Module 04**: PostgreSQL and database design (3d)
- [ ] **Module 05**: React frontend foundation (2d)

### Phase 2: Core Business Application (28 days | Days 11–38)
- [ ] **Module 06**: Authentication and JWT security (5d)
- [ ] **Module 07**: Multi-tenancy and organization management (4d)
- [ ] **Module 08**: User management and RBAC (3d)
- [ ] **Module 09**: Ticket management system (6d)
- [ ] **Module 10**: Ticket assignment and workflow engine (3d)
- [ ] **Module 11**: Real-time messaging system (4d)
- [ ] **Module 12**: File attachments and object storage (3d)

### Phase 3: Artificial Intelligence Integration (19 days | Days 39–57)
- [ ] **Module 13**: Knowledge base management (4d)
- [ ] **Module 14**: Spring AI integration (3d)
- [ ] **Module 15**: Vector database and embeddings (`pgvector`) (3d)
- [ ] **Module 16**: RAG-based AI chatbot (5d)
- [ ] **Module 17**: AI-powered ticket intelligence (4d)

### Phase 4: Enterprise Backend Engineering (16 days | Days 58–73)
- [ ] **Module 18**: Redis caching and rate limiting (3d)
- [ ] **Module 19**: Kafka and event-driven architecture (5d)
- [ ] **Module 20**: Notifications and SLA management (4d)
- [ ] **Module 21**: Analytics and audit logging (4d)

### Phase 5: Production Engineering (13 days | Days 74–86)
- [ ] **Module 22**: Testing and security hardening (5d)
- [ ] **Module 23**: Performance optimization and monitoring (3d)
- [ ] **Module 24**: Docker, CI/CD and cloud deployment (5d)

### Phase 6: Portfolio & Career Preparation (2 days + 2d buffer | Days 87–90)
- [ ] **Module 25**: Documentation and interview preparation (2d)

---

## Git Branching Strategy

| Branch | Purpose |
| :--- | :--- |
| `main` | Stable application |
| `develop` | Development integration |
| `feature/auth` | Authentication module |
| `feature/tickets` | Ticket module |
| `feature/ai-rag` | AI module |
| `fix/issue-name` | Bug fixes |

---

## Module Completion Checklist

Before marking any module done:
1. Concepts used in the module are understood.
2. Backend implementation is complete.
3. Database migrations execute successfully.
4. REST APIs are tested.
5. Frontend is connected to actual backend APIs.
6. Input validation and exception handling are implemented.
7. Authentication and authorization are verified.
8. Relevant unit and integration tests pass.
9. Documentation is updated.
10. Code is committed and pushed to GitHub without secrets.
