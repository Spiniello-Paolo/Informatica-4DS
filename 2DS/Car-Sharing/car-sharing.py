print('''Benvenuto nel nostro servizio di Car Sharing digitale.
      1. Per visualizzare l'elenco delle auto e la loro disponibilità;
      2. Per aggiungere una nuova auto al garage;
      3. Per noleggiare un auto;
      4. Per restituire un auto;
      5. Per contare il numero di auto;
      6. Per ricevere informazioni su un auto specifica;
      7. Per mostrare tutte le auto di un brand;
      8. Per salvare le modifiche nel file;
      9. Per uscire dal programma.''')

brand = []
modello = []
cilindrata = []
disponibile = []

with open("cars.txt", 'r') as f:
    for i in f:
        i = i.replace("\n", "").split('/ ')
        
        brand.append(i[0].lower())
        modello.append(i[1].lower())
        cilindrata.append(int(i[2]))
        disponibile.append(i[3].lower())
        
        
def visElAuto(br, mod, disp):
    return f"{br}\n{mod}\n{disp}"

def aggAuto(br, mod, cil, disp):
    newAuto = input("\nInserisci una nuova auto nel formato 'Brand/ Modello/ Cilindrata/ Disponibilita': ")
    i = newAuto.split('/ ')
        
    br.append(i[0].lower())
    mod.append(i[1].lower())
    cil.append(int(i[2]))
    disp.append(i[3].lower())
    
    return f"Auto aggiunta all'inventario con successo"

def nolAuto(mod, disp, br):
    for i in range(len(disp)):
        if disp[i] == 'd':
            print(f"\nL'Auto {br[i]} {mod[i]} è disponibile")
    
    noleggia = input("\nRiporta il modello dell'auto che vuoi noleggiare: ").lower()
    if noleggia in mod:
        i = mod.index(noleggia)
        disp[i] = 'n'
        
        return f"\nL'auto {br[i]} {mod[i]} è stata noleggiata"
    else:
        return "\nIl modello non è presente nel nostro servizio di car sharing"
    
def resAuto(mod, disp, br):
    for i in range(len(disp)):
        if disp[i] == 'n':
            print(f"\nPuoi restituire l'Auto {br[i]} {mod[i]}")
    
    restituisci = input("\nRiporta il modello dell'auto che vuoi restituire: ").lower()
    if restituisci in mod:
        i = mod.index(restituisci)
        disp[i] = 'd'
    
        return f"\nL'auto {br[i]} {mod[i]} è stata restituita"
    else:
        return "\nIl modello non è presente nel nostro servizio di car sharing"

def countAuto(br):
    return f"\nLe auto presenti nel garage sono {len(br)}"

def infoAuto(mod):
    info = input("\nRiporta il modello dell'auto di cui vuoi visualizzare informazioni: ").lower()
    if info in mod:
        i = mod.index(info)
        
        return f"\nBrand: {brand[i]} Modello: {mod[i]} Cilindrata: {cilindrata[i]} Disponibilita: {disponibile[i]}"
    else:
        return "\nIl modello non è presente nel nostro servizio di car sharing"
    
def mostraBrand(br):
    brand = input("\nInserisci il brand i cui vuoi visualizzare tutte le auto: ")
    
    for j in range(len(br)):
        if brand == br[j]:
            print(f"\nModello: {modello[j]} Cilindrata: {cilindrata[j]} Disponibilita: {disponibile[j]}")  
    
    if brand not in br:
        return "\nIl brand non è presente nel nostro servizio di car sharing"
    else:
        return f"\nQueste sono le auto del Brand {brand}"
def salva(mod):
    with open("cars.txt", 'w') as f:
        for i in range(len(mod)):
            f.write(f"{brand[i]}/ {mod[i]}/ {cilindrata[i]}/ {disponibile[i]}\n")
        
        return "Modifiche salvate con successo"
    

flag = True

while flag:
    scelta = int(input("\nScegli un Opzione: "))
    
    match scelta:
        case 1:
            print(visElAuto(brand, modello, disponibile))
        
        case 2:
            print(aggAuto(brand, modello, cilindrata, disponibile))
            
        case 3:
            print(nolAuto(modello, disponibile, brand))
        
        case 4:
            print(resAuto(modello, disponibile, brand))
            
        case 5:
            print(countAuto(brand))
            
        case 6:
            print(infoAuto(modello))
            
        case 7:
            print(mostraBrand(brand))
            
        case 8:
            print(salva(modello))
            
        case 9:
            flag = False
            
        case _:
            print("\nInserisci una risposta valida.")