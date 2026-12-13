# ResolveAI — Requirements Specification

> **Project**: AI-Powered Multi-Tenant Customer Support & Ticket Management SaaS  
> **Inspiration**: Zendesk, Freshdesk, and Intercom  
> **Architecture Style**: Modular Monolith (Event-Driven, Multi-Tenant)

---

## 1. Product Overview

ResolveAI enables multiple organizations (tenants) to manage customer support operations in isolated workspaces powered by artificial intelligence.

### Core User Flow (E-Commerce Example)
1. A company registers on ResolveAI and creates its organization workspace.
2. The organization administrator invites customer support agents.
3. The administrator uploads company policies, product manuals, and FAQs into the knowledge base.
4. Customers ask questions through the AI chatbot (RAG retrieves relevant company documents and generates grounded answers with citations).
5. When AI cannot resolve an issue, a support ticket is created and assigned to a human agent.
6. Agents handle conversations in real time, aided by AI-generated summaries, classifications, and suggested replies.
7. Customers receive real-time updates and notifications.
8. Administrators monitor performance, SLA compliance, and AI metrics through an analytics dashboard.
9. Multiple organizations share the platform with strict tenant data isolation.

---

## 2. User Roles & Permissions

### Platform Roles

| Role | Responsibilities |
| :--- | :--- |
| **Super Admin** | Manage the overall SaaS platform |
| **Organization Admin** | Manage organization, agents, knowledge base, SLA policies, and settings |
| **Support Agent** | Handle tickets, customer conversations, and internal notes |
| **Customer** | Create tickets, view own tickets, and use AI support |

### Organization Permission Matrix

| Permission | Org Admin | Support Agent | Customer |
| :--- | :---: | :---: | :---: |
| Create tickets | Yes | Yes | Yes |
| View own tickets | Yes | Yes | Yes |
| View all organization tickets | Yes | Yes | No |
| Assign tickets | Yes | Limited | No |
| Invite agents | Yes | No | No |
| Upload knowledge documents | Yes | Policy-based | No |
| Configure SLA | Yes | No | No |
| View analytics | Yes | Limited | No |
| Manage members | Yes | No | No |

---

## 3. Functional Requirements

1. **Authentication & Security (Module 06)**
   - User registration, login, logout, JWT access token + HttpOnly cookie refresh token rotation, and password recovery (`forgot-password` / `reset-password`).
2. **Multi-Tenancy & Organizations (Module 07)**
   - Organization workspace creation, creator assigned as Organization Admin, token-based invitations, organization switching for multi-org users, and strict tenant isolation on every query.
3. **User Management & RBAC (Module 08)**
   - Role and permission management, method-level authorization (`@PreAuthorize`), resource ownership checks, and member activation/deactivation.
4. **Ticket Management System (Module 09)**
   - Ticket CRUD, priorities (`LOW`, `MEDIUM`, `HIGH`, `URGENT`), pagination, sorting, dynamic JPA Specification filtering, categories, tags, ticket history, and optimistic locking (`@Version`).
5. **Ticket Assignment & Workflow Engine (Module 10)**
   - Enforced state machine (`OPEN` -> `ASSIGNED` -> `IN_PROGRESS` -> `PENDING` / `RESOLVED` -> `CLOSED`), plus Strategy-pattern agent assignment (manual, round-robin, least-loaded, category-based).
6. **Real-Time Messaging (Module 11)**
   - WebSocket + STOMP real-time customer/agent messaging, public replies vs. private internal agent notes, unread counts, and typing indicators.
7. **File Attachments & Object Storage (Module 12)**
   - Upload and authorized short-lived signed-URL download of screenshots, PDFs, and supporting documents via MinIO (local) / AWS S3 (production).
8. **Knowledge Base & AI Integration (Modules 13–17)**
   - Per-organization document ingestion (`UPLOADED` -> `PROCESSING` -> `INDEXING` -> `READY` / `FAILED`) with Apache Tika / PDFBox extraction.
   - Spring AI chat integration + `pgvector` chunk embeddings + tenant-filtered RAG chatbot with SSE streaming, document citations, refusal fallback, and human escalation.
   - AI ticket intelligence: auto-classification, priority suggestion, sentiment analysis, conversation summarization, suggested replies, similar ticket retrieval, and permission-checked tool calling.
9. **Enterprise Backend & Observability (Modules 18–21)**
   - Redis caching (cache-aside with tenant-scoped keys) and token-bucket rate limiting (HTTP `429`).
   - Apache Kafka asynchronous events with the **Transactional Outbox** pattern, retries, dead-letter topics, and idempotent consumers.
   - Configurable SLA policies, scheduled breach checks, multi-channel notifications (in-app, WebSocket, email), SQL-driven analytics, and tenant-scoped audit logging.

---

## 4. Non-Functional Requirements

| Requirement | Target |
| :--- | :--- |
| **Security** | JWT, RBAC, strict multi-tenant isolation, OWASP Top 10 hardening |
| **Performance** | `p95 < 300 ms` for core APIs under defined test load |
| **Scalability** | Stateless REST backend where practical; independent business modules |
| **Reliability** | Transaction management, transactional outbox, event retries, idempotent consumers |
| **Data Integrity** | Foreign keys, database constraints, Flyway migrations, input validation |
| **Maintainability** | Modular monolith with clear package boundaries and ADR documentation |
| **Observability** | Structured logs, Actuator/Micrometer metrics, Prometheus & Grafana dashboards, health checks |
