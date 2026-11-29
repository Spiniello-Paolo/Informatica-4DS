dati = [int(input("inserisci il primo dato: ")), int(input("inserisci il secondo dato: ")), int(input("inserisci il terzo dato: ")), int(input("inserisci il quarto dato: ")), int(input("inserisci il quinto dato: "))] 

def instogrammi(a):
    for numero in a:
        print("* " * numero)
    
print(instogrammi(dati))