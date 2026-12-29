# Architecture notes

Monolith: one deployable application, shared process and usually shared database;
modules call one another in-process. Simpler deployment, but scaling and release
boundaries are coupled.

Microservices: independently deployable services own business capabilities and
data. They communicate through REST/discovery or asynchronous events. Independent
scaling and deployment improve autonomy but add network, observability, data
consistency, and operational complexity.

```mermaid
flowchart LR
 UI[React / Angular] --> GW[API Gateway :8080]
 GW --> S[Student :8081]
 GW --> C[Course :8082]
 GW --> M[Marks :8083]
 S --> E[Eureka :8761]
 C --> E
 M --> E
 S --> K[(Kafka student-events)]
 K --> M
```
