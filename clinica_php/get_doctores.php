<?php
header('Content-Type: application/json');
$conexion = new mysqli("localhost", "root", "", "clinica");

$query = "SELECT id, nombre FROM personal WHERE rol = 'doctor'";
$resultado = $conexion->query($query);

$datos = [];
while($fila = $resultado->fetch_assoc()) {
    $datos[] = $fila;
}
echo json_encode($datos);
?>