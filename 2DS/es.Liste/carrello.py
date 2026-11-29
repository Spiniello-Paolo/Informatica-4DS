carrello = []

while True:
    scelta = input("\nInserisci 'aggiungi' se vuoi aggiungere un prodotto al carrello.\nInserisci 'rimuovi' se vuoi rimuovere un oggetto dal carrello.\nInserisci 'mostra' se vuoi vedere il tuo carrello.\nInserisci'verifica' se vuoi controllare se un prodotto è nel carrello.\nInserisci 'conta' se vuoi contare il numero degli oggetti, premi Invio per uscire:\n")
    
    match scelta:
        case scelta if scelta == 'aggiungi':
            carrello.append(input("\nInserisci il prodotto da aggiungere al carrello: "))
        
        case scelta if scelta == 'rimuovi':
            rimosso = input("\nInserisci l'articolo da rimuovere dal carrello: ") 
            
            if carrello.count(rimosso) == True:
                carrello.remove(rimosso)
            else:
                print("\nL'articolo non è presente nel carrello.")
        
        case scelta if scelta == 'mostra':
            print(carrello)
            
        case scelta if scelta == 'verifica':
            controllo = input("\nInserisci il prodotto da verificare nel carrello: ")
            
            if carrello.count(controllo) == True:
                print(f"\nIl prodotto {controllo} è presente nel carrello.")
            else:
                print(f"\nIl prodotto {controllo} non è presente nel carrello.")
        
        case scelta if scelta == 'conta':
            print(f"\nCi sono {len(carrello)} prodotti nel carrello.")
                
        case _:
            print("\nNon sono riuscito ad interpretare la tua scelta.")
        
    if scelta == "":
        break