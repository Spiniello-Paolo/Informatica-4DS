express = []
standard = []
ingombranti = []

while True:
    pacco = int(input("\nInserisci la massa del pacco da smistare ('0' per terminare lo smistamento): "))
    if str(pacco) == "0":
        break
    
    match pacco:
        case _ if pacco < 2:
            express.append(input("Inserisci il tipo di pacco: "))
        
        case _ if 2 <= pacco <= 10:
            standard.append(input("Inserisci il tipo di pacco: "))
            
        case _ if pacco > 10:
            ingombranti.append(input("Inserisci il tipo di pacco: "))
            
print(f"I pacchi in cat. express sono {express}. I pacchi in cat. standard sono {standard}. I pacchi in cat. ingombranti sono {ingombranti}")