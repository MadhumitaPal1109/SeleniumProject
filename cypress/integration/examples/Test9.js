// <reference types="Cypress" />
/// <reference types="cypress-iframe" />  //these lines helps in autosuggestion of iframe methods
import 'cypress-iframe'


describe('frames Test', function(){
it('Demo frames',function(){
 cy.visit("https://rahulshettyacademy.com/AutomationPractice/")
 cy.frameLoaded('#courses-iframe')   //to load frame object with id

 cy.iframe().find('ul a[css="7"]').click() 
 //cy.iframe().find('.pricing-title').should('have.length',2)
  
 

 





 })
})