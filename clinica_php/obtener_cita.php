<?php
header('Content-Type: application/json');
include 'conexion.php';

if(isset($_GET['id'])){
    $id = $_GET['id'];

    $sql = "SELECT id, nombre, folio, medicamento, observacion, estado_actual, medicamento_nuevo, observacion_nueva 
            FROM citas WHERE id = ?";
    $stmt = mysqli_prepare($conexion, $sql);
    mysqli_stmt_bind_param($stmt, "i", $id);
    mysqli_stmt_execute($stmt);
    $result = mysqli_stmt_get_result($stmt);

    if($row = mysqli_fetch_assoc($result)){
        echo json_encode(array("success" => true, "cita" => $row));
    } else {
        echo json_encode(array("success" => false, "message" => "Cita no encontrada"));
    }

    mysqli_stmt_close($stmt);
} else {
    echo json_encode(array("success" => false, "message" => "Falta id"));
}

mysqli_close($conexion);
?>
