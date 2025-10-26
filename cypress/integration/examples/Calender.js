describe('Calender test', ()=>{
it('Verify date selection',()=>{

const month = "12"
const year = "2025"
const date = "28"
const expectedDate = [month,date,year]
cy.visit('https://rahulshettyacademy.com/seleniumPractise/#/offers')
cy.get('.react-date-picker__inputGroup').click()
cy.get('.react-calendar__navigation__label').click()
cy.get('.react-calendar__navigation__label').click()
cy.contains('button',year).click()     //buttons tags can by identified by containing text using contains method
cy.get('.react-calendar__tile').eq(Number(month)-1).click()
cy.contains('button',date).click()       // date selected 02/28/2027

// Assertion
cy.get('.react-date-picker__inputGroup__input').each(($el,index)=>{
    cy.wrap($el).invoke('val').should('eq',expectedDate[index])
    
    
    // invoke val command for attribute "value" in DOM
})












})
})