import tkinter as tk
import math

def cifra_cesare(testo, chiave):
    risultato = ""
    for char in testo:
        if char.isalpha():
            offset = 65 if char.isupper() else 97
            nuovo_char = chr((ord(char) - offset + chiave) % 26 + offset)
            risultato += nuovo_char
        else:
            risultato += char
    return risultato

def aggiorna_ruota(chiave):
    canvas.delete("all")
    angolo_offset = (2 * math.pi / 26) * chiave
    for i, lettera in enumerate("ABCDEFGHIJKLMNOPQRSTUVWXYZ"):
        angolo = (2 * math.pi / 26) * i + angolo_offset
        x = 200 + 150 * math.cos(angolo)
        y = 200 + 150 * math.sin(angolo)
        canvas.create_text(x, y, text=lettera, font=("Helvetica", 12))

def cifra_testo():
    try:
        testo = entry_testo.get()
        chiave = int(entry_chiave.get())
        testo_cifrato = cifra_cesare(testo, chiave)
        label_risultato.config(text=f"Testo cifrato: {testo_cifrato}")
        aggiorna_ruota(chiave)
    except ValueError:
        label_risultato.config(text="Errore: la chiave deve essere un numero intero.")

# Creazione della finestra principale
root = tk.Tk()
root.title("Cifrario di Cesare con Ruota Rotante")

# Creazione del canvas per disegnare la ruota
canvas = tk.Canvas(root, width=400, height=400)
canvas.pack(pady=20)

# Creazione dei widget
label_instructions = tk.Label(root, text="Inserisci il testo e la chiave per cifrare:")
label_instructions.pack(pady=10)

label_testo = tk.Label(root, text="Testo:")
label_testo.pack()
entry_testo = tk.Entry(root, width=50)
entry_testo.pack(pady=5)

label_chiave = tk.Label(root, text="Chiave (numero di posizioni):")
label_chiave.pack()
entry_chiave = tk.Entry(root, width=50)
entry_chiave.pack(pady=5)

button_cifra = tk.Button(root, text="Cifra", command=cifra_testo)
button_cifra.pack(pady=10)

label_risultato = tk.Label(root, text="Testo cifrato:")
label_risultato.pack(pady=5)

# Inizializzazione della ruota con chiave 0
aggiorna_ruota(0)

# Avvio dell'interfaccia grafica
root.mainloop()
