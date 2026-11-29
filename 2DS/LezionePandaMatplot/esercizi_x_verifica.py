import pandas as pd
import matplotlib.pyplot as plt

#leggo il file CSV e lo assegno ad un dataframe
df = pd.read_csv("shopping_behavior.csv")

def conta_clienti_location(df):
    ris = []
    temp  = df.groupby("Location")
    for name, group in temp:
        ris.append([name, len(group)])
    
    ris = pd.DataFrame(ris, columns=["Location", "Clienti"])

    plt.subplot(131)
    plt.bar(ris.Location, ris.Clienti, color = "blue")
    plt.title("Clienti per location")

def media_eta_per_categoria(df):
    ris = []
    temp  = df.groupby("Category")

    for name, group in temp:
        ris.append([name, group.Age.mean()])
    
    ris = pd.DataFrame(ris, columns=["Categoria", "Media Eta"])

    plt.subplot(132)
    plt.barh(ris.Categoria, ris["Media Eta"], color = "red")
    plt.title("Media eta per categoria")

def media_rec_per_loc(df):
    ris = []
    temp = df.groupby("Location")

    for name, group in temp:
        ris.append([name, group["Review Rating"].mean()])
    
    ris = pd.DataFrame(ris, columns =["Location", "MediaRecensioni"])

    plt.subplot(133)
    plt.bar(ris.Location, ris.MediaRecensioni, color = "orange")
    plt.title("Media recensioni per location")

def perc_genere(df):
    media_m = 0
    media_f = 0

    for i in range(len(df)):
        if df.Gender[i] == "Male":
            media_m += 1
        elif df.Gender[i] == "Female":
            media_f += 1
    
    plt.subplot(121)
    plt.pie([media_m, media_f], labels = [ "Maschi", "Femmine"], colors = ["blue", "pink"])
    plt.title("Distribuzione genere")
    
def distribuzione_eta_per_categoria(df):
    grouped = df.groupby("Category")
    i = 0
    n = grouped.ngroups
    plt.figure(figsize=(12, n))
    for name, group in grouped:
        i+= 1
        plt.subplot(1, n, i)
        plt.boxplot(group.Age)
        plt.title(name)
        plt.xlabel("Eta")
        plt.ylabel("Frequenza")
    
    plt.show()

def num_clienti_rec_magg4(df):
    temp = df[df["Review Rating"] > 4]

    return f"Il numero di clienti con un puneggio di recensione > 4 sono {len(temp)}"

def media_eta_clienti_femmine(df):
    temp = df[df["Gender"] == "Female"]
    media = temp["Age"].mean()

    return f"L'eta media delle clienti donne e {round(media, 2)}"

def clienti_in_texas(df):
    temp = df[df["Location"] == "Texas"]

    return f"I clienti provenienti dal Texas sono {len(temp)}"

def instogramma_eta_clienti(df):
    temp = df["Age"]
    
    plt.subplot(122)
    plt.hist(temp, color = "purple")
    plt.title("Distribuzione Eta dei clienti")

def mediaEta_recensione_min3(df):
    temp = df[df["Review Rating"] < 3]
    media = temp["Age"].mean()

    return f"L'eta media delle persone che hanno lasciato una recensione < 3 e {round(media, 2)}"

plt.figure(figsize=(10, 4))

conta_clienti_location(df)
media_eta_per_categoria(df)
media_rec_per_loc(df)

plt.show()

plt.figure(figsize=(10, 4))

perc_genere(df)
instogramma_eta_clienti(df)

plt.show()

print(distribuzione_eta_per_categoria(df))
print(num_clienti_rec_magg4(df))
print(media_eta_clienti_femmine(df))
print(clienti_in_texas(df))
print(mediaEta_recensione_min3(df))


