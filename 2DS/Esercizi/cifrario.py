alfabeto = ["a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u",
           "v", "w", "x", "y", "z"]
parola = input("Inserisci la parola: ")
spostamento = int(input("Inserisci lo spostamento: "))
parola = parola.lower()
p = list(parola)


p_mod = ""
for i in range(len(p)):
   if p[i] == " ":
       p_mod += " "
   else:
       ind = alfabeto.index(p[i].lower())
       if ind >= 25 - spostamento:
           ind -= 26
       p_mod += alfabeto[ind + spostamento]
p_mod.lower()


print(p_mod)
