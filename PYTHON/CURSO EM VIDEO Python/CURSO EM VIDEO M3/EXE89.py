diario_classe = []

while True:
    nome_estudante = str(input('Nome do estudante: '))
    avaliacao_1 = float(input('Nota da 1ª avaliação: '))
    avaliacao_2 = float(input('Nota da 2ª avaliação: '))
    nota_final = (avaliacao_1 + avaliacao_2) / 2
    diario_classe.append([nome_estudante, [avaliacao_1, avaliacao_2], nota_final])

    continuar_cadastro = str(input('Cadastrar outro estudante? [S/N] ')).strip().upper()[0]
    if continuar_cadastro == 'N':
        break

print('=' * 55)
print(f'{"COD.":<5}{"ESTUDANTE":<14}{"MÉDIA":>8}')
print('-' * 30)
for codigo, dados_estudante in enumerate(diario_classe):
    print(f'{codigo:<5}{dados_estudante[0]:<14}{dados_estudante[2]:>8.1f}')

while True:
    print('-' * 42)
    codigo_consulta = int(input('Digite o código para detalhar notas (999 para sair): '))
    if codigo_consulta == 999:
        print('Encerrando sistema de consulta...')
        break
    if codigo_consulta <= len(diario_classe) - 1:
        print(f'Avaliações de {diario_classe[codigo_consulta][0]}: {diario_classe[codigo_consulta][1]}')
print('--- FIM DA SESSÃO ---')