valores = []
for i in range(0, 5):
    num = int(input('Informe um número: '))
    if i == 0 or num > valores[-1]:
        valores.append(num)
        print('Inserido no final da sequência...')
    else:
        indice = 0
        while indice < len(valores):
            if num <= valores[indice]:
                valores.insert(indice, num)
                print(f'Inserido na posição {indice} da sequência...')
                break
            indice += 1
print('-=' * 30)
print(f'A lista ordenada ficou assim: {valores}')