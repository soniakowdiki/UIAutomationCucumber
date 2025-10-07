Feature: Sample smoke

  Scenario: Open ToolsQA and check title contains DEMOQA
    Given I open the ToolsQA site
    Then the page title contains "DEMOQA"
