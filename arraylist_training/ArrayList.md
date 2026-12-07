**Roteiro**

quarta-feira, 11 de novembro de 2026

16:29

 

**Etapa 1 — Teoria e fundamentos**\
O que é ArrayList, diferenças entre arrays e ArrayList, generics e
funcionamento básico.

**Etapa 2 — Operações fundamentais**\
Criar, adicionar, acessar, modificar e remover elementos.

 

**Etapa 3 — Percorrendo ArrayLists**\
for, for-each, size(), contains() e indexOf().

 

**Etapa 4 — Um pouco mais avançado**\
ArrayList de objetos, ordenação, pesquisa, comparações e listas dentro
de listas.

 

**Etapa 5 — Desafios**\
Exercícios progressivos, desde operações simples até pequenos problemas
de lógica.

 

**Etapa 6 — Mini projeto**\
Construção de um sistema utilizando ArrayList na prática.

 

 

**Teoria e fundamentos - A1**

quarta-feira, 11 de novembro de 2026

16:31

 

> **O QUE É UM ARRAY LIST**
>
>  
>
> O ArrayList é uma estrutura de dados do Java que permite armazenar uma
> coleção de elementos e alterar dinamicamente a quantidade de elementos
> armazenados.
>
>  
>
>  
>
>  
>
> **Array vs ArrayList**
>
>  

| **CARACTERÍSTICAS** | **ARRAY** | **ARRAYLIST** |
|:-------------------:|:---------:|:-------------:|
|       Tamanho       |   Fixo    |   Dinâmico    |
| Adicionar elementos |  Manual   |     Add()     |
|  Remover elementos  |  Manual   |   Remove()    |
|  Consultar tamanho  |  Lenght   |    Size()     |
|  Acessar elemento   |   \[\]    |     Get()     |
|  Alterar elemento   |  \[\] =   |      set      |

>  
>
>  
>
> **TIPO EQUIVALENTE**
>
>  
>
> O ArrayList não aceita tipos primitivos, apenas tipos equivalentes em
> classes,chamados wrappers.
>
>  

| **Tipo primitivo** | **Wrapper** |
|:------------------:|:-----------:|
|        int         |   Integer   |
|       double       |   Double    |
|        char        |  Character  |
|      boolean       |   Boolean   |

>  
>
>  
>
> **CRIANDO ARRAYLIST**
>
>  

- **ArrayList:** indica a estrutura de dados.

>  

- **\<Integer\>:** indica que a lista armazenará números inteiros.

>  

- **numeros:** nome da nossa variável.

>  

- **new ArrayList\<\>():** cria uma nova lista.

>  

<table style="width:84%;">
<colgroup>
<col style="width: 84%" />
</colgroup>
<thead>
<tr>
<th><p>CÓDIGO MODELO</p></th>
</tr>
</thead>
<tbody>
<tr>
<td><p>import java.util.ArrayList;</p>
<p> </p>
<p>public class Main {</p>
<p>public static void main(String[] args) {</p>
<p> </p>
<p>ArrayList&lt;Integer&gt; numeros = new ArrayList&lt;&gt;();</p>
<p> </p>
<p>}</p>
<p>}</p></td>
</tr>
</tbody>
</table>

>  
>
> **COMO O ARRAYLIST FUNCIONA INTERNAMENTE**
>
>  
>
> Internamente ele utiliza um array tradicional.
>
> Quando adiciona elementos e a capacidade interna acaba, o Java cria um
> array interno maior e transfere os elementos para ele.
>
>  
>
>  

 

 

**Exercícios rápidos - A1**

quarta-feira, 11 de novembro de 2026

16:51

 

1.  **Qual é a principal vantagem do ArrayList em relação ao array
    tradicional?**

    1.  Ele armazena apenas números.

    2.  Ele permite alterar dinamicamente a quantidade de elementos.

    3.  Ele não utiliza índices.

>  

