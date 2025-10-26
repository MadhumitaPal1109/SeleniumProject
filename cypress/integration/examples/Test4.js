describe('My third Test Suite', function() 
{
    it('My third Test case', function()
     {
        cy.visit("https://rahulshettyacademy.com/AutomationPractice/")
      
        //radio button
        cy.get('input[value="radio2"').check().should('be.checked')
        //Alert button
        cy.get('#alertbtn').click()
        cy.get('[value="Confirm"]').click()
        cy.on('window:alert',(str)=>{                //manually triggering this cypress event window:alert
            expect(str).to.equal('Hello , share this practice page and share your knowledge')
        })  

        cy.on('window:confirm',(str)=>{                //manually triggering this cypress event window:confirm
            expect(str).to.equal('Hello , Are you sure you want to confirm?')
        })  

})
})
