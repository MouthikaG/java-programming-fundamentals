public class CricketPlayer {
    private String name;
    private int age;
    private int totalRuns;
    private int totalBoundaries;
    private String teamName;

    public CricketPlayer(String name, int age, int totalRuns, int totalBoundaries, String teamName) {
        this.name = name;
        this.age = age;
        this.totalRuns = totalRuns;
        this.totalBoundaries = totalBoundaries;
        this.teamName = teamName;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public int getTotalBoundaries() {
        return totalBoundaries;
    }

    public String getTeamName() {
        return teamName;
    }

    @Override
    public String toString() {
        return "CricketPlayer [Name: " + name + ", Age: " + age + ", Total Runs: " + totalRuns + 
               ", Total Boundaries: " + totalBoundaries + ", Team: " + teamName + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;         }
        if (obj == null || getClass() != obj.getClass()) {
            return false; 
        }
        CricketPlayer other = (CricketPlayer) obj;
        return name.equals(other.name) && teamName.equals(other.teamName);  
    }

    public static void main(String[] args) {
        CricketPlayer player1 = new CricketPlayer("Virat Kohli", 32, 12000, 1200, "India");
        CricketPlayer player2 = new CricketPlayer("Virat Kohli", 32, 12000, 1200, "India");
        CricketPlayer player3 = new CricketPlayer("Rohit Sharma", 34, 9000, 1000, "India");

        System.out.println(player1.toString());  // Print player1 details
        System.out.println(player2.toString());  // Print player2 details

        // Checking equality
        System.out.println(player1.equals(player2));  // Should return true
        System.out.println(player1.equals(player3));  // Should return false
    }
}
