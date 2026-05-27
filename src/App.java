import java.util.Scanner;
public class App 
{
 public static void main(String[] args) throws Exception
 {
  System.out.println("\f");
  Arquivo x = new Arquivo();
  Grafo g = new Grafo();
  
  App app = new App();
  app.opçoes();
  Scanner teclado = new Scanner(System.in);
  int opcao = teclado.nextInt();
  String arquivo = escolha(opcao);
  x.lerArquivo(arquivo,g);
  int caminhoMax = g.achaCaminho();
  System.out.println("O caminho máximo é:" + caminhoMax);
 }

 public void opçoes() 
 {
  System.out.println("Qual arquivo você deseja analisar? (Se quiser encerrar o programa, digite qualquer número diferente dos listados abaixo)");
  System.out.println("(1) Arquivo 10");
  System.out.println("(2) Arquivo 20");
  System.out.println("(3) Arquivo 50");
  System.out.println("(4) Arquivo 100");
  System.out.println("(5) Arquivo 200");
  System.out.println("(6) Arquivo 300"); 
  System.out.println("(7) Arquivo 500");
  System.out.println("(8) Arquivo 1000");
  System.out.println("(9) Arquivo 2000");  
  System.out.println("(10) Arquivo 5000");  
  System.out.println("(11) Arquivo 10000");  
 }

 public static String escolha(int opcao)
 {
  String arquivo = "";
  if(opcao == 1 )
  {
   arquivo = "caso00010.txt";
  }
  else if(opcao == 2)
  {
   arquivo = "caso00020.txt"; 
  }
  else if(opcao == 3)
  {
   arquivo = "caso00050.txt"; 
  }
  else if(opcao == 4)
  {
   arquivo = "caso00100.txt"; 
  }
  else if(opcao == 5)
  {
   arquivo = "caso00200.txt"; 
  }
  else if(opcao == 6)
  {
   arquivo = "caso00300.txt"; 
  }
  else if(opcao == 7)
  {
   arquivo = "caso00500.txt"; 
  }         
  else if(opcao == 8)
  {
   arquivo = "caso01000.txt"; 
  }   
  else if(opcao == 9)
  {
   arquivo = "caso02000.txt"; 
  }   
  else if(opcao ==10)
  {
   arquivo = "caso05000.txt"; 
  }
  else if(opcao==11)
  {
   arquivo = "caso10000.txt";
  }
  else
  {
   System.out.println("Programa encerrado"); 
   System.exit(0);//encerra o programa
  }
  return arquivo;
 }
}