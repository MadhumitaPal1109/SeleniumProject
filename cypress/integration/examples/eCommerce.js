describe('E2E ecommerce Test Suite', function () {
    before(function () {
        //runs once before all tests
        cy.fixture('example').then(function (data) { // this will yield a js object
            this.data = data// so that js objetc data is accessible to entire class
        })
    })
    it('Submit Order', function () {

        const productName = this.data.productName
        cy.visit('https://rahulshettyacademy.com/loginpagePractise/')
        cy.get('#username').type(this.data.username)
        cy.get('#password').type(this.data.password)
        cy.get('#signInBtn').click()   //or cy.contains('Sign In').click()

        cy.contains('Shop Name').should('be.visible')  //validating text on the webpage
        cy.get('app-card').should('have.length', 4)  //validating no of products on webpage

        cy.get('app-card').filter(`:contains("${productName}")`)  //using filter command to retrieve a specific item from a list
            .then($element => {        //yielded element or locator from above promise
                cy.wrap($element).should('have.length', 1)
                cy.wrap($element).contains('button', 'Add').click()  //works without writing button also but it is good to specify its a button not a link,
                //  contains method applied only on a specific item not whole webpage; can be used with any other tag also
            })

        cy.get('app-card').eq(0).contains('button', 'Add').click()  // adding the first item from the list using eq
        cy.contains('a', 'Checkout').click()

        //assertion of sum of price of items in cart < 2000000
        let sum = 0
        cy.get('tr td:nth-child(4) strong').each($element => {
            const amount = Number($element.text().split(" ")[1].trim())        //splitting ₹. 100000 into a number format
            sum = sum + amount
        }).then(function () {
            expect(sum).lessThan(2000000)
        })

        cy.contains('button', 'Checkout').click()
        cy.get('#country').type('India')
        cy.get('.suggestions ul li a', { timeout: 6000 }).click()
        cy.get('#checkbox2').check({ force: true });
        cy.get('.btn-success').click()
        cy.get('.alert-success').should('contain', "Success! Thank you! Your order will be delivered in next few weeks")
    })
})