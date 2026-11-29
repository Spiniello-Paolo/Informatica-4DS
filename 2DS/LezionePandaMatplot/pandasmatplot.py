import pandas as pd
import matplotlib.pyplot as plt

#leggo il file CSV e lo assegno ad un dataframe
df = pd.read_csv("shopping_behavior.csv")

#creo un sotto dataframe con solo le righe che hanno il massimo dell'età e abitano in un certo luogo
def older_location(df):
    l = input("Inserisci la location: ")
    temp = df[df.Age == df.Age.max()]
    temp = temp[temp.Location == l]

    return temp

#creo un sotto dataframe con solo le righe che hanno il genere e la taglia scelta dall'utente
#calcolo la media delle recensioni dei prodotti del sotto dataframe
def media_rec(df):
    gender = input("Inserisci il genere: ")
    temp = df[df.Gender == gender]

    size = input("Inserisci la taglia: ")
    
    if size == "":
        size = "M"

    temp = temp[temp.Size == size]

    return f"La media delle recensioni dei prodotti comprati da {gender} di taglia {size} --> {temp["Review Rating"].mean()}"

#creo una lista di liste con la taglia più comune per ogni categoria
def most_common_size_per_category(df):
    ris = []
    group = df.groupby("Category")
    for name, group in group:
        most_common_size = group["Size"].mode()[0]
        ris.append([name, most_common_size])
    
    ris = pd.DataFrame(ris, columns=["Categoria", "Moda della taglia"])

    return ris

#call delle funzioni
print(media_rec(df))
print(older_location(df))
print(most_common_size_per_category(df))

#creo una figura con 10 righe e 3 colonne
plt.figure(figsize=(10, 3))

#instogramma appartenente alla prima colonna che mostra la distribuzione del genere
plt.subplot(131)
plt.hist(df.Gender, color = "blue")
plt.title("Gender")

#instogramma appartenente alla seconda colonna che mostra la distribuzione delle taglie
plt.subplot(132)
plt.hist(df.Size, color = "green")
plt.title("Size")

#instogramma appartenente alla terza colonna che mostra la distribuzione di acquisti nelle varie stagioni
plt.subplot(133)
plt.hist(df.Season, color = "orange")
plt.title("Season")

#salvo la figura in un file PDF
plt.savefig("shopping_behavior.pdf")

#mando a schermo la figura con i tre istogrammi
plt.show()