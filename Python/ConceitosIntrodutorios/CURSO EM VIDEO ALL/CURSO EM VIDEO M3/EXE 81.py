lista_numeros = []
while True:
    lista_numeros.append(int(input('Informe um número: ')))
    continuar = str(input('Deseja prosseguir? [S/N] '))
    if continuar in 'Nn':
        break
print('-=' * 30)
print(f'Foram inseridos {len(lista_numeros)} itens.')
lista_numeros.sort(reverse=True)
print(f'A sequência do maior para o menor é: {lista_numeros}')
if 5 in lista_numeros:
    print('O número 5 está presente na lista!')
else:
    print('O número 5 não consta na lista!')