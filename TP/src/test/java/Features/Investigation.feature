Feature: Investigator appointment and Investigation report submission

@Investigation @TC_001
Scenario: Investigator Primary appointment
Given CRM case is intimated
Given Claim is registered for "CRM"
When User logs into the application with username "TestInvestigationManagerTP01" and password "Welcome@1234"
Then Complete the Primary Investigator Appointment task