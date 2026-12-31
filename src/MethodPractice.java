public class MethodPractice {
    public static void main(String[] args) {
        System.out.println("[1] 실행 순서");
        System.out.println("A");
        printBreak();
        System.out.println("C");

        System.out.println("[2] 값을 넘기기");
        printPlan("Java", 3);
        printPlan("Git", 1);

        System.out.println("[3] 값을 돌려받기");
        int focus = toMinutes(4);
        System.out.println("집중 시간: " + focus + "분");
        toMinutes(100);
        System.out.println("두 배: " + toMinutes(4) * 2 + "분");
    }

    public static void printBreak() {
        System.out.println("B - 5분 쉬기");
    }

    public static void printPlan(String subject, int count) {
        System.out.println(subject + " 뽀모도로 " + count + "번");
    }

    public static int toMinutes(int count) {
        return count * 25;
    }
}
