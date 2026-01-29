public class GameCharacter {
    protected GuitarBehaviour guitarBehaviour;
    protected SoloBehaviour soloBehaviour;

    public void playGuitar(){
        guitarBehaviour.playGuitar();
    }

    public void playSolo(){
        soloBehaviour.performSolo();
    }

    public void setGuitarBehaviour(GuitarBehaviour gb){
        this.guitarBehaviour = gb;
    }

    public void setSoloBehaviour(SoloBehaviour sb){
        this.soloBehaviour = sb;
    }
}
