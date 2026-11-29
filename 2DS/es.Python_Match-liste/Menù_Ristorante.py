print("Benvenuto al ristorante")
ordinazioni = []
prezzo = 0

while True:
    piatto = input("\nInserisci il piatto da ordinare ('stop' per terminare l'ordine): ")
    if piatto.lower() == "stop":
        break
    
    match piatto:
        case "pizza":
            ordinazioni.append("pizza")
            prezzo +=8
        
        case "pasta":
            ordinazioni.append("pasta")
            prezzo +=10
            
        case "insalata":
            ordinazioni.append("insalata")
            prezzo +=6
            
        case _:
            print("Piatto non disponibile")
     
    
    print(f"Hai ordinato {ordinazioni}")
    print(f"Il prezzo finale è {prezzo}€")