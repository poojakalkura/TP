
Feature: Claim Registration

@Registration @ManualRegistration @TC_001
Scenario: Manual Claim Registration with Policy
Given User logs into the application with username "LE_01" and password "Motor@123"
When Clicks on Register Claim tab
And Fills the Registration details for "Manual"
Then Submits and recieves the Registration number

@Registration @CRMRegistration @TC_002
Scenario: CRM claim registration
Given CRM case is intimated
Given User logs into the application with username "LE_01" and password "Motor@123"
When User opens the CRM Intimation task and proceed with registration
And Fills the Registration details for "CRM"
Then Submits and recieves the Registration number
