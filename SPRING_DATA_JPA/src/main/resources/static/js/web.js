
let get = document.querySelector("#bars");
let min = document.querySelector(".left-part");
let p_bars = document.querySelector("#p-bars");
let m = document.querySelector(".p-right-part");



let sub_menu = document.querySelector("#down-arrow");
let sub_menu1 = document.querySelector("#down-arrow1");
let sub_menu2 = document.querySelector("#down-arrow2");
let sub_menu3 = document.querySelector("#down-arrow3");

let get_class = document.querySelector(".sub-item");
let get_class1 = document.querySelector(".sub-item1");
let get_class2 = document.querySelector(".sub-item2");
let get_class3 = document.querySelector(".sub-item3");




sub_menu.addEventListener("click", () => {

    get_class.classList.toggle("active");
});


sub_menu1.addEventListener("click", () => {

    get_class1.classList.toggle("active");
});

sub_menu2.addEventListener("click", () => {

    get_class2.classList.toggle("active");
});

sub_menu3.addEventListener("click", () => {

    get_class3.classList.toggle("active");
});




p_bars.addEventListener("click", () => {

    min.classList.toggle("active");
    m.classList.toggle("active1");

});









/*down.addEventListener("click",()=>{
    var c=document.querySelector(".sub-item");
    c.classList.toggle("active");
});

get.addEventListener("click",()=>{
    min.classList.toggle("collapse");
});
*/
/*var swiper = new Swiper(".slider-container", {
     spaceBetween: 30,
     centeredSlides: false,
     autoplay: {
       delay: 2500,
       disableOnInteraction: false,
     },
     pagination: {
       el: ".swiper-pagination",
       clickable: true,
     },
     loop:true
   });*/

