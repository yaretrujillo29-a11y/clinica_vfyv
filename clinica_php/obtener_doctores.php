<?php
include 'conexion.php';

// Obtener solo personal con rool = 'doctor'
$sql = "SELECT id, nombre FROM personal WHERE rool = 'doctor'";
$result = $conn->query($sql);

$doctores = array();

while ($row = $result->fetch_assoc()) {
    $doctores[] = $row;
}

header('Content-Type: application/json');
echo json_encode($doctores);
?>