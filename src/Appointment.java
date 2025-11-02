/**
 * 预约类：存储患者预约信息，文档Part4要求
 * 关联患者信息、时间、医护人员（多态）
 */
public class Appointment {
    // 文档要求：患者信息（姓名、手机号）+ 时间 slot + 选中的医护人员
    private String patientName;
    private String patientMobile;
    private String timeSlot;
    private HealthProfessional selectedDoctor; // 多态：接收GP或其他子类对象

    // 文档要求：默认构造函数
    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "Unknown";
        this.timeSlot = "Unknown";
        this.selectedDoctor = new HealthProfessional();
    }

    // 文档要求：带参构造函数（初始化所有实例变量）
    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    // 文档要求：打印所有实例变量的方法
    public void printAppointmentDetails() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time Slot: " + timeSlot);
        System.out.println("Assigned Doctor Details:");
        selectedDoctor.printDetails(); // 多态：调用对应医护人员子类的printDetails
    }

    // Getter（取消预约需获取手机号，文档Part5要求）
    public String getPatientMobile() {
        return patientMobile;
    }
}