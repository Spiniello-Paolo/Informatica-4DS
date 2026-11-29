startSent = "Benveuto nella calcolatrice della media"
print(startSent)

medPes = 0
voti = [float(input("inserisci un voto: ")), float(input("inserisci un voto: ")), float(input("inserisci un voto: ")), float(input("inserisci un voto: ")), float(input("inserisci un voto: "))]
pesi = [float(input("inserisci il peso del primo voto: ")), float(input("inserisci il peso del secondo voto: ")), float(input("inserisci il peso del terzo voto: ")), float(input("inserisci il peso del quarto voto: ")), float(input("inserisci il peso del quinto voto: "))]
Nmax = voti[0]
nMin = voti[0]
somP = pesi[0] + pesi[1] + pesi[2] + pesi[3] + pesi[4]

def calc_medPes():
    medPes = ((voti[0]*pesi[0])+(voti[1]*pesi[1])+(voti[2]*pesi[2])+(voti[3]*pesi[3])+(voti[4]*pesi[4])) / somP
    return medPes

print(calc_medPes())

def v_max(Nmax):
    for numero in voti:
        if numero > Nmax:
            Nmax = numero
            
    return "il voto più alto è: " + str(Nmax)    
def v_min(nMin):
    for numero in voti:
        if numero < nMin:
            nMIn = numero
    
    return "il voto più basso è: " + str(nMin)

print(v_max(voti[0]))
print(v_min(voti[0]))