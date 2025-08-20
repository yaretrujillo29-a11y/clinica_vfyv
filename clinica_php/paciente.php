<?php
// Incluir conexión a la base de datos
include 'conexion.php';

// Verificar que los datos se hayan enviado por POST
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    // Obtener datos del formulario
    $nombre        = $_POST['nombre'];
    $apellidos     = $_POST['apellidos'];
    $edad          = $_POST['edad'];
    $sexo          = $_POST['sexo'];
    $contacto      = $_POST['contacto'];
    $padecimiento  = $_POST['padecimiento'];
    $folio         = $_POST['folio'];

    // Validar que no estén vacíos
    if (
        empty($nombre) || empty($apellidos) || empty($edad) ||
        empty($sexo) || empty($contacto) || empty($padecimiento) || empty($folio)
    ) {
        echo "error: campos vacíos";
        exit;
    }

    // Insertar en la base de datos
    $query = "INSERT INTO pacientes (nombre, apellidos, edad, sexo, contacto, padecimiento, folio)
              VALUES (?, ?, ?, ?, ?, ?, ?)";

    $stmt = $conexion->prepare($query);
    $stmt->bind_param("ssissss", $nombre, $apellidos, $edad, $sexo, $contacto, $padecimiento, $folio);

    if ($stmt->execute()) {
        echo "success";
    } else {
        echo "error: no se pudo registrar";
    }

    $stmt->close();
    $conexion->close();
} else {
    echo "error: método no permitido";
}
?>