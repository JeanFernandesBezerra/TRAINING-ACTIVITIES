registro_atual = []
banco_pessoas = []
peso_maximo = peso_minimo = 0

while True:
    registro_atual.append(str(input('Informe o nome do participante: ')))
    registro_atual.append(float(input('Informe a massa corporal (kg): ')))

    if len(banco_pessoas) == 0:
        peso_maximo = peso_minimo = registro_atual[1]
    else:
        if registro_atual[1] > peso_maximo:
            peso_maximo = registro_atual[1]
        if registro_atual[1] < peso_minimo:
            peso_minimo = registro_atual[1]

    banco_pessoas.append(registro_atual[:])
    registro_atual.clear()

    resposta_usuario = str(input('Deseja inserir outro registro? [S/N] ')).strip().upper()[0]
    if resposta_usuario == 'N':
        break

print('=' * 55)
print(f'Total de participantes registrados: {len(banco_pessoas)}.')
print(f'Maior massa registrada: {peso_maximo} kg -> Pertence a: ', end='')
for individuo in banco_pessoas:
    if individuo[1] == peso_maximo:
        print(f'({individuo[0]}) ', end='')
print()
print(f'Menor massa registrada: {peso_minimo} kg -> Pertence a: ', end='')
for individuo in banco_pessoas:
    if individuo[1] == peso_minimo:
        print(f'({individuo[0]}) ', end='')
print()