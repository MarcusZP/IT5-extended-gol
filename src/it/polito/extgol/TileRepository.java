package it.polito.extgol;

public class TileRepository extends GenericExtGOLRepository<Tile, Long> {

    /**
     * Constructs a TileRepository for managing Tile entities.
     */
    public TileRepository() {
        super(Tile.class);
    }
}
