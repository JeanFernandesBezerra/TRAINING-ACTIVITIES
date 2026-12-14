from random import randint
from time import sleep

bilhete_atual = []
lista_apostas = []

print('*' * 36)
print(f'{"GERADOR DE APOSTAS ALEATÓRIAS":^36}')
print('*' * 36)

qtd_bilhetes = int(input('Quantos bilhetes deseja gerar? '))
contador_bilhetes = 1

while contador_bilhetes <= qtd_bilhetes:
    qtd_dezenas = 0
    while True:
        dezena_sorteada = randint(1, 60)
        if dezena_sorteada not in bilhete_atual:
            bilhete_atual.append(dezena_sorteada)
            qtd_dezenas += 1
        if qtd_dezenas >= 6:
            break
    bilhete_atual.sort()
    lista_apostas.append(bilhete_atual[:])
    bilhete_atual.clear()
    contador_bilhetes += 1

print('*' * 4, f' GERANDO {qtd_bilhetes} BILHETES ', '*' * 4)
for posicao, aposta in enumerate(lista_apostas):
    print(f'Bilhete #{posicao + 1}: {aposta}')
    sleep(0.5)
print('*' * 6, ' APOSTAS CONCLUÍDAS! ', '*' * 6)