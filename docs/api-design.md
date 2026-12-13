# ResolveAI — API Design

> **Base Prefix**: `/api/v1`  
> **Error Format**: Consistent `ApiError` payload via `@RestControllerAdvice`  
> **Documentation**: Swagger / OpenAPI (`OpenApiConfig`)

---

## 1. Authentication & Current User (Module 06)

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/auth/register` | Register a new user |
| `POST` | `/api/v1/auth/login` | Authenticate and issue access token + refresh cookie |
| `POST` | `/api/v1/auth/refresh` | Rotate refresh token and issue new access token |
| `POST` | `/api/v1/auth/logout` | Revoke refresh token and clear session |
| `POST` | `/api/v1/auth/forgot-password` | Request password reset token |
| `POST` | `/api/v1/auth/reset-password` | Reset password with valid token |
| `GET` | `/api/v1/users/me` | Fetch authenticated user profile |

---

## 2. Organizations & Invitations (Module 07)

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/organizations` | Create organization (creator becomes Org Admin) |
| `GET` | `/api/v1/organizations` | List user's organizations |
| `GET` | `/api/v1/organizations/{id}` | Get organization details |
| `PATCH` | `/api/v1/organizations/{id}` | Update organization settings |
| `POST` | `/api/v1/organizations/{id}/switch` | Switch active tenant context |
| `POST` | `/api/v1/organizations/{id}/invitations` | Invite member/agent by email |
| `POST` | `/api/v1/invitations/accept` | Accept organization invitation token |
| `GET` | `/api/v1/organizations/{id}/members` | List organization members |

---

## 3. Members & RBAC (Module 08)

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `GET` | `/api/v1/members` | List members in active organization |
| `GET` | `/api/v1/members/{id}` | Get member details |
| `PATCH` | `/api/v1/members/{id}/role` | Update member role |
| `PATCH` | `/api/v1/members/{id}/status` | Activate or deactivate member |
| `DELETE` | `/api/v1/members/{id}` | Remove member from organization |

---

## 4. Tickets & Categories (Modules 09–10)

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/tickets` | Create ticket |
| `GET` | `/api/v1/tickets` | List/filter tickets (`page`, `size`, `status`, `priority`, `sort`) |
| `GET` | `/api/v1/tickets/my` | View current user's own tickets |
| `GET` | `/api/v1/tickets/{id}` | Get ticket details |
| `PATCH` | `/api/v1/tickets/{id}` | Update ticket |
| `PATCH` | `/api/v1/tickets/{id}/assign` | Assign agent to ticket |
| `PATCH` | `/api/v1/tickets/{id}/status` | Transition ticket status (validated state machine) |
| `PATCH` | `/api/v1/tickets/{id}/priority` | Change ticket priority |
| `GET` | `/api/v1/tickets/{id}/history` | View ticket audit/change history |
| `POST` | `/api/v1/categories` | Create ticket category |
| `GET` | `/api/v1/categories` | List organization categories |

---

## 5. Real-Time Messaging (Module 11)

### REST Endpoints
| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/tickets/{id}/messages` | Send ticket message or internal note |
| `GET` | `/api/v1/tickets/{id}/messages` | Fetch ticket conversation messages |
| `PATCH` | `/api/v1/tickets/{id}/messages/read` | Mark conversation messages as read |

### WebSocket / STOMP Destinations
| Destination | Purpose |
| :--- | :--- |
| `/ws` | WebSocket handshake endpoint |
| `/app/tickets/{id}/messages` | Send real-time ticket message |
| `/user/queue/messages` | Authorized personal message updates |
| `/user/queue/notifications` | Real-time user notifications |

---

## 6. File Attachments (Module 12)

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/tickets/{id}/attachments` | Upload attachment for a ticket |
| `GET` | `/api/v1/attachments/{id}/download` | Authorize and return short-lived signed download URL / stream |
| `DELETE` | `/api/v1/attachments/{id}` | Delete attachment and clean up object storage |

---

## 7. Knowledge Base & AI Services (Modules 13–17)

### Knowledge Base (Module 13)
| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/knowledge/documents` | Upload knowledge base document |
| `GET` | `/api/v1/knowledge/documents` | List organization documents |
| `GET` | `/api/v1/knowledge/documents/{id}` | Get document metadata/preview |
| `GET` | `/api/v1/knowledge/documents/{id}/status` | Check processing/indexing status |
| `POST` | `/api/v1/knowledge/documents/{id}/reprocess` | Reprocess failed/updated document |
| `DELETE` | `/api/v1/knowledge/documents/{id}` | Delete document and its vector chunks |

### Spring AI & RAG Chatbot (Modules 14 & 16)
| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/ai/chat` | Direct Spring AI chat endpoint |
| `POST` | `/api/v1/ai/summarize` | Text/conversation summarization |
| `POST` | `/api/v1/ai/conversations` | Start a new RAG conversation |
| `GET` | `/api/v1/ai/conversations` | List user AI conversations |
| `GET` | `/api/v1/ai/conversations/{id}` | Get conversation with messages |
| `POST` | `/api/v1/ai/conversations/{id}/messages` | Send query (supports SSE streaming + citations) |
| `POST` | `/api/v1/ai/conversations/{id}/escalate` | Escalate AI conversation to a human support ticket |
| `DELETE` | `/api/v1/ai/conversations/{id}` | Delete conversation |

### AI Ticket Intelligence (Module 17)
| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/tickets/{id}/ai/analyze` | Classify category, suggest priority, detect sentiment, summarize |
| `POST` | `/api/v1/tickets/{id}/ai/summarize` | Summarize ticket conversation |
| `POST` | `/api/v1/tickets/{id}/ai/suggest-reply` | Generate agent reply draft |
| `GET` | `/api/v1/tickets/{id}/similar` | Retrieve similar resolved tickets |

---

## 8. SLA, Notifications, Analytics & Audit (Modules 20–21)

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/sla/policies` | Create SLA policy |
| `GET` | `/api/v1/sla/policies` | List SLA policies |
| `PATCH` | `/api/v1/sla/policies/{id}` | Update SLA policy |
| `GET` | `/api/v1/sla/breaches` | List SLA breaches |
| `GET` | `/api/v1/notifications` | List user notifications |
| `PATCH` | `/api/v1/notifications/{id}/read` | Mark notification as read |
| `PATCH` | `/api/v1/notifications/read-all` | Mark all notifications as read |
| `GET` | `/api/v1/analytics/overview` | Overall ticket/SLA/AI KPIs |
| `GET` | `/api/v1/analytics/ticket-trends` | Created vs. resolved ticket volume |
| `GET` | `/api/v1/analytics/agent-performance` | Agent resolution metrics |
| `GET` | `/api/v1/analytics/sla` | SLA compliance metrics |
| `GET` | `/api/v1/analytics/ai-usage` | AI usage and resolution stats |
| `GET` | `/api/v1/audit-logs` | Query tenant-scoped audit logs |
