import java.sql.SQLOutput;
import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        System.out.println("=== SprintLog ===");
        System.out.print("오늘 공부한 내용: ");
        String title = scanner.nextLine();
        System.out.print("기록 종류(1 강의, 2 실습, 3 독서): ");
        int typeCode = Integer.parseInt(scanner.nextLine());
        System.out.print("학습 시간(분): ");
        int minutes = Integer.parseInt(scanner.nextLine());
        System.out.print("집중도(A, B, C): ");
        char focusGrade = scanner.nextLine().charAt(0);
        System.out.print("공개할까요?(true, false): ");
        boolean isPublic = Boolean.parseBoolean(scanner.nextLine());

        // 계산
        int hours = minutes / 60;
        int restMinutes = minutes % 60;

        // switch 괄호 안에는 정수, 문자열, enum 타입만 들어갈 수 있음 (실수 안됨!)
        Stirng typeName = switch (typeCode) {
            case 1 -> "강의";
            case 2 -> "실습";
            case 3 -> "독서";
            default -> "기타";
        };

        int remainingMinutes = dailyGoalMinutes - minutes;
        double achievementRate = (double) minutes / dailyGoalMinutes * 100;
        boolean goalAchieved = minutes >= dailyGoalMinutes;
        boolean deepFocusDay = goalAchieved && focusGrade == 'A';
        boolean needsReview = !goalAchieved || focusGrade == 'C';

        String studyLevel;
        if (minutes >= 120) {
            studyLevel = "집중 학습";
        } else if (minutes >= 60) {
            studyLevel = "충분한 학습";
        } else if (minutes >= 30) {
            studyLevel = "짧은 학습";
        } else {
            studyLevel = "맛보기 학습";
        }

        // 출력
        System.out.println();
        System.out.println("[오늘의 기록]");
        System.out.println("내용: " + title);
        System.out.println("종류 코드: " + typeCode);

        System.out.printf("학습 시간 : %d시간 %d분 (%s)\n", hours, restMinutes, studyLevel);
        System.out.println("집중도: " + focusGrade);
        if (isPublic) {
            if (focusGrade == 'A' && minutes >= 60) {
                System.out.println("공개 : 예 (추천 기록)");
            } else {
                System.out.println("공개 : 예");
            }
        } else {
            System.out.println("공개 : 아니요");
        }
        System.out.printf("목표 달성률: %.1f%%%n", achievementRate);
        if (goalAchieved) {
            System.out.println("목표 달성! 오늘 목표를 채웠어요.");
        } else {
            System.out.println("목표까지 남은 시간: " + remainingMinutes + "분");
        }
        if (focusGrade == 'C' || minutes < 30) {
            System.out.println("복습 추천: 내일 한 번 더 훑어보세요.");
        }
    }
}