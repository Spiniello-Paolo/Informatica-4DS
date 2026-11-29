numeri = []

while True:
    c = input("Inserisci un numero o premi Invio per finire: ")
    
    if c == "":
        break
    else:
        numeri.append(int(c))
        
while True:
    filtro = input("\nInserisci 'pari' per filtrare i numeri pari.\nInserisci 'dispari per filtrare i numeri dispari.\nInserisci maggiore per visualizzare tutti i valori maggiori di un certo numero.\nInserisci ordinati per ordinare la lista di numeri: ")
    
    match filtro:
        case filtro if filtro == "pari":
            pari = []
        
            for i in range(len(numeri)):
                if numeri[i] % 2 == 0 and pari.count(numeri[i]) == False:
                    pari.append(numeri[i])

            print(pari)
    
        case filtro if filtro == "dispari":
            dispari = []
        
            for i in range(len(numeri)):
                if numeri[i] % 2 > 0 and dispari.count(numeri[i]) == False:
                    dispari.append(numeri[i])
        
            print(dispari)
    
        case filtro if filtro == "maggiore":
            maggiori = []
            valore = int(input("\nInserisci il numero di partenza: "))
        
            for i in range(len(numeri)):
                if numeri[i] >= valore and maggiori.count(numeri[i]) == False:
                    maggiori.append(numeri[i])
                    
            print(maggiori)
                
        case filtro if filtro == "ordinati":
            numeri.sort()
            print(numeri)
        
        case _:
            print("\nInserisci un filtro valido.")
            
    if filtro == "":
        break