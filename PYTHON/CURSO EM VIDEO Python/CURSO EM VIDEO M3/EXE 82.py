todos_valores = []
lista_pares = []
lista_impares = []

while True:
    valor = int(input('Informe um número inteiro: '))
    todos_valores.append(valor)
    if valor % 2 == 0:
        lista_pares.append(valor)
    else:
        lista_impares.append(valor)
    opcao = str(input('Deseja inserir outro? [S/N] ')).strip().upper()[0]
    if opcao == 'N':
        break

print('-=' * 30)
print(f'Todos os números informados: {todos_valores}')
print(f'Números pares encontrados: {lista_pares}')
print(f'Números ímpares encontrados: {lista_impares}')