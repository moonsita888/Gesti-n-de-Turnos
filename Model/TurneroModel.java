package com.model;

import java.util.LinkedList;

/**
 * Modelo que gestiona la lógica de atención de clientes.
 */
public class TurneroModel {
    private LinkedList<Cliente> colaNormal = new LinkedList<>();
    private LinkedList<Cliente> pilaUrgente = new LinkedList<>();

    // Contadores de atención
    private int atendidosNormal = 0;
    private int atendidosUrgente = 0;

    public void agregarCliente(Cliente c) {
        if (c.getTipoAtencion().equalsIgnoreCase("URGENTE")) {
            pilaUrgente.push(c); // LIFO
        } else {
            colaNormal.offer(c); // FIFO
        }
    }

    /**
     * Atiende al siguiente cliente (primero urgentes, luego normales).
     */
    public Cliente atenderSiguiente() {
        if (!pilaUrgente.isEmpty()) {
            atendidosUrgente++;
            return pilaUrgente.pop();
        } else if (!colaNormal.isEmpty()) {
            atendidosNormal++;
            return colaNormal.poll();
        }
        return null;
    }

    public Cliente verSiguiente() {
        if (!pilaUrgente.isEmpty()) return pilaUrgente.peek();
        if (!colaNormal.isEmpty()) return colaNormal.peek();
        return null;
    }


    public LinkedList<Cliente> getColaNormal() { return colaNormal; }
    public LinkedList<Cliente> getPilaUrgente() { return pilaUrgente; }

    public int getAtendidosNormal() { return atendidosNormal; }
    public int getAtendidosUrgente() { return atendidosUrgente; }
    public int getAtendidosTotales() { return atendidosNormal + atendidosUrgente; }
}