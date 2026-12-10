package cl.duoc.estudiomusicalvyl_sound.dao;

import cl.duoc.estudiomusicalvyl_sound.conexion.ConexionDB;
import cl.duoc.estudiomusicalvyl_sound.conexion.PersistenciaException;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoConProductor;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoEstudio;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoSinProductor;
import cl.duoc.estudiomusicalvyl_sound.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArriendoEstudioDAOImpl implements ArriendoEstudioDAO {

    @Override
    public List<ArriendoEstudio> listarTodos() throws PersistenciaException {
        List<ArriendoEstudio> lista = new ArrayList<>();
        String sql = """
                SELECT a.codigo, a.id_tipo, a.horas, a.equipamiento_base, a.estado,
                       a.nivel_experiencia, a.trae_instrumentos,
                       a.especialidad_productor, a.incluye_mezcla_master,
                       c.rut, c.nombre, c.telefono
                FROM arriendo_estudio a
                INNER JOIN cliente c ON a.rut_cliente = c.rut
                """;

        try (Connection conn = ConexionDB.obtenerConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                );

                int idTipo = rs.getInt("id_tipo");
                String codigo = rs.getString("codigo");
                int horas = rs.getInt("horas");
                String equipamiento = rs.getString("equipamiento_base");
                String estado = rs.getString("estado");

                ArriendoEstudio arriendo;
                if (idTipo == 1) {
                    arriendo = new ArriendoSinProductor(
                            codigo, horas, equipamiento, estado, cliente,
                            rs.getString("nivel_experiencia"),
                            rs.getBoolean("trae_instrumentos")
                    );
                } else {
                    arriendo = new ArriendoConProductor(
                            codigo, horas, equipamiento, estado, cliente,
                            rs.getString("especialidad_productor"),
                            rs.getBoolean("incluye_mezcla_master")
                    );
                }
                lista.add(arriendo);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar arriendos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean insertar(ArriendoEstudio arriendo) throws PersistenciaException {
        String sql = """
                INSERT INTO arriendo_estudio
                (codigo, id_tipo, horas, equipamiento_base, estado, rut_cliente,
                 nivel_experiencia, trae_instrumentos, especialidad_productor, incluye_mezcla_master)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionDB.obtenerConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, arriendo.getCodigo());
            ps.setInt(3, arriendo.getHoras());
            ps.setString(4, arriendo.getEquipamientoBase());
            ps.setString(5, arriendo.getEstado());
            ps.setString(6, arriendo.getCliente().getRut());

            if (arriendo instanceof ArriendoSinProductor sinProd) {
                ps.setInt(2, 1);
                ps.setString(7, sinProd.getNivelExperiencia());
                ps.setBoolean(8, sinProd.isTraeInstrumentos());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
            } else if (arriendo instanceof ArriendoConProductor conProd) {
                ps.setInt(2, 2);
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.BOOLEAN);
                ps.setString(9, conProd.getEspecialidadProductor());
                ps.setBoolean(10, conProd.isIncluyeMezclaMaster());
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar arriendo: " + e.getMessage());
        }
    }

    @Override
    public boolean actualizar(ArriendoEstudio arriendo) throws PersistenciaException {
        String sql = """
                UPDATE arriendo_estudio
                SET id_tipo = ?, horas = ?, equipamiento_base = ?, estado = ?, rut_cliente = ?,
                    nivel_experiencia = ?, trae_instrumentos = ?,
                    especialidad_productor = ?, incluye_mezcla_master = ?
                WHERE codigo = ?
                """;

        try (Connection conn = ConexionDB.obtenerConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(2, arriendo.getHoras());
            ps.setString(3, arriendo.getEquipamientoBase());
            ps.setString(4, arriendo.getEstado());
            ps.setString(5, arriendo.getCliente().getRut());
            ps.setString(10, arriendo.getCodigo());

            if (arriendo instanceof ArriendoSinProductor sinProd) {
                ps.setInt(1, 1);
                ps.setString(6, sinProd.getNivelExperiencia());
                ps.setBoolean(7, sinProd.isTraeInstrumentos());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.BOOLEAN);
            } else if (arriendo instanceof ArriendoConProductor conProd) {
                ps.setInt(1, 2);
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.BOOLEAN);
                ps.setString(8, conProd.getEspecialidadProductor());
                ps.setBoolean(9, conProd.isIncluyeMezclaMaster());
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar arriendo: " + e.getMessage());
        }
    }

    @Override
    public boolean eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM arriendo_estudio WHERE codigo = ?";

        try (Connection conn = ConexionDB.obtenerConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar arriendo: " + e.getMessage());
        }
    }
}