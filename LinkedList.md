**1. O que é e como funciona por dentro?**

segunda-feira, 7 de dezembro de 2026

16:56

 

> Diferente do ArrayList — que guarda tudo em um único bloco contínuo da
> memória (como uma fileira de cadeiras numeradas de 0 a 10) —, o
> **LinkedList** (Lista Duplamente Encadeada) espalha os dados pela
> memória.
>
> Cada elemento que você adiciona é embrulhado dentro de um pequeno
> objeto interno chamado **Nó (Node)**. Cada nó carrega três
> informações:
>
>  

1.  O **dado** em si (ex: a String "Pizza").

2.  Uma seta (referência de memória) apontando para o **Nó Anterior**
    (prev).

3.  Uma seta (referência de memória) apontando para o **Próximo Nó**
    (next).

> Visualmente, ele funciona como uma corrente de trem:
>
> <img src="./imagens/media/image1.png"
> style="width:5.03125in;height:0.26042in" />
>
>  
>
> A própria LinkedList só precisa guardar na memória onde está o
> **primeiro vagão (first)** e onde está o **último vagão (last)**.

 

 

2\. Vantagens e Desvantagens

segunda-feira, 7 de dezembro de 2026

16:57

 

> **Vantagens (Onde ele brilha)**

- <img src="./imagens/media/image2.png"
  style="width:7.45833in;height:0.77083in" />

>  

- **Inserção e remoção rápidas no meio (durante uma iteração):** Se você
  já está percorrendo a lista e decide remover o item atual, basta ligar
  o vagão anterior direto no próximo vagão, deixando o item removido
  solto para o *Garbage Collector* limpar.

>  

- **Não precisa redimensionar:** Diferente do ArrayList (que de tempos
  em tempos precisa criar um array maior e copiar tudo para lá), o
  LinkedList cresce um nó por vez, sob demanda.

>  
>
>  
>
> **Desvantagens (Onde ele sofre)**

- <img src="./imagens/media/image3.png"
  style="width:7.45833in;height:0.77083in" />

>  

- **Maior consumo de memória:** Cada item guardado exige o espaço do
  dado + o espaço de dois ponteiros de memória (prev e next) + o
  cabeçalho do objeto Node.

>  

- **Ruim para o cache do processador:** Como os nós ficam espalhados
  aleatoriamente na memória *Heap*, o processador não consegue
  pré-carregar os próximos itens de uma vez só como faz com um array
  contínuo.

 

 

3\. Como usar na prática

segunda-feira, 7 de dezembro de 2026

17:01

O LinkedList implementa tanto a interface List (métodos comuns de lista)
quanto a interface Deque (métodos de fila de duas pontas). Por isso,
quando queremos usar os poderes exclusivos dele nas pontas, declaramos a
variável como LinkedList em vez de List.

 

Ex.:

package training.linked_list_training;

 

import java.util.LinkedList;

 

public class AulaLinkedList {

public static void main(String\[\] args) {

LinkedList\<String\> historicoNavegacao = new LinkedList\<\>();

 

historicoNavegacao.add("google.com");

historicoNavegacao.addLast("github.com"); // Faz o mesmo que o add(),
mas deixa a intenção explícita

 

historicoNavegacao.addFirst("youtube.com");

 

// Ordem atual: \[youtube.com, google.com, github.com\]

System.out.println("Histórico atual: " + historicoNavegacao);

 

System.out.println("Página mais recente (topo): " +
historicoNavegacao.getFirst());

System.out.println("Página mais antiga (base): " +
historicoNavegacao.getLast());

 

// Removendo das pontas de forma instantânea

String paginaFechada = historicoNavegacao.removeFirst(); // Tira
"youtube.com"

System.out.println("Fechou: " + paginaFechada);

 

// Percorrer do jeito certo com o for-each

// Nunca usar for(int i=0; i \< size(); i++) com .get(i) no LinkedList

> // Motivo: ele reinicia a lista para pecorrer, com o for-each,ele
> salva de onde estava

System.out.println("\nPáginas restantes:");

for (String site : historicoNavegacao) {

System.out.println("-\> " + site);

}

}

}

 

 

 
