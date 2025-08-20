<?php
include 'conexion.php';

$nombre = $_POST['nombre'] ?? '';
$apellidos = $_POST['apellidos'] ?? '';
$edad = $_POST['edad'] ?? '';
$sexo = $_POST['sexo'] ?? '';
$contacto = $_POST['contacto'] ?? '';
$padecimiento = $_POST['padecimiento'] ?? '';
$folio = $_POST['folio'] ?? '';
$medicamento = $_POST['medicamento'] ?? '';
$horario = $_POST['horario'] ?? '';
$observacion = $_POST['observacion'] ?? '';

// Insertar en tabla citas
$sql = "INSERT INTO citas (nombre, apellidos, edad, sexo, contacto, padecimiento, folio, medicamento, horario, observacion) 
        VALUES ('$nombre', '$apellidos', '$edad', '$sexo', '$contacto', '$padecimiento', '$folio', '$medicamento', '$horario', '$observacion')";

if (mysqli_query($conexion, $sql)) {
    // Si se insertó, eliminar de pacientes
    $deleteSql = "DELETE FROM pacientes WHERE folio = '$folio'";
    mysqli_query($conexion, $deleteSql);
    echo "Cita guardada y paciente eliminado";
} else {
    echo "Error al guardar cita: " . mysqli_error($conexion);
}
?>