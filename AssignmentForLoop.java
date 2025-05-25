
class AssignmentForLoop {

    void ProcessData(int startnum, int endnum) {
        int sum = 0;
        for (int i = startnum; i <= endnum; i++) {
            sum += i;
        }
        System.out.println("Sum of " + startnum + " To " + endnum + " is: " + sum);
    }

    public static void main(String[] args) {
        AssignmentForLoop assignmentforloop = new AssignmentForLoop();
        assignmentforloop.ProcessData(910, 920);
    }
}
