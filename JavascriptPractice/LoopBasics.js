const flag = true
if (!flag) {
    console.log("condition satisfied")
} else {
    console.log("condition not satisfied")
}


let i = 0
while (i < 10) {
    console.log(i)
    i = i + 2
}
let j = 0
do {
    j++
} while (i > 10);
console.log(i)
console.log("*****************************")
let n = 0
for (let k = 1; k <= 100; k++) {
    if (k % 2 == 0 && k % 5 == 0) {
        n++
        console.log(k)
        if (n == 3)
            break

    }
}