voti = [75, 92, 68, 45, 99, 70]
for voto in voti:
    match voto:
        case _ if 90 <= voto <= 100:
            print("Il giudizio è: eccellente")
    
        case _ if 70 <= voto <= 89:
            print("Il giudizio è: buono")
        
        case _ if 50 <= voto <= 69:
            print("Il giudizio è: sufficiente")
    
        case _ if voto < 50:
            print("il giudizio è: insufficiente")
    
        case _:
            print("Impossibile calcolare il tuo voto")