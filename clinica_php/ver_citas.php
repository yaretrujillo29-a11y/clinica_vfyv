<?php
header('Content-Type: application/json');

// Incluir la conexión
include 'conexion.php';

// Consulta SQL (todas las columnas de la tabla citas incluyendo fecha_registro y estado_actual)
$sql = "SELECT id, nombre, apellidos, edad, sexo, contacto, padecimiento, folio, medicamento, horario, observacion, estado_actual, fecha_registro
        FROM citas";

$result = mysqli_query($conexion, $sql);

$citas = array();

if ($result && mysqli_num_rows($result) > 0) {
    while ($row = mysqli_fetch_assoc($result)) {
        $citas[] = $row;
    }
    // Devolver los registros como JSON
    echo json_encode($citas, JSON_UNESCAPED_UNICODE);
} else {
    echo json_encode(array(
        "error" => "No se encontraron citas o error en la consulta: " . mysqli_error($conexion)
    ));
}

mysqli_close($conexion);
?>
