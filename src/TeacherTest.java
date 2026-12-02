/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:39
 * @link: https://yuzhang.wang/
 */

public class TeacherTest
{
    public static void main(String[] args)
    {
        Teacher Teacher = new Teacher();
        Teacher.Name = "张三";
        Teacher.Age = 25;
        Teacher.Salary = 4000;
        System.out.println(Teacher.Age + "岁"
                           + "教师" + Teacher.Name + "的薪水为" + Teacher.Salary);
        System.out.println("加薪之后变化为:");
        Teacher.Payrise();
        System.out.println(Teacher.Age + "岁"
                           + "教师" + Teacher.Name + "的薪水为" + Teacher.Salary);
    }
}
