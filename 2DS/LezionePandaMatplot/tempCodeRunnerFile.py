def num_clienti_rec_magg4(df):
    ris = 0
    temp = df[df["Size"] > 4]

    return len(temp)