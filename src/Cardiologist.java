/**
 * 子类：心脏病专家，继承HealthProfessional并添加特有属性（细分方向）
 */
public class Cardiologist extends HealthProfessional {
    // 子类特有变量：细分研究方向（如“冠心病”）
    private String specializedIn;

    // 1. 默认构造方法
    public Cardiologist() {
        super();
        this.specializedIn = "冠心病"; // 默认方向
    }

    // 2. 带参构造方法
    public Cardiologist(int id, String name, String specialization, String specializedIn) {
        super(id, name, specialization);
        this.specializedIn = specializedIn;
    }

    // 3. 重写父类printDetails方法
    @Override
    public void printDetails() {
        System.out.println("=== 医护类型：心脏病专家 ===");
        super.printDetails();
        System.out.println("细分方向: " + specializedIn);
        System.out.println("-------------------------");
    }

    // 4. Getter和Setter
    public String getSpecializedIn() {
        return specializedIn;
    }

    public void setSpecializedIn(String specializedIn) {
        this.specializedIn = specializedIn;
    }
}
