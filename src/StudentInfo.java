public class StudentInfo {
    private String name;//姓名
    private int ID;//学号
    private int grade;//成绩

    public void setName(String name) {
        this.name = name;
    }
    public void setID(int ID) {
        this.ID = ID;
    }
    public void setGrade(int grade) {
        this.grade = grade;
    }
    public int getID(){
        return this.ID;
    }
    public String getName(){
        return this.name;
    }
    public int getGrade(){
        return this.grade;
    }
    @Override
    public String toString() {
        return "学号:"+getID()+"，姓名:"+getName()+",成绩"+getGrade();
    }
}
