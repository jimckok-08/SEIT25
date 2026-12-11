Feature: The Internet
  This feature covers (some) Example pages on 'the-internet.herokuapp.com'

  Background:
    Given the page under test is 'https://the-internet.herokuapp.com'

  @TEST_TI_0001
  Scenario Outline: Homepage has a list of links to Expected examples
    Given an example Home Page step
     When the example Home Page is loaded
     Then I verify that Available Example from file <availableExampleFile> are displayed
  Examples:
    | availableExampleFile      |
    | Expected_Example_File.txt |


#  @TEST_TI_0001
#  Scenario: Basic Auth allows validated access
#    Given the page under test is 'https://the-internet.herokuapp.com'
#    When the 'Basic Auth' example is opened
#    And valid credentials are supplied
#    Then Congratulations should be displayed
#
#  @TEST_TI_0001
#  Scenario: Sortable Data Tables - Example 1 displays the expected 4 results
#    Given the page under test is 'Sortable Data Tables'
#    And add other steps