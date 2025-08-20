<?php
include 'conexion.php';

// Ahora sí incluimos la fecha_registro
$query = "SELECT nombre, apellidos, edad, sexo, contacto, padecimiento, folio, fecha_registro 
          FROM pacientes 
          ORDER BY id DESC";

$result = $conexion->query($query);

$pacientes = array();

if ($result) {
    while ($fila = $result->fetch_assoc()) {
        $pacientes[] = $fila;
    }
    header('Content-Type: application/json');
    echo json_encode($pacientes);
} else {
    echo json_encode(array("error" => "No se pudo obtener datos"));
}

$conexion->close();
?>
