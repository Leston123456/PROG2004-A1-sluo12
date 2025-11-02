/**
 * 基类：所有医护人员的抽象共性（ID、姓名、专业领域）
 */
public class HealthProfessional {
    // 1. 私有实例变量（封装，仅本类可直接访问）
    private int id;          // 医护人员ID
    private String name;     // 姓名
    private String specialization; // 专业领域

    // 2. 默认构造方法（无参数，初始化默认值）
    public HealthProfessional() {
        this.id = 0;
        this.name = "未知姓名";
        this.specialization = "通用健康";
    }

    // 3. 带参构造方法（创建对象时直接赋值）
    public HealthProfessional(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    // 4. 打印详细信息的方法
    public void printDetails() {
        System.out.println("医护人员ID: " + id);
        System.out.println("姓名: " + name);
        System.out.println("专业领域: " + specialization);
    }

    // 5. Getter和Setter方法（对外暴露变量的访问/修改权限）
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}