<?php
header('Content-Type: application/json; charset=utf-8');
require 'conexion.php';

if (!isset($_POST['id'], $_POST['estado_actual'])) {
    echo json_encode(["success" => false, "message" => "Faltan datos requeridos"]);
    exit;
}

$id = intval($_POST['id']);
$medicamento_nuevo = isset($_POST['medicamento_nuevo']) ? trim($_POST['medicamento_nuevo']) : '';
$observacion_nueva = isset($_POST['observacion_nueva']) ? trim($_POST['observacion_nueva']) : '';
$estado_actual = trim($_POST['estado_actual']);

$sql = "UPDATE citas
        SET medicamento_nuevo = COALESCE(NULLIF(?, ''), medicamento_nuevo),
            observacion_nueva = COALESCE(NULLIF(?, ''), observacion_nueva),
            estado_actual = ?,
            fecha_seguimiento = NOW()
        WHERE id = ?";

$stmt = mysqli_prepare($conexion, $sql);
mysqli_stmt_bind_param($stmt, "sssi", $medicamento_nuevo, $observacion_nueva, $estado_actual, $id);

if (mysqli_stmt_execute($stmt)) {
    echo json_encode(["success" => true, "message" => "Seguimiento guardado correctamente"]);
} else {
    echo json_encode(["success" => false, "message" => "Error al guardar seguimiento: " . mysqli_error($conexion)]);
}

mysqli_stmt_close($stmt);
mysqli_close($conexion);
