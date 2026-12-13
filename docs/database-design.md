# ResolveAI — Database Design

## 1. Design Conventions

- **Engine**: PostgreSQL 17 (with `pgvector` extension enabled in Phase 3)
- **Migration Tool**: Flyway (`backend/src/main/resources/db/migration/V{N}__{description}.sql`)
- **Hibernate Setting**: `spring.jpa.hibernate.ddl-auto=validate` and `spring.jpa.open-in-view=false`
- **Conventions**:
  - UUID primary keys
  - Timestamps stored in UTC (`Instant` / `TIMESTAMPTZ`)
  - Foreign keys, unique constraints, and tenant-aware composite indexes
  - Progressive migrations: tables are introduced only when their corresponding module is built

---

## 2. Core Tables Overview (21 Tables)

| Table | Module | Main Fields |
| :--- | :---: | :--- |
| `users` | 06 | `id`, `name`, `email`, `password_hash`, `status` |
| `refresh_tokens` | 06 | `user_id`, `token_hash`, `expires_at` |
| `organizations` | 07 | `id`, `name`, `slug`, `status` |
| `organization_members` | 07–08 | `id`, `organization_id`, `user_id`, `role` |
| `invitations` | 07 | `organization_id`, `email`, `token_hash`, `expires_at` |
| `tickets` | 09 | `id`, `organization_id`, `customer_id`, `assigned_agent_id`, `subject`, `description`, `status`, `priority`, `version` |
| `categories` | 09 | `id`, `organization_id`, `name` |
| `tags` | 09 | `id`, `organization_id`, `name` |
| `ticket_tags` | 09 | `ticket_id`, `tag_id` |
| `ticket_history` | 09–10 | `ticket_id`, `changed_by`, `old_value`, `new_value` |
| `ticket_messages` | 11 | `id`, `ticket_id`, `sender_id`, `content`, `visibility` |
| `attachments` | 12 | `id`, `organization_id`, `message_id`, `storage_key`, `original_name`, `content_type`, `file_size`, `uploaded_by`, `created_at` |
| `knowledge_documents` | 13 | `id`, `organization_id`, `title`, `storage_key`, `status` |
| `document_chunks` | 15 | `id`, `document_id`, `organization_id`, `content`, `embedding` (`vector`) |
| `ai_conversations` | 16 | `id`, `organization_id`, `user_id` |
| `ai_messages` | 16 | `id`, `conversation_id`, `role`, `content` |
| `outbox_events` | 19 | `id`, `event_type`, `payload`, `status` |
| `processed_events` | 19 | `event_id`, `consumer_name` |
| `sla_policies` | 20 | `organization_id`, `priority`, `response_time`, `resolution_time` |
| `notifications` | 20 | `id`, `user_id`, `organization_id`, `message`, `read_at` |
| `audit_logs` | 21 | `organization_id`, `actor_id`, `action`, `resource_id` |

---

## 3. Key Indexes & Extensions

### Ticket Indexes (Module 09)
```sql
CREATE INDEX idx_ticket_org_status ON tickets (organization_id, status);
CREATE INDEX idx_ticket_org_created ON tickets (organization_id, created_at DESC);
CREATE INDEX idx_ticket_org_agent ON tickets (organization_id, assigned_agent_id);
```

### Vector Extension (Module 15)
```sql
CREATE EXTENSION IF NOT EXISTS vector;
```
- Vector dimensions match the configured embedding model.
- Cosine similarity search with tenant (`organization_id`) and document-access filters applied in the database query.
- HNSW indexing evaluated as dataset size grows.
