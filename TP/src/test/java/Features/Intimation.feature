Feature: Claim Intiation

@Intimation @Regression @Smoke @CRMIntimation @TC_001
Scenario: Claim intimation via CRM
Given User logs into the application with username "CRM_01" and password "Motor@123"
When Clicks on CRM tab
And Enters the intimation details
Then Submits and recieves the intimation number

@Legistify @TC_002
Scenario: Create legistify Cases via API
Given Legisitify Api is initialized
When Legistify cases are created in Appian via API
Then LO user logs into the application
And Navigates to Ecourt tab
Then Opens the case and approve it