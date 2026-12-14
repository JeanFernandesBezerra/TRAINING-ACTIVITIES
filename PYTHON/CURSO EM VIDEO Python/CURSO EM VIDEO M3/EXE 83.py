expressao = str(input('Informe a equação matemática para análise: '))
controle_parenteses = []

for caractere in expressao:
    if caractere == '(':
        controle_parenteses.append('(')
    elif caractere == ')':
        if len(controle_parenteses) > 0:
            controle_parenteses.pop()
        else:
            controle_parenteses.append(')')
            break
            
if len(controle_parenteses) == 0:
    print('Análise concluída: os parênteses estão corretos!')
else:
    print('Análise concluída: há erro na ordem ou quantidade dos parênteses!')