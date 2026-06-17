#file = open("output.txt", "w")
#file.write("Hello, World!\n")
#file.write("this is a test")
#file.close()

#print("Data written to file.\n")
# make sure you save the file before running the next part of the code
file = open("test.txt", "r")

content = file.read()

print(content)

file.close()



