import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        boolean b = true;
        Scanner sc = new Scanner(System.in);
        ArrayList<StudentInfo> students = new ArrayList<StudentInfo>();
        while(b){
            System.out.println("======欢迎来到学生成绩管理系统喵======");
            System.out.println("1添加学生（学号姓名成绩）");
            System.out.println("2查看所有学生");
            System.out.println("3按学号查找学生");
            System.out.println("4按学号删学生");
            System.out.println("5统计人数，平均分，最高分，最低分");
            System.out.println("6退出");
            System.out.println("==========学生成绩管理系统喵=========");
            System.out.print("输入你要操作的选项ID: ");
            switch(sc.nextInt()){
                case 1: addstudent(students); break;
                case 2: list(students);break;
                case 3: Search(students);break;
                case 4: delStudent(students);break;
                case 5: Statistical(students);break;
                case 6: b = false;break;
                default:
                    System.out.println("无效选择，请重新输入");
                    break;
            }
        }
    }
    public static void addstudent(ArrayList<StudentInfo> list){
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入学生的ID:");
        int id = sc.nextInt();
        System.out.print("请输入学生的名字;");
        String name = sc.next();
        System.out.print("请输入学生的成绩:");
        int score = sc.nextInt();

        StudentInfo stu = new StudentInfo();
        stu.setName(name);
        stu.setID(id);
        stu.setGrade(score);
        list.add(stu);
        System.out.println("录入成功！");
    }//录入学生
    public static void list(ArrayList<StudentInfo> list){
        if (list.isEmpty()) {
            System.out.println("暂无学生");
            return;
        }
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i).toString());
        }
        System.out.println("以上");
    }
    public static void Search(ArrayList<StudentInfo> list){
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入ID查找:");
        int id = sc.nextInt();
        for(int i=0;i<list.size();i++){
            if(list.get(i).getID() == id){
                System.out.println(list.get(i).toString());
                return;
            }
        }
        System.out.println("未找到该学号的学生");
    }
    public static void delStudent(ArrayList<StudentInfo> list){
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入要删除的学号：");
        int id = sc.nextInt();
        for(int i=0;i<list.size();i++){
            if(list.get(i).getID() == id){
                list.remove(i);
                System.out.println("删除成功");
                return;
            }
        }
        System.out.println("未找到该学号的学生");
    }
    public static void Statistical(ArrayList<StudentInfo> list){
        if (list.isEmpty()) {
            System.out.println("暂无学生，无法统计");
            return;
        }
        int grade = 0;
        int num = list.get(0).getGrade();
        int num2 = list.get(0).getGrade();
        for(int i=0;i<list.size();i++){
            grade += list.get(i).getGrade();
            if(list.get(i).getGrade() >num){
                num = list.get(i).getGrade();
            }//获取到最高分
            if(list.get(i).getGrade() <num2){
                num2 = list.get(i).getGrade();
            }
        }
        double average = (double) grade / list.size();
        System.out.println("人数：" + list.size());
        System.out.println("平均分：" + average);
        System.out.println("最高分：" + num);
        System.out.println("最低分：" + num2);
        return ;
    }

}