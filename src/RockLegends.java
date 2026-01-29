public class RockLegends {
    public static void main(String[] args){
        GameCharacter player1 = new GameCharacterEdge();
        GameCharacter player2 = new GameCharacterPage();
        player1.playGuitar();
        player2.playGuitar();
        player1.playSolo();
        player2.playSolo();
    }
}
