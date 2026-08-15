@Orange
  Feature: Orange Check Test Cases

    @AllEmpty
    Scenario Outline: Empty Username & Empty Password
      Given User at home page
      When click login button
      Then Check "<error>" message about username
      Then Check "<error>" message about password
      Examples:
      |error|
      |Required|
      @FalseLogin1
      Scenario Outline: False Username & Correct Password
        Given User at home page
        When username for "<username>" field
        When password for "<password>" field
        When click login button
        Then Check "<error>" message about login
        Examples:
        |username|password|error|
        |abc  |admin123|Invalid credentials|
      @CorrectLogin
      Scenario Outline: Correct Username & Correct Password
        Given User at home page
        When  correct username for "<username>" field
        When password for "<password>" field
        When click login button
        Examples:
          |username|password|
          |Admin |admin123|
      @ChangeName
      Scenario Outline: Change Username & Change Lastname & Change gender
        Given User at home page
        When  correct username for "<username>" field
        When password for "<password>" field
        When click login button
        When click Myınfo
        When change name "<name>" field
        When change lastname "<lastname>" field
        When change gender
        When click save button
        Examples:
          |username|password|name|lastname|
          |Admin |admin123| james | ocean |