#scrivi un  programma che gestisca una lista di studenti

#scelta per aggiungere , rimuovere, controllare se uno studente è presente e stampare la lista degli studenti

stud = []

while True:
    scelta = input("\nScrivi 'aggiungere' se vuoi aggiungere uno studente. \nScrivi 'rimuovere' se vuoi rimuovere uno studente. \nScrivi 'controllo' per controllare se è presente uno studente\n scrivi 'stampa' se vuoi avere la lista degli studenti.\nSe vuoi uscire dal programma premi Invio: ")
    scelta = scelta.lower()

    match scelta:
        case scelta if scelta == "aggiungere":
            stud.append(input("\nInserisci lo studente da aggiungere: "))
            
        case scelta if scelta == "rimuovere":
            rimosso = input("\nInserisci il nome dello studente da rimuovere: ")
            
            if stud.count(rimosso) == True:
                stud.remove(rimosso)
            else:
                print("\nLo studente non esiste.")
            
        case scelta if scelta == "controllo":
            controllo = input("\nInserisci il nome dello studente da verificare: ")
            
            if stud.count(controllo) == True:
                print(f"lo studente {controllo} è presente.")
            else:
                print(f"lo studente {controllo} è assente.")
        
        case scelta if scelta == "stampa":
            print(stud)
            
        case _:
            print("\nNon sono riuscito ad interpretare la tua scelta.")
    
    if scelta == "":
        break 