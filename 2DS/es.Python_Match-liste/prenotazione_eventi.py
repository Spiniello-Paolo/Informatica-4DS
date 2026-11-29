prenotazioni = [("standard", 3), ("vip", 5), ("ridotto", 6)]
totale = 0

for tipo_biglietto, quantita in prenotazioni:
    match tipo_biglietto:
        case "standard":
            costo = 15
    
        case "vip":
            costo = 50
        
        case "ridotto":
            costo = 10
        
        case _:
            print("Tipo di biglietto non individuato")
        
    costo_prenotazione = costo *quantita
    totale += costo_prenotazione
    print(f"costo prenotazione {tipo_biglietto}: {costo_prenotazione}€")
    
print(f"Il totale del prezzo delle prenotazioni è di: {totale}€")