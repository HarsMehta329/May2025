
class LoopEx6 {

    void ProcessData(int num) {
        for (int index = 2; index <= 50; index++) {
            if (num % index == 0) {
                break;
            }
            System.out.println(index);
        }
    }

    public static void main(String[] args) {
        LoopEx6 loopEx6 = new LoopEx6();
        loopEx6.ProcessData(7);
        System.err.println("End");
    }
}
