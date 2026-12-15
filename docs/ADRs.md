# Architecture Decision Records

## ADR-001: Use asynchronous domain events after order acceptance
**Decision:** Publish an OrderAccepted event after the order and its initial state are durably recorded.

**Context:** Payment, fulfilment and notifications have different availability and latency profiles.

**Consequences:** Consumers can scale independently and retry failures. The platform must handle duplicate delivery, event versioning, dead-letter queues and eventual consistency. Use an outbox pattern to avoid a database/event-broker dual-write gap.

## ADR-002: Keep payment behind an adapter
**Decision:** Isolate provider-specific APIs behind a Payment Adapter.

**Context:** Provider contracts and capabilities can change, and sensitive payment data should be minimized.

**Consequences:** Provider changes have limited impact on the order domain. The adapter requires strict secrets handling, tokenization, timeouts and reconciliation.

## ADR-003: Use a relational store for order-of-record data
**Decision:** Store order headers, lines and status history in a relational database.

**Context:** Order creation needs transactional consistency and referential integrity.

**Consequences:** Reporting and high-volume event consumption may use separate read models; avoid turning the operational database into an unrestricted analytics warehouse.
