/**
 * 子类：全科医生，继承HealthProfessional并添加特有属性（问诊时长）
 */
public class GeneralPractitioner extends HealthProfessional {
    // 子类特有变量：问诊时长（分钟）
    private int consultationDuration;

    // 1. 默认构造方法（调用父类默认构造，初始化子类变量）
    public GeneralPractitioner() {
        super(); // 必须先调用父类构造（super()写在第一行）
        this.consultationDuration = 15; // 默认15分钟
    }

    // 2. 带参构造方法（初始化父类+子类所有变量）
    public GeneralPractitioner(int id, String name, String specialization, int consultationDuration) {
        super(id, name, specialization); // 调用父类带参构造
        this.consultationDuration = consultationDuration;
    }

    // 3. 重写父类printDetails方法（添加子类特有信息）
    @Override
    public void printDetails() {
        System.out.println("=== 医护类型：全科医生 ===");
        super.printDetails(); // 复用父类打印逻辑
        System.out.println("问诊时长: " + consultationDuration + " 分钟");
        System.out.println("-------------------------");
    }

    // 4. Getter和Setter（子类特有变量）
    public int getConsultationDuration() {
        return consultationDuration;
    }

    public void setConsultationDuration(int consultationDuration) {
        this.consultationDuration = consultationDuration;
    }
}
