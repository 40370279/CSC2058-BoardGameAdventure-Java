import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class gameTileTest {
    Player player1 = new Player("p1");
    Player player2 = new Player("p2");
    Player player3 = new Player("p3");
    Player player4 = new Player("p4");
    @Test
    public void testPlayer1() {
    
        gameTile tile = new gameTile(1, 1, "tile");
    
        tile.updatePlayerTile(1, true);
    
        assertEquals(true, tile.getPlayer(1));
    
    }

    @Test
    public void testPlayer2() {
        gameTile tile = new gameTile(1, 1, "tile");
    
        tile.updatePlayerTile(2, true);
    
        assertEquals(true, tile.getPlayer(2));
    }

    @Test
    public void testPlayer3() {
        gameTile tile = new gameTile(1, 1, "tile");
    
        tile.updatePlayerTile(3, true);
    
        assertEquals(true, tile.getPlayer(3));
    }

    @Test
    public void testPlayer4() {
        gameTile tile = new gameTile(1, 1, "tile");
    
        tile.updatePlayerTile(4, true);
    
        assertEquals(true, tile.getPlayer(4));
    }

    @Test
    public void testFalse() {
        gameTile tile = new gameTile(1, 1, "tile");

        tile.updatePlayerTile(1, false);
        tile.updatePlayerTile(2, false);
        tile.updatePlayerTile(3, false);
        tile.updatePlayerTile(4, false);

        assertEquals(false, tile.getPlayer(1));
        assertEquals(false, tile.getPlayer(2));
        assertEquals(false, tile.getPlayer(3));
        assertEquals(false, tile.getPlayer(4));
    }

    gameTile tile2 = new gameTile(2, 2, "tile2");

    @Test
    public void testGameTileInitialisationPropertyTile() {
        assertEquals(2, tile2.getID());
        assertEquals(2, tile2.getTier());
        assertEquals("tile2", tile2.getTileName());
        assertEquals(0, tile2.getOwner());
    }

    gameTile tile3 = new gameTile(3, 6, "tile3");

    @Test
    public void testGameTileInitialisationChanceTile() {
        assertEquals(3, tile3.getID());
        assertEquals(6, tile3.getTier());
        assertEquals("tile3", tile3.getTileName());
        assertEquals(-1, tile3.getOwner());
    }

    gameTile tile4 = new gameTile(4, 7, "tile4");

    @Test
    public void testGameTileInitialisationGoTile() {
        assertEquals(4, tile4.getID());
        assertEquals(7, tile4.getTier());
        assertEquals("tile4", tile4.getTileName());
        assertEquals(-1, tile4.getOwner());
    }
}
