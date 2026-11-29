#Esercizi variabili

nome = "Paolo"
print(nome)

età = 14
print(età)

pi = 3.14159
print(pi)

lunghezza = 10
lunghezza = 15
print(lunghezza)

nome_completo = "Paolo Spiniello"
print(nome_completo)

età_futura = età + 10
print(età_futura)

cognome = "Spiniello"
anno_di_nascità = 2009
print(nome, cognome, anno_di_nascità)

nome = "Tiziana"
cognome = "Minucci"
anno_di_nascità = 1980
print(nome, cognome, anno_di_nascità)

anno_corrente = 2024
età_attuale = anno_corrente - anno_di_nascità
print(età_attuale)

####################################################################################

#Esercizi costanti

pi = 3.1415
r = 5
circonferenza = pi*r*2
print("La circonferenza del cerchio è:", circonferenza)

g = 9.81
massa = 10
peso = 10*9.81
print("il peso di un oggetto di massa 10kg sulla terra è:", peso)

eur_doll = 1.1111111111111111
eur = 100
doll = eur*eur_doll
print(eur, "euro equivalgono a:", doll, "dollari")

vel_luce = 300000
dist = 1000000
tempo = dist/vel_luce
print("la luce per percorrere", dist, "km impiega", tempo, "secondi")

d = 365
dxweek = 7
weekxyr = int(d/dxweek)
print("in 365 giorni ci sono:", weekxyr, "settimane")

min_in_h = 60
Min = 720
h = Min/min_in_h
print("in 720 secondi ci sono", h, "ore")

y5r = d*5
print("in 5 anni non bisestili ci sono:", y5r, "giorni")

##############################################################################################

#tipi di dati

numint = 42
print(type(numint))

numfloat = 589.29
print(type(numfloat))

text = "Hello World"
print(type(text))

boolean = True
print(type(boolean))

num = [1, 2, 3, 4, 5]
print(type(num))

misti = [42, 3.14, "testo", True]
print(type(misti))

giornisett = ("lun", "mar", "mer", "gio", "ven", "sab", "dom")
print(type(giornisett))

inf_pers = {"nome": "Paolo", "cognome": "Spiniello", "età": "14", "città": "Rovereto"}
print(type(inf_pers))

#########################################################################################################
