describe('My 5th Test Suite', function(){
it('My 5th test case',function(){
 cy.visit("https://rahulshettyacademy.com/AutomationPractice/")

 //Handling child tab
 cy.get('#opentab').invoke('removeAttr','target').click()   //invoke jQuery method to remove attribute

 cy.origin('https://www.qaclickacademy.com',()=>{

cy.get('#navbarSupportedContent a[href="about.html"]').click()
cy.get('.mt-50 h2').should('contain','Welcome to QAClick Academy ')
 } )
 

})












}
)