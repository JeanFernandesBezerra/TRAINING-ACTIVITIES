grade = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
total_pares = topo_linha_dois = total_coluna_tres = 0

for idx_linha in range(0, 3):
    for idx_coluna in range(0, 3):
        grade[idx_linha][idx_coluna] = int(input(f'Informe o elemento da posição ({idx_linha}, {idx_coluna}): '))

print('=' * 55)
for idx_linha in range(0, 3):
    for idx_coluna in range(0, 3):
        print(f'({grade[idx_linha][idx_coluna]:^5})', end='')
        if grade[idx_linha][idx_coluna] % 2 == 0:
            total_pares += grade[idx_linha][idx_coluna]
    print()

print('=' * 55)
print(f'Somatório de todos os números pares: {total_pares}.')

for idx_linha in range(0, 3):
    total_coluna_tres += grade[idx_linha][2]
print(f'Somatório dos elementos da última coluna: {total_coluna_tres}.')

for idx_coluna in range(0, 3):
    if idx_coluna == 0 or grade[1][idx_coluna] > topo_linha_dois:
        topo_linha_dois = grade[1][idx_coluna]
print(f'Maior número encontrado na segunda linha: {topo_linha_dois}.')