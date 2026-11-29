numeri = []

while True:
    scelta = input("\nInserisci 'aggiungi' per aggiungere un numero.\nInserisci 'rimuovi' se vuoi rimuovere un numero.\nInserisci 'somma' per sommare tutti i numeri nella lista.\nInserisci 'minmax' se vuoi trovare il minimo e il massimo.\nInserisci 'ordina' se vuoi ordinare la tua lista, premi Invio per uscire dal Programma:\n")
    
    match scelta:
        case scelta if scelta == "aggiungi":
            numeri.append(int(input("\nInserisci il numero da aggiungere: ")))
            
        case scelta if scelta == "rimuovi":
            rimuovi = int(input("\nInserisci il numero che vuoi rimuovere: "))
            
            if numeri.count(rimuovi) == False:
                numeri.remove()
        
        case scelta if scelta == "somma":
            somma = sum(numeri)
            print(f"\nLa somma dei numeri è:{somma}.")
        
        case scelta if scelta == "minmax":
            print(f"\nIl minimo è {min(numeri)}, e il massimo {max(numeri)}.")
            
        case scelta if scelta == "ordina":
            ordina = input("\nInserisci 'crescente' o 'decrescente': ")
            
            match ordina:
                case ordina if ordina == "crescente":
                    numeri.sort()
                    print(numeri)
                
                case ordina if ordina == "decrescente":
                    numeri.sort(reverse=True)
                    print(numeri)
                
                case _:
                    print("\nHai sbagliato, ricomincia l'operazione.")
        
        case _:
            print("\nNon ho interpretato la tua risposta.")
            
    if scelta == "":
        break