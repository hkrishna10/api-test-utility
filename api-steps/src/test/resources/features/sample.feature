Feature: Sample API

Scenario: Test GET
  Given I set endpoint "https://reqres.in/api/users/2"
  When I send "GET" request
  Then status should be 200
