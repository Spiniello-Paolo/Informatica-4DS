def visualElenc(nomi):
    for i in range(len(nomi)):
        print(f"\nInfo del prodotto {nomi[i]}: Categoria --> {cat[i]}. Peso --> {mass[i]}")
    
    return ""
        
def calcMass(mass):
    return f"\nLa massa degli oggetti contenuti nello zaino è di {sum(mass)} grammi."

def idPiuMenPes(mass):
    mx = max(mass)
    mn = min(mass)
    imx = mass.index(mx)
    imn = mass.index(mn)
    return f"\nL'oggetto più pesante è {nomi[imx]}, quello meno pesante è {nomi[imn]}."
    
def add(nomi, cat, mass):
    aggiunta = input("\nInserisci i dati dell'oggetto da aggiungere in formato nome/categoria/peso: ")
    
    temp = aggiunta.replace("\n", "").split("/")
    
    nomi.append(temp[0])
    cat.append(temp[1])
    mass.append(int(temp[2]))
    
    temp = []
    
    return "\nL'oggetto è stato messo nello zaino."

def delete(nomi, cat, mass):
    rim = input("\nInserisci il nome dell'oggetto che vuoi rimuovere: ")
    
    
    ind = nomi.index(rim)
    
    nomi.remove(nomi[ind])
    cat.remove(cat[ind])
    mass.remove(mass[ind])
    
    return "L'oggetto è stato tolto dallo zaino."
    
def aggMenu(nomi):
    with open("zaino.txt", 'w', encoding="utf-8") as f:
        for i in range(len(nomi)):
            f.write(f"{nomi[i]}/{cat[i]}/{mass[i]}/{valori[i]}\n")
            
    return "\nIl file è stato salvato."

def aggiungiVal(nomi, valori):
    for i in range(len(nomi)):
        tempVal = int(input(f"Inserisci un valore per {nomi[i]}: "))
        valori.append(tempVal)
    
    return "Hai aggiunto i valori senza problemi."

def calcVal(valori):
    return f"\nIl valore degli oggetti contenuti nello zaino è di {sum(valori)}€."
        
nomi = []
cat = []
mass = []
valori = []

with open("zaino.txt", 'r', encoding="utf-8") as f:
    for el in f:
        temp = el.replace("\n", "").split("/")
        nomi.append(temp[0].lower())
        cat.append(temp[1].lower())
        mass.append(int(temp[2]))
        temp = []


    flag = True

    while flag:
        print('''\nBenvenuto nella gestione del tuo zaino:
    1. Visualizza il contenuto dello zaino;
    2. Visualizza la massa totale degli oggetti nella cartella;
    3. Visualizza l'oggetto più e meno pesante;
    4. Aggiungi un oggetto allo zaino;
    5. Rimuovi un oggetto dallo zaino;
    6. Aggiungi i valori agli oggetti;
    7. Visualizza la somma dei valori;
    8. Salva il file;
    9. Esci dal programma.
    ''')
        
        scelta = int(input("Scegli una delle opzioni: "))
        
        match scelta:
            case 1:
                print(visualElenc(nomi))
                
            case 2:
                print(calcMass(mass))
            
            case 3:
                print(idPiuMenPes(mass))
                
            case 4:
                print(add(nomi, cat, mass))
            
            case 5:
                print(delete(nomi, cat, mass))
                
            case 6:
                print(aggiungiVal(nomi, valori))
                
            case 7:
                print(calcVal(valori))
                
            case 8:
                print(aggMenu(nomi))
                
            case 9:
                flag = False
            
            case _:
                print("\nNon ho interpretato la tua scelta.")