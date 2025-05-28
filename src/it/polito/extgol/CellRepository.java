package it.polito.extgol;

public class CellRepository extends GenericExtGOLRepository<Cell,Long>{
    public CellRepository()  { super(Cell.class);  }
    
    public Cell load(long id){  
        return findById(id).orElseThrow();
    }
}
