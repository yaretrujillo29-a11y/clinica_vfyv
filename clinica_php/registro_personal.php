<?php
include "conexion.php";

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $nombre = $_POST['nombre'];
    $usuario = $_POST['usuario'];
    $pass = $_POST['pass'];
    $rol = $_POST['rol'];

    $sql = "INSERT INTO personal(nombre, usuario, pass, rol) VALUES (?, ?, ?, ?)";
    $stmt = $conexion->prepare($sql);
    $stmt->bind_param("ssss", $nombre, $usuario, $pass, $rol);

    if ($stmt->execute()) {
        echo "Datos insertados";
    } else {
        echo "Error al insertar: " . $stmt->error;
    }

    $stmt->close();
    $conexion->close();
} else {
    echo "Acceso denegado";
}