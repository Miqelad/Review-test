# Payment Review Project

Spring Boot project on Java 17 for a payment-processing code review exercise.

## Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2

## Review Context

The core review target is the payment flow in:

- `PaymentController`
- `PaymentService`
- `PaymentRepository`
- `KafkaProducer`

The business code intentionally contains architectural and transactional issues for review discussion.

## Questions for Candidate

1. What will break in production?
2. What consistency problems exist?
3. Where will duplicates appear?
4. How would you make the system idempotent?
5. What happens if Kafka is down?
6. What transactional problems are here?
7. How would you rewrite this for high load?
8. What tests are missing?

## Run

```bash
mvn spring-boot:run
```
