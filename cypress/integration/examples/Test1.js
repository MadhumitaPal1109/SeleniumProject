describe('My First Test Suite', function() 
{
    it('My First Test case', function()
     {
        cy.visit("https://rahulshettyacademy.com/seleniumPractise/#/")
        cy.get('.search-keyword').type('ca')
        cy.wait(2000)
        cy.get('.product:visible').should('have.length',4)
        //paremt child chaining
        cy.get('.products').find('.product').should('have.length',4)
        cy.get('.products').find('.product').eq(1).contains('ADD TO CART').click()

        cy.get('.products').as('productLocator')// alias command which act as variable

        //iteratng DOM elements
        cy.get('@productLocator').find('.product').each(($el, index, $list) => {
            const textveg = $el.find('h4.product-name').text() //                  
                if(textveg.includes('Cashews'))
            {
                cy.wrap($el).find('button').click()
            }
      
    })
//to assert if logo text is correct
cy.get('.brand').should('have.text','GREENKART')
//to print logs
    cy.get('.brand').then(function(logoelementvariable){
    cy.log(logoelementvariable.text())
})

console.log('test logs')//it prints in console tab in dev tools, its not relatedto cypress






})
})
