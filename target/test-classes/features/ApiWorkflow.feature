Feature: API Testing


  Background:
    Given a jwt token is generated
  @api
  Scenario: Create an Employee
    And a request is preapred to make a post call for creating the employee
    When a post call is made to the end point to create an employee
    Then status code is 201
    And the employeeNumber is stored as a global variable.

  @api
  Scenario: Update an Employee
    And a request is preapred to update the created employee with the data fname "John" lname "Doe" mname "Smith" gender "M" birthday "1990-01-15" jobtitle "SDET"
    When a put call is made to the end point to update the employee
    Then the employee is updated


