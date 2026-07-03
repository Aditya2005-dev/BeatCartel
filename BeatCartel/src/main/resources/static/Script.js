
alert("JavaScript Loaded");
document.getElementById("uploadForm").addEventListener("submit", function(event) {

    event.preventDefault();

    let formData = new FormData();

    formData.append("uid", document.getElementById("uid").value);
    formData.append("aname", document.getElementById("uname").value);
    formData.append("bname", document.getElementById("bname").value);
    formData.append("genre", document.getElementById("genre").value);
    formData.append("file", document.getElementById("mus").files[0]);

    fetch("http://localhost:8080/upload", {
        method: "POST",
        body: formData
    })
    .then(response => response.text())
    .then(data => {
        document.getElementById("status").innerHTML="Uploaded";
    })
    .catch(error => {
        console.log(error);
    });

});