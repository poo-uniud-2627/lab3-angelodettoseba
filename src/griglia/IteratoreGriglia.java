package griglia;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IteratoreGriglia<T> implements Iterator<T> {
    private final Griglia<T> griglia;
    private int riga=0; //la prossima casella piena
    private int colonna=0;

    public IteratoreGriglia(Griglia<T> griglia){
        this.griglia = griglia;
        prossimaCasella();
    }

    private void prossimaCasella(){
        while (riga < griglia.getRighe()) {
            while(colonna < griglia.getColonne()){
                //se casella ha un'elemento quindi è piena entra nell'if
                //altrimenti continua 
                if(!griglia.isVuota(riga, colonna)){
                    return ;
                }
                colonna++;
            }
            colonna = 0;
            riga++;
        }
    }



    @Override
    public boolean hasNext() {
        return riga < griglia.getRighe();
    }

    @Override
    public T next() {
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        T val = griglia.get(riga, colonna);
        colonna++;  
        prossimaCasella();
        return val;
    }

}
