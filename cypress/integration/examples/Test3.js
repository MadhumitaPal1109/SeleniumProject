describe('My third Test Suite', function() 
{
    it('My third Test case', function()
     {
        cy.visit("https://rahulshettyacademy.com/AutomationPractice/")
       cy.get('#checkBoxOption1').check().should('be.checked').and('have.value','option1')
       cy.get('#checkBoxOption1').uncheck().should('not.be.checked')

       //store all checkboxes at once using cmmon property
       cy.get('input[type="checkbox"]').check(['option2','option3'])

       //static dropdown
       cy.get('select').select('option2').should('have.value','option2')

       //dynamic dropdown
       cy.get('.ui-autocomplete-input').type('ind')
       cy.get('.ui-menu-item div').each(($el, index, $list) => {           
                if($el.text()=="India")
            {
                $el.click()
            } 
        })
        cy.get('.ui-autocomplete-input').should('have.value','India')

        //hidden/unhidden element
        cy.get('#displayed-text').should('be.visible')
        cy.get('#hide-textbox').click()
        cy.get('#displayed-text').should('not.be.visible')

        //radio button
        cy.get('input[value="radio2"').check().should('be.checked')
        //Alert button
        cy.get('#alertbtn').click()
        cy.get('[value="Confirm"]').click()
        cy.on('window:alert',(str)=>{
            expect(str).to.equal('Hello , share this practice page and share your knowledge')
        })  //manually triggering this cypress event


})
})