2.  **O que significa ArrayList\<Integer\>?**

    1.  Uma lista que armazena números inteiros por meio da classe
        Integer.

    2.  Uma lista que armazena qualquer tipo de dado.

    3.  Uma lista que possui exatamente um elemento.

>  

3.  **Qual é o índice do primeiro elemento?**

    1.  1

    2.  -1

    3.  0

>  

4.  **O ArrayList possui tamanho fixo?**

    1.  Sim, sempre.

    2.  Não, sua quantidade de elementos pode aumentar ou diminuir.

    3.  Sim, mas somente para números

>  

5.  **Interpretando código**

> <img src="./imagens/media/image1.png"
> style="width:4.375in;height:1.77083in" />
>
>  

1.  Quantos elementos existem nessa lista?

2.  Qual elemento está no índice 0?

3.  Qual elemento está no índice 2?

4.  Se adicionarmos "Maria", quantos elementos teremos?

5.  É possível adicionar outro "Ana"?

>  

 

 

**Métodos fundamentais - A2**

quarta-feira, 11 de novembro de 2026

17:00

 

1 - Adicionar elementos — <span class="mark">add()</span>

> Adiciona o elemento ao final

<img src="./imagens/media/image2.png"
style="width:5in;height:3.40625in" />

 

2 - Consulta o elemento — <span class="mark">get()</span>

> Utilizado para acessar elementos específicos
>
> <img src="./imagens/media/image3.png"
> style="width:3.54167in;height:0.79167in" />
>
>  

3 - Modificar elementos — <span class="mark">set()</span>

> Remove o que tiver na posição 2 e põe "Júlia" no lugar
>
> <img src="./imagens/media/image4.png"
> style="width:3.21875in;height:0.79167in" />
>
> Deve-se informar o index e o valor a ser colocado
>
>  

4 - Remover elementos — <span class="mark">remove()</span>

> Removendo pelo index:
>
> <img src="./imagens/media/image5.png"
> style="width:2.88542in;height:0.66667in" />
>
>  
>
> Removendo pelo valor:
>
> <img src="./imagens/media/image6.png"
> style="width:2.90625in;height:0.76042in" />
>
>  

5 - Consultar quantidade — <span class="mark">size()</span>

> <img src="./imagens/media/image7.png"
> style="width:3.57292in;height:0.84375in" />

 

 

 

Desafio 1 - Cadastro de nomes - A2

quarta-feira, 11 de novembro de 2026

18:41

 

> Crie um programa em Java que:

1.  Crie um ArrayList de Strings chamado alunos.

2.  Adicione os nomes João, Maria e Pedro.

3.  Imprima o segundo aluno da lista.

4.  Substitua Pedro por Carlos.

5.  Remova João.

6.  Imprima a lista completa.

7.  Imprima a quantidade de alunos restantes.

>  
>
> Regras:

- Utilizar os métodos ensinados

- Não utilizar arrays tradicionais.

- Não utilizar laços de repetição ainda.

>  
>
> Resultado esperado:
>
> <img src="./imagens/media/image8.png"
> style="width:3.27083in;height:1.34375in" />
>
>  

 

**CÓDIGO:**

package training.array_list;

import java.util.ArrayList;

 

public class RegisterName {

public static void main(String\[\] args) {

ArrayList\<String\> registerName = new ArrayList\<\>();

 

registerName.add("Joao");

registerName.add("Maria");

registerName.add("Pedro");

 

System.out.println("Second name: " + registerName.get(1));

 

System.out.println("\n--- Current names ---");

for (String name : registerName) {

System.out.println(name);

}

 

// Changing Pedro to Carlos

registerName.set(2, "Carlos");

 

System.out.println("\n--- Current names after change Pedro ---");

for (String name : registerName) {

System.out.println(name);

}

 

// removing Joao

registerName.remove("Joao");

 

System.out.println("\n--- Current names after remove Joao ---");

for (int numPeople = 0; numPeople \< registerName.toArray().length;
numPeople++) {

System.out.println(registerName.get(numPeople));

}

 

System.out.println("\n--- total people ---");

System.out.println("Total people: " + registerName.size());

 

 

}

}

 

 

