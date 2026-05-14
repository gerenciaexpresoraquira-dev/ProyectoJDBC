<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Resultado Reserva</title>
</head>
<body>

    <h1>Reserva realizada correctamente</h1>

    <p>Nombre: <%= request.getAttribute("nombre") %></p>

    <p>Origen: <%= request.getAttribute("origen") %></p>

    <p>Destino: <%= request.getAttribute("destino") %></p>

    <p>Fecha: <%= request.getAttribute("fecha") %></p>

    <p>Hora: <%= request.getAttribute("hora") %></p>

    <p>Número de personas: <%= request.getAttribute("personas") %></p>

</body>
</html>
