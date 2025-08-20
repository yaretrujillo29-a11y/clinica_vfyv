<?php
header('Content-Type: application/json; charset=utf-8');
require 'conexion.php';

$id = isset($_GET['id']) ? intval($_GET['id']) : 0;

if ($id <= 0) {
    echo json_encode(["error" => "ID inválido"]);
    exit;
}

$sql = "SELECT id, nombre, apellidos, edad, sexo, contacto, padecimiento, folio,
               medicamento, observacion, estado_actual, medicamento_nuevo,
               observacion_nueva, horario, fecha_registro, fecha_seguimiento
        FROM citas
        WHERE id = ? LIMIT 1";

$stmt = mysqli_prepare($conexion, $sql);
mysqli_stmt_bind_param($stmt, "i", $id);
mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

if ($row = mysqli_fetch_assoc($result)) {
    echo json_encode($row, JSON_UNESCAPED_UNICODE);
} else {
    echo json_encode(["error" => "Cita no encontrada"]);
}

mysqli_stmt_close($stmt);
mysqli_close($conexion);
