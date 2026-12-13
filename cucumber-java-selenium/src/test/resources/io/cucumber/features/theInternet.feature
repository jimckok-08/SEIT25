Feature: The Internet
  This feature covers (some) Example pages on 'the-internet.herokuapp.com'

  Background:
    Given the page under test is 'https://the-internet.herokuapp.com'

  @TEST_TI_0001
  Scenario Outline: Requirement 1: Homepage has a list of links to Expected examples
    Given the example Home Page is loaded
     Then I verify that Available Example from file <availableExampleFile> are displayed
  Examples:
    | availableExampleFile      |
    | Expected_Example_File.txt |


  @TEST_TI_0001
  Scenario: Requirement 2: Basic Auth allows validated access
    Given the 'Basic Auth' example is opened
     When valid credentials are supplied
     Then Congratulations should be displayed

  @TEST_TI_0001
  Scenario Outline: Requirement 3: Sortable Data Tables - Example 1 displays the expected 4 results
    Given the 'Sortable Data Tables' example is opened
     Then I verify 'Example 1' table shows the correct results <lastName>, <firstName>, <email>, <due>, <webSite>
    Examples:
      | lastName | firstName | email                 | due     | webSite                  |
      | Smith    | John      | jsmith@gmail.com      | $50.00  | http://www.jsmith.com    |
      | Bach     | Frank     | fbach@yahoo.com       | $51.00  | http://www.frank.com     |
      | Doe      | Jason     | jdoe@hotmail.com      | $100.00 | http://www.jdoe.com      |
      | Conway   | Tim       | tconway@earthlink.net | $50.00  | http://www.timconway.com |


