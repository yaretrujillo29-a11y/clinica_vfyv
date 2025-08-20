<?php
header('Content-Type: application/json');
include 'conexion.php';

if(isset($_POST['id'])){
    $id = $_POST['id'];

    $sql = "DELETE FROM citas WHERE id = ?";
    $stmt = mysqli_prepare($conexion, $sql);
    mysqli_stmt_bind_param($stmt, "i", $id);

    if(mysqli_stmt_execute($stmt)){
        echo json_encode(array(
            "success" => true,
            "message" => "Cita eliminada correctamente"
        ));
    } else {
        echo json_encode(array(
            "success" => false,
            "message" => "Error al eliminar la cita: " . mysqli_error($conexion)
        ));
    }

    mysqli_stmt_close($stmt);
} else {
    echo json_encode(array(
        "success" => false,
        "message" => "Falta el ID de la cita"
    ));
}

mysqli_close($conexion);
?>
