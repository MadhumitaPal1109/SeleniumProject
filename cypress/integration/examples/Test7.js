describe('My 6th Test Suite', function(){
it('My 5th test case',function(){
 cy.visit("https://rahulshettyacademy.com/AutomationPractice/")

 cy.get('.mouse-hover-content').invoke('show') //invoke jQuery method show to show hidden options
 cy.contains('Top').click()
 cy.url().should('include','top')







})
})