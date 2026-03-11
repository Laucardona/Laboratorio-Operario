package Datos;

import java.util.HashMap;
import Logica.Operario;

public class ModeloDatos {

    HashMap<String, Operario> lista = new HashMap<>();

    public boolean registrar(Operario op) {

        if(lista.containsKey(op.getDocumento())) {
            return false;
        }

        lista.put(op.getDocumento(), op);
        return true;
    }

    public Operario consultar(String documento) {

        if(lista.containsKey(documento)) {
            return lista.get(documento);
        }

        return null;
    }

    public void listar() {

        for(Operario op : lista.values()) {
            System.out.println(op);
        }
    }
}