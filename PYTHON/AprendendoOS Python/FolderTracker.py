import os

#get way by this code
print("="*30)
way = os.getcwd()
print(f'\nWay: {way}\n')

#list all archives and folders on the way
print("======all archives on the folder======")
allArchives = os.listdir(way)
print(allArchives)

print("\nlength: ", len(allArchives))