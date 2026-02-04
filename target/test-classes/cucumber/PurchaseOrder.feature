@tag
Feature: Purchase the order from ecommerce websiite

Background:
	Given I landed on the ecommerce Page

	@tag2
	Scenario Outline: Postive Test of Submitting the order
		Given Logged in with the username <name> and password <pasword>
		When I add product <productName> from cart
		And Checkout <productName> and submit the order
		Then Verify "THANKYOU FOR THE ORDER" message is displayed on ConfirmationPage
		
		Examples:
		| name                       | passowrd | productName |
		|Parmar.Parampreet@gmail.com | Test123@ | ZARA COAT 3 |