<?php
header("Content-Type: application/json; charset=UTF-8");
include 'conexion.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    echo json_encode(["status" => "error", "message" => "Método no permitido"]);
    exit;
}

$id = isset($_POST['id']) ? intval($_POST['id']) : 0;
if ($id <= 0) {
    echo json_encode(["status" => "error", "message" => "ID inválido"]);
    exit;
}

$nombre       = $_POST['nombre'] ?? '';
$apellidos    = $_POST['apellidos'] ?? '';
$edad         = $_POST['edad'] ?? '';
$sexo         = $_POST['sexo'] ?? '';
$contacto     = $_POST['contacto'] ?? '';
$padecimiento = $_POST['padecimiento'] ?? '';
$folio        = $_POST['folio'] ?? '';
$medicamento  = $_POST['medicamento'] ?? '';
$horario      = $_POST['horario'] ?? '';
$observacion  = $_POST['observacion'] ?? '';

$sql = "UPDATE citas SET 
    nombre='$nombre',
    apellidos='$apellidos',
    edad='$edad',
    sexo='$sexo',
    contacto='$contacto',
    padecimiento='$padecimiento',
    folio='$folio',
    medicamento='$medicamento',
    horario='$horario',
    observacion='$observacion'
    WHERE id=$id";

if (mysqli_query($conexion, $sql)) {
    echo json_encode(["status" => "success", "message" => "Cita actualizada correctamente"]);
} else {
    echo json_encode(["status" => "error", "message" => mysqli_error($conexion)]);
}
