grade = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]

for idx_linha in range(0, 3):
    for idx_coluna in range(0, 3):
        grade[idx_linha][idx_coluna] = int(input(f'Informe o elemento da posição ({idx_linha}, {idx_coluna}): '))

print('=' * 55)
for idx_linha in range(0, 3):
    for idx_coluna in range(0, 3):
        print(f'({grade[idx_linha][idx_coluna]:^5})', end='')
    print()