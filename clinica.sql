-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 20-08-2025 a las 18:42:25
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `clinica`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `citas`
--

CREATE TABLE `citas` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellidos` varchar(100) NOT NULL,
  `edad` int(11) NOT NULL,
  `sexo` varchar(10) NOT NULL,
  `contacto` varchar(50) DEFAULT NULL,
  `padecimiento` varchar(200) DEFAULT NULL,
  `folio` varchar(50) DEFAULT NULL,
  `medicamento` varchar(200) DEFAULT NULL,
  `medicamento_nuevo` varchar(200) DEFAULT NULL,
  `horario` varchar(50) DEFAULT NULL,
  `observacion` text DEFAULT NULL,
  `observacion_nueva` text DEFAULT NULL,
  `estado` varchar(20) DEFAULT NULL,
  `estado_actual` varchar(50) DEFAULT 'Sin Revisar',
  `fecha_registro` datetime NOT NULL DEFAULT current_timestamp(),
  `fecha_seguimiento` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pacientes`
--

CREATE TABLE `pacientes` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `apellidos` varchar(100) DEFAULT NULL,
  `edad` int(11) DEFAULT NULL,
  `sexo` varchar(10) DEFAULT NULL,
  `contacto` varchar(100) DEFAULT NULL,
  `padecimiento` text DEFAULT NULL,
  `folio` varchar(50) DEFAULT NULL,
  `fecha_registro` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `personal`
--

CREATE TABLE `personal` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `usuario` varchar(50) DEFAULT NULL,
  `pass` varchar(100) DEFAULT NULL,
  `rol` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `personal`
--

INSERT INTO `personal` (`id`, `nombre`, `usuario`, `pass`, `rol`) VALUES
(1, 'vanessa', 'vane', '123', 'doctor'),
(2, 'yare', 'yare', '456', 'enfermera'),
(3, 'juan', 'juan', '34', 'doctor'),
(4, 'jose', 'jose', '78', 'doctor'),
(5, 'juana', 'juana', '70', 'enfermera'),
(6, 'catty', 'catty', '56', 'enfermera'),
(7, 'jerandy', 'jera', '7', 'enfermera'),
(8, 'jesus', 'jesus', '5', 'doctor'),
(9, 'bBs', 'vsvsvsv', 'bsvs', 'hshs'),
(10, 'vanessa', 'vane', '56', 'doctor'),
(11, 'jesus', 'reyna', '56', 'doctor'),
(12, 'jesus', 'reyna', '56', 'doctor'),
(13, 'jesus', 'reyna', '3', 'doctor'),
(14, 'vane', 'van', '5', 'enfermera'),
(15, 'jesus', 'miranda', '22', 'doct'),
(16, 'Josué', 'jo', '1', 'doctor'),
(17, 'Miguel', 'mi', '1', 'doctor'),
(18, 'Luis Geovani', 'admin', '12345', 'doctor'),
(19, 'miri', 'miri', '12', 'doctor'),
(20, 'isrra', 'isrra', '13', 'doctor'),
(21, 'ema', 'ema', '15', 'doctor'),
(22, 'luis', 'luis', '12345', 'doctor');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `citas`
--
ALTER TABLE `citas`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `pacientes`
--
ALTER TABLE `pacientes`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `personal`
--
ALTER TABLE `personal`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `citas`
--
ALTER TABLE `citas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- AUTO_INCREMENT de la tabla `pacientes`
--
ALTER TABLE `pacientes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=60;

--
-- AUTO_INCREMENT de la tabla `personal`
--
ALTER TABLE `personal`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
