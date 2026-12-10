package cl.duoc.estudiomusicalvyl_sound.repository;

import cl.duoc.estudiomusicalvyl_sound.conexion.PersistenciaException;
import cl.duoc.estudiomusicalvyl_sound.dao.ArriendoEstudioDAO;
import cl.duoc.estudiomusicalvyl_sound.dao.ArriendoEstudioDAOImpl;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoEstudio;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ArriendoEstudioRepository {
    private final ArriendoEstudioDAO arriendoDAO;
    private final List<ArriendoEstudio> arriendosCache;

    public ArriendoEstudioRepository() {
        this.arriendoDAO = new ArriendoEstudioDAOImpl();
        this.arriendosCache = new ArrayList<>();
    }

    public List<ArriendoEstudio> obtenerTodos() throws PersistenciaException {
        arriendosCache.clear();
        arriendosCache.addAll(arriendoDAO.listarTodos());
        return new ArrayList<>(arriendosCache);
    }

    public boolean registrarArriendo(ArriendoEstudio arriendo) throws PersistenciaException {
        boolean insertado = arriendoDAO.insertar(arriendo);
        if (insertado) {
            arriendosCache.add(arriendo);
        }
        return insertado;
    }

    public boolean actualizarArriendo(ArriendoEstudio arriendo) throws PersistenciaException {
        boolean actualizado = arriendoDAO.actualizar(arriendo);
        if (actualizado) {
            obtenerTodos();
        }
        return actualizado;
    }

    public boolean eliminarArriendo(String codigo) throws PersistenciaException {
        boolean eliminado = arriendoDAO.eliminar(codigo);
        if (eliminado) {
            arriendosCache.removeIf(a -> a.getCodigo().equalsIgnoreCase(codigo));
        }
        return eliminado;
    }

    public boolean avanzarEstado(ArriendoEstudio arriendo) throws PersistenciaException {
        String estadoActual = arriendo.getEstado();
        String siguienteEstado = switch (estadoActual) {
            case "PENDIENTE" -> "CONFIRMADO";
            case "CONFIRMADO" -> "FINALIZADO";
            default -> "FINALIZADO";
        };

        if (estadoActual.equals(siguienteEstado)) {
            return false;
        }

        arriendo.setEstado(siguienteEstado);
        return actualizarArriendo(arriendo);
    }

    public List<ArriendoEstudio> filtrar(String textoBusqueda, String estadoFiltro) {
        String query = textoBusqueda == null ? "" : textoBusqueda.trim().toLowerCase();
        String estado = estadoFiltro == null ? "TODOS" : estadoFiltro;

        return arriendosCache.stream()
                .filter(a -> {
                    boolean coincideTexto = query.isEmpty()
                            || a.getCodigo().toLowerCase().contains(query)
                            || a.getCliente().getNombre().toLowerCase().contains(query)
                            || a.getCliente().getRut().toLowerCase().contains(query);

                    boolean coincideEstado = estado.equals("TODOS")
                            || a.getEstado().equalsIgnoreCase(estado);

                    return coincideTexto && coincideEstado;
                })
                .collect(Collectors.toList());
    }
}