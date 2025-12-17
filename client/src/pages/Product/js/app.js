async function getP() {
    try {
        const response = await fetch('http://localhost:8100/db');
        if (response.ok) {
            const data = await response.json();
            return data;
        } else {
            throw new Error('Failed to fetch data');
        }
    } catch (error) {
        console.error('Error:', error);
    }
}
const promise = getP();

promise.then(function(result){
    const products = result;

    products.forEach(product => {
     productElement = document.createElement("div");
     productElement.setAttribute("class", "group relative mb-6 cursor-pointer");
     document.getElementById("products-container").appendChild(productElement);

     let imgElement = document.createElement("img");
     let img = product.Urun_Resimleri[0];
     imgElement.setAttribute("class", "aspect-square w-full bg-gray-200 object-cover group-hover:opacity-75 lg:aspect-auto lg:h-95");
     imgElement.setAttribute("src", img);
     productElement.appendChild(imgElement);

     let nameElement = document.createElement("span");
     let name = product.Urun_Adi;
     nameElement.setAttribute("class", "text-xs text-gray-700 font-normal tracking-tight font-[Nunito, sans-serif]");
     nameElement.innerText = name;
     productElement.appendChild(nameElement);

     let priceElement = document.createElement("p");
     let price = product.Fiyat;
     priceElement.setAttribute("class", "text-xs text-gray-900 font-normal font-[Nunito, sans-serif]");
     priceElement.innerText = price;
     productElement.appendChild(priceElement);
    })

})

document.addEventListener('DOMContentLoaded', function() {
    const links = document.querySelectorAll('.dynamic-sort-link');

    links.forEach(link => {
        link.addEventListener('click', function(event) {
            event.preventDefault();

            const paramName = this.getAttribute('data-param-name');
            const paramValue = this.getAttribute('data-param-value');

            const currentUrl = window.location.href;

            const url = new URL(window.location.origin + window.location.pathname);

            paramName !== "" ? url.searchParams.set(paramName, paramValue) : null;

            window.location.href = url.toString();
        });
    });
});
