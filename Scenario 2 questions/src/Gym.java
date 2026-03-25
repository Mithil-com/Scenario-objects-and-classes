public class Gym {
    public static void main(String[] args) {
        AutomatedSystem myAutomatedSystem = new AutomatedSystem();
        myAutomatedSystem.membershiptype = "Beginner";
        myAutomatedSystem.daycheckintime = "11:30";
        myAutomatedSystem.membershipid = 12456;

        Treadmill myTreadmill = new Treadmill();
        myTreadmill.averagespeed = "12 m/s";
        myTreadmill.Caloriesburned = 1234;
        myTreadmill.distancerun = "1 Kilometer";
        myTreadmill.timespent = "2 hours";

    }
}
