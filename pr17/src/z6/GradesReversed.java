package z6;

import java.util.ArrayList;
import java.util.List;
public class GradesReversed {

    public static void main(String[] args) {
        String[] str = {"Вероника Чехова физика — Безупречно", "Анна Строкова математика — Потрясающе", "Иван Петров геометрия — Безупречно"};
        System.out.println(serializeGrades(str));
    }

    private static String gradeStringToInt(String grade) {
        switch (grade) {
            case "Безупречно": {
                return "5";
            }
            case "Потрясающе": {
                return "4";
            }
            case "Восхитительно": {
                return "3";
            }
            case "Прекрасно": {
                return "2";
            }
            default:
                return "1";
        }
    }

    public static String serializeGrades(String[] grades) {
        // реализуйте метод здесь
        StringBuilder sb = new StringBuilder();
        for(String item : grades){
            String[] data = item.replace(" — ", " ").split(" ");
            String name = data[0];
            String surname = data[1];
            String subject = data[2].toLowerCase();
            String grade = gradeStringToInt(data[3]);
            sb.append(String.join(";", name, surname, subject, grade, ""));
        }
        return sb.toString();
    }
}
