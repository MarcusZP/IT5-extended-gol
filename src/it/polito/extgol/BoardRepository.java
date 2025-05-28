package it.polito.extgol;

public class BoardRepository extends GenericExtGOLRepository<Board, Long> {
    public BoardRepository() {
        super(Board.class);
    }

    public Board load(Long id) {
        return findById(id).orElseThrow(() -> new IllegalArgumentException("Board with ID " + id + " does not exist."));
    }
}
