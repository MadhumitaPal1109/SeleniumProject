describe('My 6th Test Suite', function(){
it('My 5th test case',function(){
 cy.visit("https://rahulshettyacademy.com/AutomationPractice/")

 cy.get('tr td:nth-child(2)').each(($el,index,$list)=>{
    const seccoltext = $el.text()
    if(seccoltext.includes("Python")){
        cy.get('tr td:nth-child(2)').eq(index).next().then(function(price) {
            const priceText = price.text()
            expect(priceText).to.equal("25") 
        })
    }




 })







})
})