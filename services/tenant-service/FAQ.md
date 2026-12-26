1. What is slug used in tenant service?
Ans: slug is a human-readable, URL-safe, unique identifier for the tenant—typically derived from name (for example, "Acme Energy Corp" → "acme-energy-corp").
2. Hibernate vs JPA
Ans: JPA (Jakarta Persistence): Defines the contract—how to map Java classes to tables and queries.
   Hibernate: The most common JPA implementation. Its spring.jpa.hibernate.ddl-auto setting (for example, create, update, validate) is what actually inspects entities and generates/alters SQL.
Key note: ddl-auto: create or update actually generate db schemas automatically,create just wipes data with new creation. validation is used when you provide your own sql file.
3. Why we use "--"/double underscore in sql file?
Ans:The double underscore (__) in V1__create_tenants_table.sql is a Flyway naming convention (not generic SQL or Git syntax).
4. Why use java records for DTOS?
Ans: DTOs generally don't need mutable fields or setters.
5. explain "^[a-z0-9]+(?:-[a-z0-9]+)*$"?
Ans: ^	Start of the string
   [a-z0-9]	One lowercase letter or digit
   +	One or more occurrences
        (?:...)	Non-capturing group
   -	Literal hyphen
   *	Zero or more occurrences
        $	End of the string
6. why do we need to use @RestControllerAdvice at GloabalExceptionHandler class?

Ans: The 4 Main Reasons You Need It
   **DRY Controllers:** Keep try/catch out of @RestController methods so endpoints stay readable.
   **Consistent API Error Contract:** Every client (web, mobile, partner APIs) gets the same JSON structure, status code, and timestamp.
   **Security & Sanitization:** Prevents raw stack traces, SQL errors, or internal paths from leaking in 500 responses.
   **Clean Status Mapping:** Maps domain exceptions (e.g., InsufficientFundsException, ResourceNotFoundException) to exact HTTP codes (400, 404, 409, 422) in one place.
