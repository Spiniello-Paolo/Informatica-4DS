
import pandas as pd
import matplotlib.pyplot as plt

# Caricamento del dataset
df = pd.read_csv("shopping_behavior.csv")  # Legge il file CSV in un DataFrame

# ESERCIZIO 1: Quanti clienti ci sono per ogni Location?
def clienti_per_location(df):
    conteggio = df['Location'].value_counts()  # Conta il numero di occorrenze per ogni Location
    conteggio.plot(kind='bar', title='Clienti per Location')  # Grafico a barre
    plt.xlabel('Location') # assenga un lablel all'asse x
    plt.ylabel('Numero di clienti') # assenga un lablel all'asse y
    plt.show() # mostra il grafico
    return conteggio

# ESERCIZIO 2: Età media per ogni categoria di prodotto
def eta_media_per_categoria(df):
    media = df.groupby('Category')['Age'].mean()  # Calcola la media dell'età per ogni categoria
    media.plot(kind='barh', title='Età media per Categoria')  # Grafico a barre orizzontali
    plt.xlabel('Età media')
    plt.ylabel('Categoria')
    plt.show()
    return media

# ESERCIZIO 3: Media delle recensioni per Location
def media_rating_per_location(df):
    media = df.groupby('Location')['Review Rating'].mean()  # Media delle recensioni per Location
    media.plot(kind='bar', title='Media Review Rating per Location')
    plt.xlabel('Location')
    plt.ylabel('Review Rating Medio')
    plt.show()
    return media

# ESERCIZIO 4: Percentuale di clienti per Gender
def percentuale_gender(df):
    percentuali = df['Gender'].value_counts(normalize=True) * 100  # Calcola la percentuale
    print(percentuali)
    percentuali.plot(kind='pie', autopct='%1.1f%%', title='Distribuzione per Genere')
    plt.ylabel('')
    plt.show()
    return percentuali

# ESERCIZIO 5: Boxplot età per categoria
def boxplot_eta_categoria(df):
    df.boxplot(column='Age', by='Category', grid=False)  # Boxplot diviso per Category
    plt.title('Distribuzione età per Categoria')
    plt.suptitle('')  # Rimuove il titolo automatico di Pandas
    plt.xlabel('Categoria')
    plt.ylabel('Età')
    plt.show()

# ESERCIZIO 6: Quanti clienti hanno dato un Review Rating superiore a 4.0
def count_rating_alto(df):
    return len(df[df['Review Rating'] > 4.0])  # Filtra le righe con rating > 4.0 e le conta

# ESERCIZIO 7: Età media dei clienti di sesso femminile
def media_eta_femminile(df):
    return df[df['Gender'] == 'Female']['Age'].mean()  # Filtra per sesso femminile e calcola la media dell'età

# ESERCIZIO 8: Quante persone vivono in Texas
def count_vivono_in_texas(df):
    return len(df[df['Location'] == 'Texas'])  # Conta le righe con Location == 'Texas'

# ESERCIZIO 9: Istogramma distribuzione età
def istogramma_eta(df):
    df['Age'].plot(kind='hist', bins=15, color='skyblue', edgecolor='black')  # Istogramma età
    plt.title('Distribuzione età dei clienti')
    plt.xlabel('Età')
    plt.ylabel('Frequenza')
    plt.show()

# ESERCIZIO 10: Età media per chi ha dato Review < 3
def media_eta_review_bassa(df):
    return df[df['Review Rating'] < 3]['Age'].mean()  # Filtra per rating < 3 e calcola media età

# ===========================
# Richiami di esempio
# ===========================

# Visualizza clienti per location
clienti_per_location(df)

# Età media per categoria
eta_media_per_categoria(df)

# Media rating per location
media_rating_per_location(df)

# Percentuale per genere
percentuale_gender(df)

# Boxplot età per categoria
boxplot_eta_categoria(df)

# Numero di clienti con rating > 4.0
print("Review Rating > 4.0:", count_rating_alto(df))

# Età media femmine
print("Età media (F):", media_eta_femminile(df))

# Quanti vivono in Texas
print("Vivono in Texas:", count_vivono_in_texas(df))

# Istogramma età
istogramma_eta(df)

# Età media con rating < 3
print("Età media con rating < 3:", media_eta_review_bassa(df))