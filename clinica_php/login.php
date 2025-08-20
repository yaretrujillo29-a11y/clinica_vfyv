<?php
include "conexion.php";

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $usuario = $_POST['usuario'];
    $pass = $_POST['pass'];

    // Buscar al usuario en la tabla personal
    $sql = "SELECT * FROM personal WHERE usuario = ? AND pass = ?";
    $stmt = $conexion->prepare($sql);
    $stmt->bind_param("ss", $usuario, $pass);
    $stmt->execute();
    $resultado = $stmt->get_result();

    if ($fila = $resultado->fetch_assoc()) {
        // Usuario válido
        $response = array(
            "estado" => "ok",
            "rol" => $fila["rol"]
        );
    } else {
        // Usuario no encontrado
        $response = array(
            "estado" => "error"
        );
    }

    echo json_encode($response);

    $stmt->close();
    $conexion->close();
} else {
    echo json_encode(array("estado" => "denegado"));
}