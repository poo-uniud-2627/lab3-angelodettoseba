package griglia;

import java.util.Iterator;

public class IteratoreGriglia<T> implements Iterator<T> {
    private final Griglia<T> griglia;
    private int riga=0; //la prossima casella piena
    private int colonna=0;

    public IteratoreGriglia(Griglia<T> griglia){

    }

    @Override
    public boolean hasNext() {
        // TODO Auto-generated method stub
        return false;
    }
    
    @Override
    public T next() {
        // TODO Auto-generated method stub
        return null;
    }

}
