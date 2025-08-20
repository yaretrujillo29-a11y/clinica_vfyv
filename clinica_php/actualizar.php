<?php
include 'conexion.php';

// Verificar si se recibió un ID
if (isset($_GET['id'])) {
    $id = intval($_GET['id']);

    // Obtener datos actuales
    $sql = "SELECT * FROM citas WHERE id=$id";
    $result = mysqli_query($conexion, $sql);

    if ($result && mysqli_num_rows($result) > 0) {
        $cita = mysqli_fetch_assoc($result);
    } else {
        echo "No se encontró la cita.";
        exit;
    }
}

// Procesar la edición
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id = intval($_POST['id']);
    $nombre = $_POST['nombre'];
    $apellidos = $_POST['apellidos'];
    $edad = $_POST['edad'];
    $sexo = $_POST['sexo'];
    $contacto = $_POST['contacto'];
    $padecimiento = $_POST['padecimiento'];
    $folio = $_POST['folio'];
    $medicamento = $_POST['medicamento'];
    $horario = $_POST['horario'];
    $observacion = $_POST['observacion'];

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
        echo "Cita actualizada correctamente.";
        header("Location: listar_citas.php"); // redirige a la lista
        exit;
    } else {
        echo "Error al actualizar: " . mysqli_error($conexion);
    }
}
?>

<!-- Formulario de edición -->
<form method="POST">
    <input type="hidden" name="id" value="<?= $cita['id'] ?>">
    Nombre: <input type="text" name="nombre" value="<?= $cita['nombre'] ?>"><br>
    Apellidos: <input type="text" name="apellidos" value="<?= $cita['apellidos'] ?>"><br>
    Edad: <input type="number" name="edad" value="<?= $cita['edad'] ?>"><br>
    Sexo: <input type="text" name="sexo" value="<?= $cita['sexo'] ?>"><br>
    Contacto: <input type="text" name="contacto" value="<?= $cita['contacto'] ?>"><br>
    Padecimiento: <input type="text" name="padecimiento" value="<?= $cita['padecimiento'] ?>"><br>
    Folio: <input type="text" name="folio" value="<?= $cita['folio'] ?>"><br>
    Medicamento: <input type="text" name="medicamento" value="<?= $cita['medicamento'] ?>"><br>
    Horario: <input type="text" name="horario" value="<?= $cita['horario'] ?>"><br>
    Observación: <input type="text" name="observacion" value="<?= $cita['observacion'] ?>"><br>
    <button type="submit">Guardar cambios</button>
</form>
