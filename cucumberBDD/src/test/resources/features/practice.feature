Feature: Practice page functionalities test
Scenario: Check Test Exceptions
Given user is on practice page
When user click on test exceptions 
Then user should be on test exception page

Scenario: Check Add button
When user click on add button
Then a new row should open
And row was added popup will show

Scenario: Check Save/Edit button
When user enter text on the new row
And click on the save button
Then row was saved popup will show
And edit button should show
Then click on edit button
And user should be able to edit the text
And click on the save button
Then row was saved popup will show	

Scenario: Check Remove Button
When user click on remove button
Then row should be removed
And row was removed popup will show