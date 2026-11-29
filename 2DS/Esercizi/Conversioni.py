cifre = "0123456789ABCDEF"

def daDa(base, num):
    ris = ""
    
    while num > 0:
        resto = num % base
        ris = cifre[resto] + ris
        num = num // base
    
    return ris


#da base N a base 10
def inDa(base, num):
    ris = 0
    
    for i in range(len(str(num))):
        ris += int(str(num)[i])*pow(base, len(str(num)) - i - 1)
        
    return ris

print('''1. Se vuoi fare la conversione di un numero base 10 in qualsiasi base;
2.Se vuoi fare la conversione di un numero in una base qualsiasi in base 10;
3. Esci dal programma. 
    ''')     

flag = True

while flag:
    scelta = int(input("Cosa vuoi fare: "))
    
    match scelta:
        case 1:
            ris = ""
            num = int(input("Quale numero vuoi convertire partendo dalla base 10: "))
            base = int(input("In quale base vuoi convertirlo: "))
            
            print(daDa(base, num))
        
        case 2:
            ris = 0
            
            num = int(input("Quale numero vuoi convertire in base 10: "))
            base = int(input("Qual' è la base di partenza: "))
            
            print(inDa(base, num))  
        
        case 3:
            flag = False
            
        case _:
            print("Non ho interpretato la tua scelta.")                  

print(ris)
