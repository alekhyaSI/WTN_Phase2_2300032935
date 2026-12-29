# GenAI and Backend Evaluation

The document asks you to use GenAI for test generation, exception explanation,
SQL review, service-class review, and the mini-project. The following worked
examples are included so the activity has concrete evidence to discuss.

## 1. Sample REST API test cases
- `GET /students` → 200 and JSON array.
- `GET /students/{existingId}` → 200 and matching student.
- `GET /students/{unknownId}` → 404 with `error`.
- `POST /students` with valid body → 201.
- `POST /students` with blank name → 400 validation response.
- `POST /students` with malformed email → 400.
- `POST /students` with marks -1 or 101 → 400/409 depending on validation path.
- `PUT /students/{id}` → 200 and updated fields.
- `DELETE /students/{id}` → 204; subsequent GET → 404.
- `GET /students/page?page=0&size=5&sortBy=studentName&direction=asc` → sorted page.

## 2. Exception debugging checklist
For `NoSuchBeanDefinitionException`: check component scanning, package location,
annotation (`@Service`, `@Repository`, `@Component`), constructor injection,
conditional configuration, and active profiles. Read the first application
exception in the stack trace rather than only the final wrapper exception.

## 3. SQL examples
```sql
SELECT * FROM students;
SELECT * FROM students WHERE department = 'CSE';
SELECT * FROM students WHERE marks > 80 ORDER BY marks DESC;
SELECT department, AVG(marks) AS average_marks
FROM students GROUP BY department;
SELECT COUNT(*) FROM students;
```
Run these against `studentdb` after the Spring app creates its schema.

## 4. Service review checklist
- Keep controllers thin; put business rules in services.
- Validate request DTOs and avoid exposing persistence entities in production APIs.
- Check duplicate email before saving.
- Use explicit transaction boundaries for multi-step writes.
- Add structured logs, tests for negative cases, and API error contracts.

## 5. Mini-project
The Student Management application and microservice suite are in the sibling
folders. Import the Postman collection, run JUnit tests, inspect Swagger, and
demonstrate a registration event flowing through Kafka.
