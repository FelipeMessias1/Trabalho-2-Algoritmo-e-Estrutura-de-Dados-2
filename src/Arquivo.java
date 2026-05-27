//Classe responsável por ler os arquivos(que dirão os valores das caixas)
import java.io.File;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Arquivo 
{
 public void lerArquivo(String arquivoX, Grafo g)
 {
  try
  {
   File file = new File(arquivoX);
   FileReader fileReader = new FileReader(file);
   BufferedReader bufferedReader = new BufferedReader(fileReader);
   String linha;//vai ser usado para percorrer o arquivo
   while((linha = bufferedReader.readLine()) != null)//enquanto a linha não for nula
   {
    String valores[] = linha.split(" ");//separa a linha em 3 valores
    int n1 = Integer.parseInt(valores[0]);
    int n2 = Integer.parseInt(valores[1]);
    int n3 = Integer.parseInt(valores[2]);
    int ordenados[] = ordenarValores(n1, n2, n3);
    n1 = ordenados[0];
    n2 = ordenados[1];
    n3 = ordenados[2];         
    Vertice v = new Vertice(n1, n2, n3);
    g.addVertice(v);
   }
   bufferedReader.close();
   List<Vertice> listaVertices = g.getVertices();
   for(int i=0; i<listaVertices.size(); i++)
   {
    for(int j=0; j<listaVertices.size(); j++)
    {
     if(i!=j && cabe(listaVertices.get(i), listaVertices.get(j)))
     {
      g.addArresta(j,i);  
     }
    }
   }
  }

  catch (FileNotFoundException e) 
  {
   System.out.println("Arquivo não encontrado: " + e.getMessage());
  }  
  catch (IOException e) 
  {
   System.out.println("Erro de leitura do arquivo: " + e.getMessage());
  }
 }

 private int [] ordenarValores(int n1,int n2, int n3)//ordena os valores do vértice de forma decrescente
 {
  int aux;
  if(n2> n1 && n2> n3)
  {
   aux = n1;
   n1 = n2;
   n2 = aux;

  }
  else if(n3>n1 && n3>n2)
  {
   aux = n1;
   n1 = n3;
   n3 = aux; 
  }
  if(n3>n2)  
  {
   aux = n2;
   n2 = n3;
   n3 = aux;
  }
  return new int[]{n1,n2,n3};
 }
 
 private boolean cabe(Vertice v1, Vertice v2)//verifica se a caixa v2 cabe na v1
 {
  if(v1.getN1() > v2.getN1() && v1.getN2() > v2.getN2() && v1.getN3() > v2.getN3())
  {
   return true;
  }
  return false;
 }
}
