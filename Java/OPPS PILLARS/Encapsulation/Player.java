// Program: Player Name

public class Player {

    private String playerName;

    public void setPlayerName(String playerName) {

        this.playerName = playerName;
    }

    public String getPlayerName() {

        return playerName;
    }

    public static void main(String[] args) {

        Player p = new Player();

        p.setPlayerName("Virat");

        System.out.println(p.getPlayerName());
    }
}