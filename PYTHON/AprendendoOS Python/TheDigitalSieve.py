import os

allArchives = os.listdir()
#print(allArchives)

for archive in allArchives:
    if archive.endswith(".py"):
        print(archive)