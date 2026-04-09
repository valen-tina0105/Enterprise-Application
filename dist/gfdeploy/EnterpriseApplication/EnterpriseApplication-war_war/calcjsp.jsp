<%-- 
    Document   : calcjsp
    Created on : 16/03/2026, 5:29:53 p. m.
    Author     : valen
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <h1>Mi Calculadora</h1>

        <form action="calclservlet" method="POST">

            <h2>Calculadora</h2>

            <label for="numero1">Primer numero</label>
            <input type="number" id="numero1" name="t1" required>

            <label for="numero2">Segundo numero</label>
            <input type="number" id="numero2" name="t2">

            <label for="operacion">Operacion</label>
            <select name="formType" id="operacion" onchange="revisarOperacion()">

                <option value="add">sumar</option>
                <option value="restar">restar</option>
                <option value="multiplicar">multiplicar</option>
                <option value="dividir">dividir</option>
                <option value="modulo">modulo</option>
                <option value="elevar">elevar</option>

            </select>

            <input type="submit" value="CALCULAR">

        </form>
        <script>
            function revisarOperacion() {

                const operation = document.getElementById("operacion").value;
                const secondInput = document.getElementById("numero2");
                const secondLabel = document.getElementById("labelNumero2");

                if (operation === "elevar") {
                    secondInput.style.display = "none";
                    secondLabel.style.display = "none";
                    secondInput.required = false;
                } else {
                    secondInput.style.display = "block";
                    secondLabel.style.display = "block";
                    secondInput.required = true;
                }
            }
        </script>
    </body>
</html>
