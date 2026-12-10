package cl.duoc.estudiomusicalvyl_sound.dao;

import cl.duoc.estudiomusicalvyl_sound.conexion.PersistenciaException;
import cl.duoc.estudiomusicalvyl_sound.model.Cliente;
import java.util.List;

public interface ClienteDAO {
    List<Cliente> listarTodos() throws PersistenciaException;
    Cliente buscarPorRut(String rut) throws PersistenciaException;
    boolean insertar(Cliente cliente) throws PersistenciaException;
}