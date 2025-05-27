package it.polito.extgol;

public class Link {
    Cell []c=new Cell[2];
    Boolean transorm;
    public Cell[] getC() {
        return c;
    }
    public Link(Cell c1,Cell c2){
        c[0]=c2;
        c[1]=c1;
    }
    @Override 
    public boolean equals(Object l){
        Link m=(Link)l;
        Cell[] c=m.getC();
        if(this.c[0].getCoordinates().equals(c[0].getCoordinates())&&
            this.c[1].getCoordinates().equals(c[1].getCoordinates())||
            this.c[1].getCoordinates().equals(c[0].getCoordinates())&&
            this.c[0].getCoordinates().equals(c[1].getCoordinates())){
                return true;
        }else{
            return false;
        }
    }
}
