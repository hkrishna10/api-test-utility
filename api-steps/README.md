
---

# 📘 `api-steps/README.md`

```md
# API Steps Module (Reusable BDD Steps)

## 📌 Overview
The `api-steps` module provides **generic reusable Cucumber BDD steps** for API testing.

External projects can:
- Add this module as a dependency
- Directly use steps in feature files
- Avoid writing step definitions

---

## 🚀 Features
- Plug-and-play BDD steps
- Generic and reusable
- Supports all HTTP methods
- Built on top of `api-core`

---

## 📁 Structure


---

## ⚙️ Setup

### 1. Add Dependency
```xml
<dependency>
    <groupId>com.utility</groupId>
    <artifactId>api-steps</artifactId>
    <version>1.0.0</version>
</dependency>

1. Set Endpoint
Given I set endpoint "{url}"

Example:

Given I set endpoint "https://reqres.in/api/users/2"
🔹 2. Set Request Body
Given I set request body
"""
{ "name": "John", "job": "QA" }
"""
🔹 3. Send Request
When I send "{method}" request

Example:

When I send "POST" request
🔹 4. Validate Status Code
Then status should be {int}

Example:

Then status should be 200