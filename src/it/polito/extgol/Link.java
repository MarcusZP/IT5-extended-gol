package it.polito.extgol;

public class Link {
    Cell []c=new Cell[2];
    public Cell[] getC() {
        return c;
    }
    Link(Cell c1,Cell c2){
        /*if(c1.getX()<c2.getX()){
            c[0]=c1;
            c[1]=c2;
        }else if(c1.getX()>c2.getX()){
            c[0]=c2;
            c[1]=c1;
        }else{
            if(c1.getY()<c2.getY()){
                c[0]=c1;
                c[1]=c2;
            }else if(c1.getY()>c2.getY()){
                c[0]=c2;
                c[1]=c1;

            }else{
                c[0]=c2;
                c[1]=c1;
            }
        }*/
        c[0]=c2;
        c[1]=c1;
    }
    
}
