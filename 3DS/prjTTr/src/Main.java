import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("====== BENVENUTO NEL SIMULATORE RETE TRASPORTI TRENTINO 3.0 (STATEFUL) ======");
        ReteTrasporti rete = new ReteTrasporti();
        System.out.println("Rete territoriale caricata con successo.");
        
        CartaAScalare cartaPasseggero = new CartaAScalare(false, "Utente Trentino", 20.0);
        LocalDateTime orologio = LocalDateTime.of(2026, 3, 14, 8, 0);
        
        // --- LOOP PRINCIPALE DI STATO GEOGRAFICO UTENTE ---
        // Punto di partenza geografico richiesto
        Fermata posizioneCorrente = new Fermata(3, "Mattarello Piazza");
        
        boolean uscita = false;
        
        while (!uscita) {
            System.out.println("\n#######################################################");
            System.out.println("ORARIO: " + orologio.getHour() + ":" + String.format("%02d", orologio.getMinute()));
            System.out.println("SEI ATTUALMENTE A: >>> [" + posizioneCorrente.getNome() + "] <<<");
            System.out.println("SALDO CARTA: " + arrotonda(cartaPasseggero.getSaldo()) + " euro | SCONTI: " + arrotonda(cartaPasseggero.getAccumuloSconti()) + " euro");
            System.out.println("#######################################################");
            
            // Cerchiamo nella rete solo gli autobus e i treni in transito in questa stazione vera!
            List<Linea> lineeDisponibili = rete.getLineePassanti(posizioneCorrente.getNome());
            
            System.out.println("Opzioni disponibili a questa fermata:");
            int opt = 1;
            for (Linea l : lineeDisponibili) {
                String tipo = "Mezzo";
                if (l instanceof LineaUrbana) tipo = "[Bus Urbano]";
                if (l instanceof Funivia) tipo = "[Funivia]";
                if (l instanceof LineaFerroviaria) tipo = "[Treno]";
                else if (l instanceof LineaExtraUrbana) tipo = "[Pullman Extraurbano]";
                
                Fermata ultima = l.getFermate()[l.getFermate().length - 1];
                System.out.println(opt + ") Sali a bordo di " + tipo + " " + l.getNomeLinea() + " (Destinazione: " + ultima.getNome() + ")");
                opt++;
            }
            int waitOpt = opt;
            System.out.println(waitOpt + ") Attendi 10 minuti fermo sul posto");
            int chargeOpt = opt + 1;
            System.out.println(chargeOpt + ") Usa la macchinetta erogatrice per ricaricare la carta");
            System.out.println("0) Esci e torna a casa a piedi");
            System.out.print("\nIl tuo comando > ");
            
            int scelta = scanner.nextInt();
            
            if (scelta == 0) {
                uscita = true;
                System.out.println("A piedi va sempre bene. Alla prossima!");
            } else if (scelta == waitOpt) {
                orologio = orologio.plusMinutes(10);
                System.out.println("...Hai aspettato 10 minuti (Hai letto qualche notizia sul cellulare)...");
            } else if (scelta == chargeOpt) {
                System.out.print("Inserisci importo di biglietto da infilare nella macchina macchinetta: ");
                double importo = scanner.nextDouble();
                if (cartaPasseggero.ricarica(importo)) {
                    System.out.println("Ricarica eseguita e BONUS convertito! Nuovo saldo reale: " + arrotonda(cartaPasseggero.getSaldo()) + " euro");
                } else {
                    System.out.println("Importo non corretto (Devono essere biglietti interi multipli di 5 euro).");
                }
            } else if (scelta > 0 && scelta <= lineeDisponibili.size()) {
                // --- PROCESSO DI SALITA A BORDO (CHECK-IN) ---
                Linea lineaScelta = lineeDisponibili.get(scelta - 1);
                
                System.out.print("Quanti passeggeri stanno coprendo questa validazione con la stessa carta (1-6)? ");
                int passeggeri = scanner.nextInt();
                
                double saldoPrima = cartaPasseggero.getSaldo();
                cartaPasseggero.setNumeroPasseggeri(passeggeri);
                
                Fermata[] fermate = lineaScelta.getFermate();
                int currentIdx = -1;
                for (int i = 0; i < fermate.length; i++) {
                    if (fermate[i].getNome().equalsIgnoreCase(posizioneCorrente.getNome())) {
                        currentIdx = i;
                        break;
                    }
                }
                
                int direction = 1;
                
                if (fermate.length > 1) {
                    if (currentIdx == 0) {
                        direction = 1;
                    } else if (currentIdx == fermate.length - 1) {
                        direction = -1;
                    } else {
                        System.out.println("In che direzione vuoi viaggiare?");
                        System.out.println("1) Verso " + fermate[fermate.length - 1].getNome());
                        System.out.println("2) Verso " + fermate[0].getNome());
                        System.out.print("> ");
                        int dirInput = scanner.nextInt();
                        if (dirInput == 2) {
                            direction = -1;
                        } else {
                            direction = 1;
                        }
                    }
                }
                
                // Polymorphic Boarding Check
                Fermata fermataSalita = fermate[currentIdx];
                boolean salitaRiuscita = false;
                
                if (lineaScelta instanceof LineaUrbana) {
                    ((LineaUrbana) lineaScelta).salitaPasseggero(cartaPasseggero, orologio);
                    if (cartaPasseggero.getSaldo() < saldoPrima || (cartaPasseggero.getSaldo() == saldoPrima && saldoPrima >= 0.90)) {
                        salitaRiuscita = true;
                        System.out.println("\n[BIP URBANO] Accesso Consentito. Costo: " + arrotonda(saldoPrima - cartaPasseggero.getSaldo()) + " euro");
                    }
                } else if (lineaScelta instanceof Funivia) {
                    ((Funivia) lineaScelta).salitaPasseggero(cartaPasseggero, orologio);
                    if (cartaPasseggero.getSaldo() < saldoPrima || (cartaPasseggero.getSaldo() == saldoPrima && saldoPrima >= 0.90)) {
                        salitaRiuscita = true;
                        System.out.println("\n[BIP FUNIVIA] Accesso Consentito. Costo: " + arrotonda(saldoPrima - cartaPasseggero.getSaldo()) + " euro");
                    }
                } else if (lineaScelta instanceof LineaExtraUrbana) {
                    ((LineaExtraUrbana) lineaScelta).salitaPasseggero(cartaPasseggero, fermataSalita.getId());
                    if (cartaPasseggero.getSaldo() < saldoPrima) {
                        salitaRiuscita = true;
                        System.out.println("\n[BIP EXTRA-URBANO/TRENO] Accesso Consentito. Trattenuta cautelativa max: " + arrotonda(saldoPrima - cartaPasseggero.getSaldo()) + " euro");
                    }
                }
                
                if (!salitaRiuscita) {
                    System.out.println("X ERRORE CHECK-IN: Saldo insufficiente o numero passeggeri errato X");
                } else {
                    // --- LOOP 'IN VIAGGIO' (Muoversi realmente lungo la tratta della linea) ---
                    System.out.println("==== SEI SALITO A BORDO ==== (Linea " + lineaScelta.getNomeLinea() + ")");
                    int idxViaggio = currentIdx;
                    boolean inViaggio = true;
                    
                    while (inViaggio) {
                        idxViaggio += direction;
                        
                        if (idxViaggio < 0 || idxViaggio >= fermate.length) {
                             break;
                        }
                        
                        orologio = orologio.plusMinutes(3); // Aggiunge 3 min di tratta
                        Fermata fermataArrivo = fermate[idxViaggio];
                        
                        System.out.println("\n--- IN VIAGGIO --- [Orologio di bordo: " + orologio.getHour() + ":" + String.format("%02d", orologio.getMinute()) + "]");
                        System.out.println("Stiamo giungendo alla fermata di: >>> " + fermataArrivo.getNome() + " <<<");
                        
                        if (idxViaggio == 0 || idxViaggio == fermate.length - 1) {
                            System.out.println("AUTISTA: << ATTENZIONE! Capolinea raggiunto. Nessuna estensione disponibile. Discesa passeggeri obbligatoria. >>");
                            inViaggio = false; // Forza uscita dal loop
                        } else {
                            System.out.print("Vuoi scendere e abbandonare il mezzo a questa fermata? (1 = Scendi Subito, 2 = Resta seduto e tira dritto): ");
                            int scendi = scanner.nextInt();
                            if (scendi != 1) {
                                continue;
                            } else {
                                inViaggio = false;
                            }
                        }
                        
                        // DISCESA (Check-Out)
                        double saldoPrimaDiscesa = cartaPasseggero.getSaldo();
                        
                        if (lineaScelta instanceof LineaUrbana) {
                            ((LineaUrbana) lineaScelta).discesaPasseggero(cartaPasseggero);
                        } else if (lineaScelta instanceof Funivia) {
                            ((Funivia) lineaScelta).discesaPasseggero(cartaPasseggero);
                        } else if (lineaScelta instanceof LineaExtraUrbana) {
                            ((LineaExtraUrbana) lineaScelta).discesaPasseggero(cartaPasseggero, fermataArrivo.getId());
                            double rimborso = cartaPasseggero.getSaldo() - saldoPrimaDiscesa;
                            System.out.println("[BIP CHECK-OUT] Distanza kilometrica calcolata in uscita. Rimborso riaccreditato: " + arrotonda(rimborso) + " euro");
                        }
                        
                        System.out.println("->-> Sei appena sceso dall'abitacolo.");
                        posizioneCorrente = fermataArrivo; // Magia! LA POSIZIONE GEOGRAFICA VERA DEL GIOCATORE SI AGGIORNA!
                    }
                }
            } else {
                System.out.println("Comando non riconosciuto in banchina.");
            }
        }
    }
    
    // Helper per arrotondamenti
    private static double arrotonda(double valore) {
        return Math.round(valore * 100.0) / 100.0;
    }
}
