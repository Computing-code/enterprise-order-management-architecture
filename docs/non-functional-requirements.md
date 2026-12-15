# Non-functional requirements (illustrative targets)

| Attribute | Proposed target | Design consideration |
|---|---|---|
| Availability | 99.9% monthly for order API | Multi-zone deployment, health checks, graceful degradation |
| Latency | p95 under 500 ms for order reads | Caching where safe, indexed queries, bounded downstream calls |
| Durability | Accepted orders are never silently lost | Transactional persistence, outbox, backups and restore tests |
| Security | Least privilege; no card data stored | OAuth/OIDC, service identities, encryption, tokenization |
| Scalability | Independently scale event consumers | Partitioning, consumer groups, back-pressure |
| Observability | Trace each order across services | Correlation IDs, structured logs, metrics and distributed traces |

Targets are design assumptions for discussion, not measured service-level achievements.