**Percorrendo ArrayList - A3**

quarta-feira, 11 de novembro de 2026

19:46

 

> **Métodos:**

- contains(): verifica se determinado elemento existe.

>  

- indexOf(): encontra o índice de determinado elemento.

>  

- isEmpty(): verifica se a lista está vazia.

>  

- clear(): remove todos os elementos.

>  
>
>  

 

 

Desafio 2 - Sistema de pesquisa de alunos - A3

quarta-feira, 11 de novembro de 2026

19:48

 

> Crie um programa que:

1.  Crie um ArrayList de Strings chamado students.

2.  Adicione cinco nomes.

3.  Percorra a lista e imprima todos os nomes.

4.  Verifique se existe um aluno chamado "Carlos" utilizando contains().

5.  Descubra a posição de "Maria" utilizando indexOf().

6.  Verifique se a lista está vazia utilizando isEmpty().

 

CODE:

package training.array_list;

 

import java.util.ArrayList;

 

public class SearchStudent {

public static void main(String\[\] args) {

ArrayList\<String\> listStudents = new ArrayList\<\>();

listStudents.add("Jean");

listStudents.add("Kamille");

listStudents.add("Rafael");

listStudents.add("Maria");

listStudents.add("Joao");

 

System.out.println("List of students: " + listStudents);

for (int NumStudents = 0; NumStudents \< listStudents.size();
NumStudents++){

System.out.println(listStudents.get(NumStudents));

}

 

System.out.println("\nContains Carlos: " +
listStudents.contains("Carlos"));

 

System.out.println("\nIndex of Maria: " +
listStudents.indexOf("Maria"));

 

System.out.println("\nA lista está vazia: " + listStudents.isEmpty());

}

}

 

 

Desafio 3 – Gerenciamento de produtos

quinta-feira, 12 de novembro de 2026

09:34

 

> Crie um programa que:

1.  Adicionar cinco produtos.

2.  Verificar se "Mouse" está cadastrado utilizando contains().

3.  Encontrar a posição de "Teclado" utilizando indexOf().

4.  Remover "Monitor" utilizando remove().

5.  Verificar a quantidade de produtos restantes utilizando size().

6.  Percorrer a lista e imprimir os produtos restantes.

7.  Criar uma condição if para informar se "Mouse" existe ou não.

>  
>
>  
>
> CODE:
>
> package product_management;
>
>  
>
> import java.util.ArrayList;
>
>  
>
> public class ProductManagement {
>
>  
>
> static void showProducts(ArrayList\<String\> products) {
>
> System.out.println("Current list: " + products);
>
> }
>
>  
>
> public static void main(String\[\] args) {
>
>  
>
> ArrayList\<String\> products = new ArrayList\<\>();
>
>  
>
> products.add("mouse");
>
> products.add("keyboard");
>
> products.add("headset");
>
> products.add("headphone");
>
> products.add("monitor");
>
>  
>
> System.out.println("\nContains mouse: " + products.contains("mouse"));
>
> System.out.println("Index of keyboard: " +
> products.indexOf("keyboard"));
>
> showProducts(products);
>
>  
>
> System.out.println("\n- - - REMOVING MONITOR - - - ");
>
> products.remove("monitor");
>
> showProducts(products);
>
>  
>
> System.out.println("\n- - - REMAINING PRODUCTS - - -");
>
> System.out.println("Total products: " + products.size());
>
> for (int currentProduct = 0; currentProduct \< products.size();
> currentProduct++) {
>
> System.out.print(" \| " + products.get(currentProduct));
>
> }
>
> System.out.print(" \| ");
>
>  
>
> if (products.contains("mouse")) {
>
> System.out.println("\nIt has a mouse.");
>
> } else {
>
> System.out.println("\nIt doesn't have a mouse.");
>
> }
>
> }
>
> }
