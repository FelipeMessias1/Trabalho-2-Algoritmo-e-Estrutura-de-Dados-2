import java.util.ArrayList;
import java.util.List;
public class Grafo 
{
 private List<Vertice> listaVertices;
 private List<List<Integer>> listaAdjacente;//lista das arrestas(mostra os vértices adjacentes)
 public Grafo()
 {
  this.listaVertices = new ArrayList<>();  
  this.listaAdjacente = new ArrayList<>();
 }

 public void addVertice(Vertice vertice)
 {
  listaVertices.add(vertice);  
  listaAdjacente.add(new ArrayList<>());//adiciona uma lista vazia para cada vértice
 }

 public void addArresta(int origem, int destino)
 {
  listaAdjacente.get(origem).add(destino);//adiciona a arresta que vai do vértice origem para o vértice destino
 }

 public List<Integer> getAdjacentes(int vertice) 
 {
  return listaAdjacente.get(vertice);
 }

 public List<Vertice> getVertices() 
 {
  return listaVertices;
 }



 private void dfs(int vertice, boolean[] visitados, int[] caminho)//método de busca em profundidade
 {
  visitados[vertice] = true;
  for(int adjacente: listaAdjacente.get(vertice))//percorre os vértices adjacentes do vértice "vertice" 
  {
   if(!visitados[adjacente])
   {
    dfs(adjacente, visitados, caminho);
   }
   caminho[vertice] = Math.max(caminho[vertice], 1 + caminho[adjacente]);//atualiza o caminho máximo
  }
 }

 public int achaCaminho()
 {
  int n = listaVertices.size();
  boolean[] visitados = new boolean[n];
  int[] caminho = new int[n];
  int caminhoMax =0;
  for(int i =0; i< n; i++)
  {
   if(!visitados[i]) 
   {
    dfs(i, visitados, caminho);
   }
  }
  for(int x: caminho)
  {
   if(x> caminhoMax)
   {
    caminhoMax =x;
   }
  }
  caminhoMax++;//incluindo o vértice inicial
  return caminhoMax;
 }
}