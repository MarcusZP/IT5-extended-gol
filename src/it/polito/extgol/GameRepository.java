package it.polito.extgol;

public class GameRepository  extends GenericExtGOLRepository<Game, Long> {
    public GameRepository()  { super(Game.class);  }

    public Game load(Long id){
        Game game = findById(id).orElseThrow(() -> new IllegalArgumentException("Game with ID " + id + " does not exist."));

        return game;
    }
}
