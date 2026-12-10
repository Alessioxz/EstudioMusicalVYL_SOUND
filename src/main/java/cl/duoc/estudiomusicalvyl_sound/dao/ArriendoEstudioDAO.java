package cl.duoc.estudiomusicalvyl_sound.dao;

import cl.duoc.estudiomusicalvyl_sound.conexion.PersistenciaException;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoEstudio;
import java.util.List;

public interface ArriendoEstudioDAO {
    List<ArriendoEstudio> listarTodos() throws PersistenciaException;
    boolean insertar(ArriendoEstudio arriendo) throws PersistenciaException;
    boolean actualizar(ArriendoEstudio arriendo) throws PersistenciaException;
    boolean eliminar(String codigo) throws PersistenciaException;
}