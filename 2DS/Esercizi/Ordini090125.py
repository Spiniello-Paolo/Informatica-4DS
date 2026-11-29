#GESTIONE ORDINI

def mostramenu():
    return ("""Scegli una azione:
    1. Calcola il totale di un ordine
    2. Calcola la spesa di un cliente
    3. Trova i clienti che hanno speso più di una soglia
    4. Aggiungi un nuovo ordine
    5. Esci
    
    : """)
    
nomi=[]
prodotti=[]
quanti=[]
prezzo=[]

def spezzaOrdine(ordini):
    for i in range(len(ordini)):
        a=ordini[i].replace(": ", ", ").split(", ")
        nomi.append(a[0].lower())
        prodotti.append(a[1].lower())
        quanti.append(int((a[2])))
        prezzo.append(float(a[3]))
        a=[]
        

#Lista comprendente i dati degli ordini
ordini = [
    "Marco Verdi: Laptop, 1, 1200.50",
    "Anna Rossi: Mouse, 2, 25.99",
    "Giulia Neri: Tastiera, 1, 75.49",
    "Luca Bianchi: Monitor, 2, 200.00",
    "Anna Rossi: Laptop, 1, 1200.50"
   ]

spezzaOrdine(ordini)

flag=True

while flag:
    spezzaOrdine(ordini)
    scelta = input(mostramenu())

    match scelta:
        case "1":
            ordine=input("Dimmi ordine in formato: Nome Cognome: Prodotto, quantità, prezzo: ")
            if ordine in ordini:
                indice=ordini.index(nome)
                spesa=float(quanti[indice])*prezzo[indice]
                print(round(spesa, 2))
            else:
                print("Non presente")
        case "2":
            nome=input("Come ti chiami?: ").lower()
            if nome in nomi:
                indice=nomi.index(nome)
                tot=0
                for i in range(len(ordini)):
                    if nome==nomi[i]:
                        spesa=float(quanti[i])*prezzo[i]
                        tot+=spesa
                print(round(tot, 2))
            else:
                print("Non presente")
        case "3":
            risultati=[]
            soglia=float(input("Dimmi la soglia: "))
            tot=0
            for i in range(len(ordini)):
                tot=0
                if nomi.count(nomi[i])>1:
                    for j in range(len(ordini)):
                        if nomi[i]==nomi[j]:
                            spesa=float(quanti[j])*prezzo[j]
                            tot+=spesa
                    
                if tot>soglia or float(quanti[i])*prezzo[i]>soglia:
                    if nomi[i] not in risultati:
                        risultati.append(nomi[i])
                        
            print(risultati)
            risultati=[]
        case "4":
            nome=input("Dimmi ordine in formato: Nome Cognome: Prodotto, quantità, prezzo: ")
            ordini.append(nome)
            nomi=[]
            prodotti=[]
            quanti=[]
            prezzo=[]
            spezzaOrdine(ordini)
        case "5":
            flag=False
        case _:
            print("\nHo detto una opzione, non una verdura! \n")