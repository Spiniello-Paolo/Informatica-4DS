print("benvenuto nella calcolatrice del fattoriale e del semifattoriale")

f = 0

while True:
    num = int(input("inserisci un numero di cui fare il fattoriale: "))
    Flag = 1

    for i in range(1, num+1):
        Flag = Flag*num
        num -= 1
    
    print(Flag)

    num = int(input("\ninserisci il numero di cui vuoi fare il semifattoriale: "))
    Flag = 1

    while 1 < num:
        Flag = Flag*num
        num -= 2
    
    print(Flag)
    
    f = int(input("\nvuoi fare un altro fattoriale 1=continua, 2= fermati "))
    
    if f == 2:
        break
    
    