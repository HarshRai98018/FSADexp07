# Course Management MySQL API (Beginner Level)

This is a simple Spring Boot REST project using package `com.klu` and MySQL database.

## Features

- Add course
- Update course
- Delete course
- Get one course
- Get all courses
- Search course by title
- Structured response using `ResponseEntity`

## Course Fields

- `courseId`
- `title`
- `duration`
- `fee`

## Run Steps

1. Start MySQL in your system.
2. Keep username/password as configured in `application.properties`.
3. Open terminal in this project folder.
4. Run:

```bash
mvn spring-boot:run
```

Server starts on `http://localhost:8081`

## Endpoints

- `POST /courses`
- `PUT /courses/{courseId}`
- `DELETE /courses/{courseId}`
- `GET /courses/{courseId}`
- `GET /courses`
- `GET /courses/search/{title}`

## Example JSON for Create/Update

```json
{
  "courseId": 1,
  "title": "Java",
  "duration": "3 Months",
  "fee": 12000
}
```

## Status Codes Used

- `200 OK`
- `201 CREATED`
- `400 BAD_REQUEST`
- `404 NOT_FOUND`

## Postman Testing

Import `CourseManagementMySql.postman_collection.json` and run all requests for valid + invalid cases.
