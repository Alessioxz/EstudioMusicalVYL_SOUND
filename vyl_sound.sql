-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 01-12-2026 a las 00:50:44
-- Versión del servidor: 10.11.16-MariaDB
-- Versión de PHP: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `vyl_sound`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `arriendo_estudio`
--

CREATE TABLE `arriendo_estudio` (
  `codigo` varchar(8) NOT NULL,
  `id_tipo` int(11) NOT NULL,
  `horas` int(11) NOT NULL,
  `equipamiento_base` varchar(20) NOT NULL,
  `estado` varchar(15) NOT NULL,
  `rut_cliente` varchar(12) NOT NULL,
  `nivel_experiencia` varchar(20) DEFAULT NULL,
  `trae_instrumentos` tinyint(1) DEFAULT NULL,
  `especialidad_productor` varchar(30) DEFAULT NULL,
  `incluye_mezcla_master` tinyint(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `arriendo_estudio`
--

INSERT INTO `arriendo_estudio` (`codigo`, `id_tipo`, `horas`, `equipamiento_base`, `estado`, `rut_cliente`, `nivel_experiencia`, `trae_instrumentos`, `especialidad_productor`, `incluye_mezcla_master`) VALUES
('VYL-0001', 1, 3, 'BASICO', 'PENDIENTE', '19876543-2', 'Intermedio', 1, NULL, NULL),
('VYL-0002', 2, 4, 'PRO', 'CONFIRMADO', '20456789-K', NULL, NULL, 'Urbano/Trap', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `rut` varchar(12) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `telefono` varchar(9) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`rut`, `nombre`, `telefono`) VALUES
('19876543-2', 'Los Bunkers Tributo', '912345678'),
('20456789-K', 'MC Lucas', '987654321');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tipo_arriendo`
--

CREATE TABLE `tipo_arriendo` (
  `id` int(11) NOT NULL,
  `nombre` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tipo_arriendo`
--

INSERT INTO `tipo_arriendo` (`id`, `nombre`) VALUES
(1, 'SIN_PRODUCTOR'),
(2, 'CON_PRODUCTOR');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `arriendo_estudio`
--
ALTER TABLE `arriendo_estudio`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `fk_arriendo_tipo` (`id_tipo`),
  ADD KEY `fk_arriendo_cliente` (`rut_cliente`);

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `tipo_arriendo`
--
ALTER TABLE `tipo_arriendo`
  ADD PRIMARY KEY (`id`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `arriendo_estudio`
--
ALTER TABLE `arriendo_estudio`
  ADD CONSTRAINT `fk_arriendo_cliente` FOREIGN KEY (`rut_cliente`) REFERENCES `cliente` (`rut`),
  ADD CONSTRAINT `fk_arriendo_tipo` FOREIGN KEY (`id_tipo`) REFERENCES `tipo_arriendo` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
