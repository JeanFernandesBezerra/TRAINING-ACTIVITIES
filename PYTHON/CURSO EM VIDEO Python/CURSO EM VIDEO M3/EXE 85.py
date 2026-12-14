colecao_numerica = [[], []]
entrada_num = 0

for indice_leitura in range(1, 8):
    entrada_num = int(input(f'Insira o {indice_leitura}º número inteiro: '))
    if entrada_num % 2 == 0:
        colecao_numerica[0].append(entrada_num)
    else:
        colecao_numerica[1].append(entrada_num)

print('=' * 55)
colecao_numerica[0].sort()
colecao_numerica[1].sort()
print(f'Lista ordenada dos números pares: {colecao_numerica[0]}')
print(f'Lista ordenada dos números ímpares: {colecao_numerica[1]}')