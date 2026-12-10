import os
new_folder = "Test_area"

if os.path.exists(new_folder):
    print("The folder exists")
    print("protocol canceled")
else:
    print(f'The folder {new_folder} sucessfully created')
    os.mkdir(new_folder)