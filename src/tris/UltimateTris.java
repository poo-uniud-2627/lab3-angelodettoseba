// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;   // vi servirà

/**
 * Una partita di Ultimate Tris: nove tris piccoli dentro un tris grande, 3 × 3.
 * Una casella si indica con quattro numeri da 0 a 2: rigaGrande e colonnaGrande dicono il tris
 * piccolo, riga e colonna la casella dentro il tris piccolo (dall'alto e da sinistra).
 *
 * Le regole:
 * 1. Comincia X; poi si gioca a turno. Si gioca in una casella vuota.
 * 2. La casella in cui si gioca manda l'altro nel tris piccolo nella stessa posizione: chi gioca
 *    nella casella (riga, colonna) di un tris piccolo manda l'avversario nel tris piccolo
 *    (riga, colonna) del tris grande. Alla prima mossa si gioca dove si vuole.
 * 3. Un tris piccolo lo vince chi ci fa tris per primo; da quel momento lì non si gioca più.
 *    Un tris piccolo pieno senza tris non lo vince nessuno.
 * 4. Se il tris piccolo dove si è mandati è già vinto o pieno, si gioca in qualunque tris piccolo
 *    non vinto e non pieno.
 * 5. Vince la partita chi vince tre tris piccoli in fila (riga, colonna o diagonale del tris gxxrande):
 *    lì la partita finisce, e non si gioca più.
 *    Se non resta nessuna mossa possibile e nessuno ha vinto, la partita finisce pari.
 */
public class UltimateTris {
    // scrivete qui i campi che vi servono: le caselle in una Griglia (un tris piccolo è una
    // Griglia<Segno>, il tris grande una Griglia<Griglia<Segno>>), di chi è il turno, dove si è mandati
    private final Griglia<Griglia<Segno>> griglia; 
    private final Griglia<Segno> wPiccolo; //vincitore tris piccolo
    private int riga;
    private int colonna;
    private Segno segno;
    private Segno w; //segno del vincitore

    /** Una partita nuova: tutte le caselle vuote, tocca a X, si gioca dove si vuole. */
    public UltimateTris() {
        // scrivete qui
        this.griglia = new Griglia<>(3, 3);
        this.wPiccolo = new Griglia<>(3, 3);
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                this.griglia.metti(r, c, new Griglia<>(3, 3));
            }
        }
        this.segno = Segno.X;
        this.riga = -1;
        this.colonna = -1;
        this.w = null;
    }

    /** Chi deve giocare adesso: X o O. */
    public Segno getTurno() {
        return segno;
    }

    private boolean valido(int n){
        return n >= 0 && n <= 2;
    }

    private boolean controllaIndici(int rigaG, int colonnaG, int riga, int colonna){
        return valido(rigaG) && valido(colonnaG) && valido(riga) && valido(colonna);
    }


    /** Il segno nella casella, o null se è vuota. Se uno dei numeri non è fra 0 e 2 lancia IllegalArgumentException. */
    public Segno get(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if(!controllaIndici(rigaGrande, colonnaGrande, riga, colonna)){
            throw new IllegalArgumentException();
        }
        return griglia.get(rigaGrande, colonnaGrande).get(riga, colonna);
    }

    /** Chi ha vinto il tris piccolo (rigaGrande, colonnaGrande), o null se non l'ha vinto nessuno. Se fuori, IllegalArgumentException. */
    public Segno getVincitore(int rigaGrande, int colonnaGrande) {
        if(!valido(colonnaGrande) || !valido(rigaGrande)){
            throw new IllegalArgumentException();
        }
        return wPiccolo.get(rigaGrande, colonnaGrande);

    }

    /** Chi ha vinto la partita, o null se non l'ha vinta nessuno (ancora, o perché è finita pari). */
    public Segno getVincitore() {
        return w; // scrivete qui
    }

    private boolean puoiGiocare(int rigaGrande, int colonnaGrande){
        return wPiccolo.isVuota(rigaGrande, colonnaGrande) && !griglia.get(rigaGrande, colonnaGrande).isPiena();
    }

    /** Vero se la partita è finita: qualcuno l'ha vinta, o non resta nessuna mossa possibile. */
    public boolean isFinita() {
        if(w != null){
            return true;
        }
        //ciclo for su riga grande
        for(int rg = 0; rg < 3; rg++){
            //ciclo su colonna grande
            for(int cg = 0; cg < 3; cg++){
                //se puoi ancora giocare
                if(puoiGiocare(rg, cg)){
                    Griglia<Segno> p = griglia.get(rg, cg);
                    for(int r = 0; r < 3; r++){
                        for(int c = 0; c < 3; c++){
                            if(p.isVuota(r, c)){
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /**
     * Vero se chi ha il turno può giocare in quella casella, secondo le regole: i numeri fra 0 e 2,
     * la partita non finita, la casella vuota, il tris piccolo non vinto, e quello dove si è mandati
     * (o uno qualunque non vinto e non pieno, se quello dove si è mandati è vinto o pieno).
     */
    public boolean isValida(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if(!controllaIndici(rigaGrande, colonnaGrande, riga, colonna)){
            return false;
        }
        if(w != null){
            return false;
        }
        if(!puoiGiocare(rigaGrande, colonnaGrande)){
            return false;
        }
        if(!griglia.get(rigaGrande, colonnaGrande).isVuota(riga,colonna)){
            return false;
        }
        if(this.riga != -1 && this.colonna != -1 && puoiGiocare(this.riga, this.colonna)){
            return rigaGrande == this.riga && colonnaGrande == this.colonna;
        }
        return true;
    }

    //controllo se esiste un vincitore del vincitore del tris piccolo
    private Segno vincintore(){
        Griglia<Segno> vicintore = new Griglia<>(3, 3);
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                Segno win = wPiccolo.get(r, c);
                if(win != null){
                    vicintore.metti(r, c, win);
                }
            }
        }
        return vicintore.tris(); 
    }


    /**
     * Mette il segno di chi ha il turno nella casella, e passa il turno all'altro.
     * Se la mossa non è valida (isValida è falso) lancia IllegalArgumentException, e la partita non cambia.
     */
    public void gioca(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        // scrivete qui
        if(!isValida(rigaGrande, colonnaGrande, riga, colonna)){
            throw new IllegalArgumentException();
        }
        Griglia<Segno> s = griglia.get(rigaGrande, colonnaGrande);
        s.metti(riga, colonna, segno);

        
        if(wPiccolo.isVuota(rigaGrande, colonnaGrande)){
            Segno tris = s.tris();
            if(tris != null){
                wPiccolo.metti(rigaGrande, colonnaGrande, tris);
                w = vincintore();
            }
        }
        this.riga = riga;
        this.colonna = colonna;
        this.segno = segno.altro();
    }
}
