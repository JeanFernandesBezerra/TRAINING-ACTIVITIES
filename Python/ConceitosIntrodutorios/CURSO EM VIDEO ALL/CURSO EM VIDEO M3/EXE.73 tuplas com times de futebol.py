times = ('corinthians', 'palmeiras', 'santos', 'gremio',
         'cruzeiro', 'flamengo', 'vasco', 'chapecoense',
         'atletico', 'botafogo', 'atletico-pr', 'bahia',
         'sao paulo', 'fluminense', 'sport recife',
         'ec vitoria', 'coritiba','avai', 'ponte preta',
         'atletico-go')

print(f'lista de times: {times}')
print(f'\nos 5 primeiros sao {times[0:5]}')
print(f'\nos 4 ultimos sao {times[-4:]}')
print(f'\ntimes em ordem alfabetica: {sorted(times)}')
print(f'o chapeconese esta na {times.index("chapecoense")+1}° posição')