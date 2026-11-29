n1 = float(input("inserisci un numero: "))
n2 = float(input("inserisci un numero: "))
ris1 = 0
ris2 = 0
op = int(input("scegli quale operazione vuoi fare: 1=somma, 2=sottrazione, 3=moltiplicazione, 4=divisione, 5=elevazione al quadrato, 6=elevazione al cubo, 7=radice quadrata, 8=radice cubica: "))

while op > 8 or op < 1:
        op = int(input("devi scegliere una tra queste:1=somma, 2=sottrazione, 3=moltiplicazione, 4=divisione, 5=elevazione al quadrato, 6=elevazione al cubo, 7=radice quadrata, 8=radice cubica: "))
        
def operazione_somma(n1, n2, ris1):
    ris1 = n1+n2
    print("il risultato dell'operazione è uguale a ", ris1)

def operazione_sottrazione(n1, n2, ris1):
    ris1 = n1-n2
    print("il risultato dell'operazione è uguale a ", ris1)

def operazione_moltiplicazione(n1, n2, ris1):
    ris1 = n1*n2
    print("il risultato dell'operazione è uguale a ", ris1)

def operazione_divisione(n1, n2, ris1):
    if n1 == 0 and n2 == n1:
        print("il risultato è indeterminato")
    else:
        while n2 ==0:
            n2 = float(input("non puoi dividere un numero per 0, cambia numero "))
        ris1 = n1/n2
        print("il risultato dell'operazione è uguale a ", ris1)

def elevazione_al_quadrato(n1, n2, ris1, ris2):
    ris1 = pow(n1, 2)
    ris2 = pow(n2, 2)
    print("il risultato dell'elevazione di ", n1, " al quadrato è ", ris1)
    print("il risultato dell'elevazione di ", n2, " al quadrato è ", ris2)
    
def elevazione_al_cubo(n1, n2, ris1, ris2):
    ris1 = pow(n1, 3)
    ris2 = pow(n2, 3)
    print("il risultato dell'elevazione di ", n1, " al cubo è ", ris1)
    print("il risultato dell'elevazione di ", n2, " al cubo è ", ris2)

def radice_quadrata(n1, n2, ris1, ris2):
    ris1 = pow(n1, 1/2)
    ris2 = pow(n2, 1/2)
    print("il risultato della radice quadrata di ", n1, " è uguale a ", ris1)
    print("il risultato della radice quadrata di ", n2, " è uguale a ", ris2)

def radice_cubica(n1, n2, ris1, ris2):
    ris1 = pow(n1, 1/3)
    ris2 = pow(n2, 1/3)
    print("il risultato della radice cubica di ", n1, " è uguale a ", ris1)
    print("il risultato della radice cubica di ", n2, " è uguale a ", ris2)
 
if op == 1:
    print(operazione_somma(n1, n2, ris1))
elif op == 2:
    print(operazione_sottrazione(n1, n2, ris1))
elif op == 3:
    print(operazione_moltiplicazione(n1, n2, ris1))
elif op == 4:
    print(operazione_divisione(n1, n2, ris1))
elif op == 5:
    print(elevazione_al_quadrato(n1, n2, ris1, ris2))
elif op == 6:
    print(elevazione_al_cubo(n1, n2, ris1, ris2))
elif op == 7:
    print(radice_quadrata(n1, n2, ris1, ris2))
elif op == 8:
    print(radice_cubica(n1, n2, ris1, ris2))