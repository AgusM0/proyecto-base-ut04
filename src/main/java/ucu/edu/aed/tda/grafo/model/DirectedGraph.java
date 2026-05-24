package ucu.edu.aed.tda.grafo.model;

import ucu.edu.aed.tda.grafo.IDirectedIGraph;
import ucu.edu.aed.tda.grafo.model.edge.DirectedEdge;
import ucu.edu.aed.tda.grafo.model.edge.Edge;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DirectedGraph<V, D> implements IDirectedIGraph<V, D> {
    Set<V> conjuntoVertices;
    Set<Edge<V, D>> conjuntoAristas;

    public  DirectedGraph(){
        conjuntoVertices = new HashSet<V>();
        conjuntoAristas = new HashSet<Edge<V, D>>();
    }

    @Override
    public Set<V> successors(Comparable<V> criteria) {
        Set<V> sucesoresRetorno = new HashSet<>();
        List<Edge<V, D>> adyacenciasCriteria= this.adyacencias(criteria);
        var iterador= adyacenciasCriteria.iterator();
        while(iterador.hasNext()){
           sucesoresRetorno.add(iterador.next().source());
        }
        return Set.of();
    }

    @Override
    public Set<V> predecessors(Comparable<V> criteria) {
        return Set.of();
    }

    @Override
    public boolean agregarVertice(Object vertex) {

        return false;
    }

    @Override
    public V buscarVertice(Comparable<V> criterio) {
        return null;
    }

    @Override
    public boolean agregarArista(V source, V target, D dato) {
        DirectedEdge<V, D>nuevaAristaDirigida=new DirectedEdge<>(source, target, dato);
        if (conjuntoAristas.contains(nuevaAristaDirigida)){
            return false;
        }
        conjuntoAristas.add(nuevaAristaDirigida);
        return true;
    }

    @Override
    public boolean eliminarArista(Comparable<V> source, Comparable<V> target) {
        var iterador= conjuntoAristas.iterator();
        while(iterador.hasNext()){
            if (iterador.next().source().equals(source) && iterador.next().target().equals(target)){
                conjuntoAristas.remove(iterador.next());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removerVertice(Comparable<V> criteria) {
        var iterador= conjuntoVertices.iterator();
        while(iterador.hasNext()){
            if (iterador.next().equals(criteria)){
                conjuntoVertices.remove(iterador.next());
                return true;
            }
        }
        return false;
    }

    @Override
    public Set<V> vertices() {
        return this.conjuntoVertices;
    }

    @Override
    public Set<Edge<V,D>> aristas() {
        return this.conjuntoAristas;
    }

    @Override
    public boolean existeArista(Comparable<V> sourceCriteria, Comparable<V> targetCriteria) {
        var iterador= conjuntoAristas.iterator();
        while(iterador.hasNext()){
            if (iterador.next().source().equals(sourceCriteria) && iterador.next().target().equals(targetCriteria)){
                return true;
            }
        }
        return false;
    }

    @Override
    public Edge<V, D> obtenerArista(Comparable<V> sourceCriteria, Comparable<V> targetCriteria) {
        var iterador= conjuntoAristas.iterator();
        while(iterador.hasNext()){
            if (iterador.next().source().equals(sourceCriteria) && iterador.next().target().equals(targetCriteria)){
                return iterador.next();
            }
        }
        return null;
    }

    @Override
    public List<Edge<V, D>> adyacencias(Comparable<V> verticeCriteria) {
        var iterador= conjuntoAristas.iterator();
        List<Edge<V, D>> adyacenciasRetorno= new ArrayList<>();
        while(iterador.hasNext()){
            if (iterador.next().source().equals(verticeCriteria)){
                adyacenciasRetorno.add(iterador.next());
            }
        }
        return adyacenciasRetorno;
    }

    @Override
    public boolean esConexo() {
        return false;
    }

    @Override
    public void vaciar() {

    }

    @Override
    public boolean tieneCiclos() {
        return false;
    }
}
