import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)
        int totalMinutes = 0;       // 오늘 기록한 학습 시간 합계
        int recordCount = 0;        // 오늘 기록한 개수

        System.out.println("=== SprintLog ===");

        while (true) {
            System.out.println();
            System.out.println("1. 학습 기록 추가");
            System.out.println("2. 오늘 요약 보기");
            System.out.println("0. 종료");
            System.out.print("메뉴를 고르세요: ");
            String menu = scanner.nextLine();

            if (menu.equals("0")) {
                System.out.println("오늘도 수고했어요. 내일 또 만나요!");
                break;
            }

            switch (menu) {
                case "1" -> {
                    System.out.print("오늘 공부한 내용: ");
                    String title = scanner.nextLine();
                    System.out.print("기록 종류(1 강의, 2 실습, 3 독서): ");
                    int typeCode = Integer.parseInt(scanner.nextLine());
                    System.out.print("학습 시간(분): ");
                    int minutes = Integer.parseInt(scanner.nextLine());
                    if (minutes <=0) {
                        System.out.println("학습 시간은 1분 이상이어야 합니다. 메뉴로 돌아갑니다.");
                        continue;   // while 문에서는 continue는 증감식 동작이 아니라 반복문 처음으로 돌아갑니다.
                    }
                    String gradeInput;
                    do {
                        System.out.print("집중도(A, B, C): ");
                        gradeInput = sc.next();
                    } while (gradeInput.equals("A") && !gradeInput.equals("B") && !gradeInput.equals("C"));
                    char focusGrade = gradeInput.charAt(0);

                    System.out.print("공개할까요?(true, false): ");
                    boolean isPublic = Boolean.parseBoolean(scanner.nextLine());

                    // 계산
                    int hours = minutes / 60;
                    int restMinutes = minutes % 60;
                    String typeName = switch (typeCode) {
                        case 1 -> "강의";
                        case 2 -> "실습";
                        case 3 -> "독서";
                        default -> "기타";
                    };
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
                    totalMinutes += minutes;
                    recordCount++;

                    // 출력
                    System.out.println();
                    System.out.println("[기록 완료]");
                    System.out.println("내용: " + title);
                    System.out.println("종류: " + typeName);
                    System.out.println("학습 시간: " + hours + "시간 " + restMinutes + "분 (" + studyLevel + ")");
                    System.out.println("집중도: " + focusGrade);
                    if (isPublic) {
                        if (focusGrade == 'A' && minutes >= 60) {
                            System.out.println("공개: 예 (추천 기록)");
                        } else {
                            System.out.println("공개: 예");
                        }
                    } else {
                        System.out.println("공개: 아니오");
                    }
                    if (focusGrade == 'C' || minutes < 30) {
                        System.out.println("복습 추천: 내일 한 번 더 훑어보세요.");
                    }
                }
                case "2" -> {
                    if (recordCount == 0) {
                        System.out.println("아직 오늘 기록이 없습니다.");
                    } else {
                        double achievementRate = (double) totalMinutes / dailyGoalMinutes * 100;
                        System.out.println();
                        System.out.println("[오늘 요약]");
                        System.out.println("기록 수: " + recordCount + "개");
                        System.out.println("총 학습 시간: " + totalMinutes / 60 + "시간 " + totalMinutes % 60 + "분");
                        System.out.printf("목표 달성률: %.1f%%%n", achievementRate);
                        if (totalMinutes >= dailyGoalMinutes) {
                            System.out.println("목표 달성! 오늘 목표를 채웠어요.");
                        } else {
                            System.out.println("목표까지 남은 시간: " + (dailyGoalMinutes - totalMinutes) + "분");
                        }
                    }
                }
                default -> System.out.println("없는 메뉴입니다. 다시 골라 주세요.");
            }
        }
    }
}