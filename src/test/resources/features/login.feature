Feature: Login in to Opencart site
Background:
Given Opencart site is opened
Scenario Outline:
Login in with different email and password
When I login with "<email>" and "<password>" 
Then Login should be "<result>"
Examples:
| email | password | result |
| karnansasidharan01@gmail.com| karnan@1999| success |
| game@123 | karnan123 | failure |