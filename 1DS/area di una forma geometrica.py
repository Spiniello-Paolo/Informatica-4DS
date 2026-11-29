A = 0
i = 0

def cerchio():
    rad = float(input("inserisci la lunghezza del raggio "))
    piGreco = 3.141
    A = piGreco*(rad**2)
    
    return "L'area di un cerchio di raggio " + str(rad) + " è uguale a " + str(A)

def quadrato():
    l = float(input("inserisci la lunghezza dei lati del quadrato "))
    A = pow(l, 2)
    
    return "l'area di un quadrato di base " + str(l) + " è uguale a " + str(A)

def rettangolo():
    h = float(input("inserisci l'altezza del rettangolo "))
    b = float(input("inserisci la base del rettangolo "))
    A = b*h
    
    return "l'area di un rettangolo di base " + str(b) + " e, di altezza " + str(h) + " è uguale a " + str(A)

def triangolo():
    h = float(input("inserisci l'altezza del triangolo "))
    b = float(input("inserisci la base del triangolo "))
    A = (b*h)/2
    
    return "l'area di un triangolo di base " + str(b) + " e, di altezza " + str(h) + " è uguale a " + str(A)


while True:
    f = int(input("scegli la forma geometrica di cui vuoi calcolare l'area	1=cerchio	2=quadrato	3=rettangolo	4=triangolo: "))
    while f < 1 or f > 4:
        int(input("le forme sono soltato queste: 1=cerchio	2=quadrato	3=rettangolo	4=triangolo: "))
    
    if f == 1:
        print(cerchio())
    elif f == 2:
        print(quadrato())
    elif f == 3:
        print(rettangolo())
    elif f == 4:
        print(triangolo())
        
    i = int(input("vuoi calcolare un'altra area?	si=1	no=2 "))
    while i < 1 or i > 2:
        int(input("devi perforza selezionare uno di questi due	si=1	no=2 "))
    if i != 1:
        break   