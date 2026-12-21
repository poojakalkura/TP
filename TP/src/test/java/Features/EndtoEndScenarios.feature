Feature: End to End Scenarios

Scenario: Investigator Primary appointment
Given CRM case is intimated
Given Claim is registered for "CRM"
When User logs into the application with username "TestInvestigationManagerTP01" and password "Welcome@1234"
Then Complete the Primary Investigator Appointment task
And Complete the Advocate appointment task