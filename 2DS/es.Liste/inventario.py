invent = []

while True:
    scelta = input("\nInserisci 'aggiungere' se vuoi aggiungere un prodotto.\nInserisci 'rimuovere' se vuoi rimuovere un prodotto.\nInserisci 'controllo' se vuoi controllare che il prodotto è disponibile.\nInserisci 'ordina' se vuoi ordinare in ordine alfabetico la lista.\nInserisci 'stampa' se vuoi avere la lista dei prodotti.\npremi Invio per uscire dal programma:\n")
    scelta = scelta.lower()

    match scelta:
        case scelta if scelta == "aggiungere":
            invent.append(input("\nInserisci il prodotto da aggiungere: "))
            
        case scelta if scelta == "rimuovere":
            rimosso = input("\nInserisci il nome del prodotto da rimuovere: ")
            
            if invent.count(rimosso) == True:
                invent.remove(rimosso)
            else:
                print("\nIl prodotto non esiste.")
            
        case scelta if scelta == "controllo":
            controllo = input("\nInserisci il nome del prodotto da verificare: ")
            
            if invent.count(controllo) == True:
                print(f"Il prodotto {controllo} è presente.")
            else:
                print(f"Il prodotto {controllo} è assente.")
         
        case scelta if scelta == "ordina":
            invent.sort()
            print(invent)
            
        case scelta if scelta == "stampa":
            print(invent)
        case _:
            print("\nNon sono riuscito ad interpretare la tua scelta.")
    
    
    if scelta == "":
        break 