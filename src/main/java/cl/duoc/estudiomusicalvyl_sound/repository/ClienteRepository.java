package cl.duoc.estudiomusicalvyl_sound.repository;

import cl.duoc.estudiomusicalvyl_sound.conexion.PersistenciaException;
import cl.duoc.estudiomusicalvyl_sound.dao.ClienteDAO;
import cl.duoc.estudiomusicalvyl_sound.dao.ClienteDAOImpl;
import cl.duoc.estudiomusicalvyl_sound.model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {
    private final ClienteDAO clienteDAO;
    private final List<Cliente> clientesCache;

    public ClienteRepository() {
        this.clienteDAO = new ClienteDAOImpl();
        this.clientesCache = new ArrayList<>();
    }

    public List<Cliente> obtenerTodos() throws PersistenciaException {
        clientesCache.clear();
        clientesCache.addAll(clienteDAO.listarTodos());
        return new ArrayList<>(clientesCache);
    }

    public Cliente buscarPorRut(String rut) throws PersistenciaException {
        return clienteDAO.buscarPorRut(rut);
    }

    public boolean registrarCliente(Cliente cliente) throws PersistenciaException {
        boolean insertado = clienteDAO.insertar(cliente);
        if (insertado) {
            clientesCache.add(cliente);
        }
        return insertado;
    }
}