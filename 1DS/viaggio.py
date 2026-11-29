v = 130 #int(input("Quanto vai veloce? "))
dis = 1404 #int(input("Quanta distanza percorri? "))
cons = 17 #int(input("Quanto consuma la tua auto ogni 100km? "))
taxChange = 1.27 #float(input("Quanto è il tasso di scambio EUR --> STR? "))
przEUR = 1.9923 #float(input("Quanto costa il carburante al litro? "))
przSTR = przEUR*taxChange
przTot = 0
dur = 0
benz = cons*dis
cons = cons/100

print("La benzina necessaria per questo viaggio è di", benz, "L")

def durata(dur, dis, v):
    dur = dis/v
    return "La durata totale di questo viaggio è di", dur, "Km"

def prZtot(przTot, przSTR, benz):
    przTot = przSTR*benz
    return "Il prezzo totale di questo viaggio è di", przTot, "£"

print(durata(dur, dis, v))
print(prZtot(przTot, przSTR, benz))