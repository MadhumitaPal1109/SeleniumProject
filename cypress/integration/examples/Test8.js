describe('My 8th Test Suite', function(){
it('My 8th test case',function(){
 cy.visit("https://rahulshettyacademy.com/AutomationPractice/")

 //opening a new tab in another domain
 // jQuery method prop() to retrieve attribute value as cypress doesnt have any such func so need to resolve promise first
 cy.get('#opentab').then(function(el){
    const url = el.prop('href')
    cy.visit(url) //  new domain url is https://www.qaclickacademy.com/

    cy.origin(url, ()=>{     //origin function taking a blank func, all new domain commands to be written inside this block
        cy.get(".navbar-nav a[href='about.html']").click()
    })
   
 })







})
})