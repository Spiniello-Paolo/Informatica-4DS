prodotti = [("telefono", 7, 400), ("orologio", 2, 150), ("tastiera", 0, 50)]
val_tot = 0

for prodotto, quantita_disponibile, prezzo_unitario in prodotti:
    match quantita_disponibile:
        case _ if quantita_disponibile > 3:
            disponibilita = "Disponibile"
            
        case _ if 1 <= quantita_disponibile <= 3:
            disponibilita = "Disponibiltà limitata"
            
        case _ if quantita_disponibile == 0:
            disponibilita = "Esaurito"
            
        case _:
            print("Disponibilità non identificata")
            
    val_prodotti = quantita_disponibile * prezzo_unitario
    val_tot += val_prodotti
    print(f"Stato del prodotto '{prodotto}': {disponibilita}")

print(f"Il valore dell'inventario è di {val_tot}€")