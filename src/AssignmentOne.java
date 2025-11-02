import java.util.ArrayList;

/**
 * 主类：PROG2004 A1 任务入口，包含 Part3（医护人员对象创建）和 Part5（预约管理）的实现
 * 符合文档要求：使用Java语言、应用继承与多态、通过ArrayList管理预约
 */
public class AssignmentOne {
    // ------------------------------
    // Part5 核心静态方法：预约管理（创建、打印、取消）
    // ------------------------------
    /**
     * 创建预约并添加到ArrayList
     * 文档要求：需处理不同类型医护人员（多态），确保所有必要信息完整才创建
     * @param appointments 存储预约的集合
     * @param patientName 患者姓名（必要信息）
     * @param patientMobile 患者手机号（必要信息，用于取消预约）
     * @param timeSlot 预约时间（必要信息，如"08:00"）
     * @param selectedDoctor 选中的医护人员（多态：GP或其他类型）
     * @return true：创建成功；false：信息不完整，创建失败
     */
    public static boolean createAppointment(ArrayList<Appointment> appointments,
                                            String patientName,
                                            String patientMobile,
                                            String timeSlot,
                                            HealthProfessional selectedDoctor) {
        // 验证所有必要信息是否完整（文档隐含要求：避免无效预约）
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                selectedDoctor == null) {
            System.out.println("Error: Missing required appointment details! Appointment not created.");
            return false;
        }

        // 创建预约对象并添加到集合（多态体现：接收GP或其他医护人员子类对象）
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, selectedDoctor);
        appointments.add(newAppointment);
        System.out.println("Success: Appointment created for patient - " + patientName);
        return true;
    }

    /**
     * 打印所有现有预约
     * 文档要求：无预约时需提示；有预约时展示详情
     * @param appointments 存储预约的集合
     */
    public static void printExistingAppointments(ArrayList<Appointment> appointments) {
        System.out.println("\n=== Current Appointments List ===");
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments found.");
            return;
        }

        // 遍历集合，打印每个预约详情（调用Appointment类的打印方法）
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("--- Appointment " + (i + 1) + " ---");
            appointments.get(i).printAppointmentDetails();
        }
    }

    /**
     * 根据患者手机号取消预约
     * 文档要求：手机号未找到时需提示错误
     * @param appointments 存储预约的集合
     * @param patientMobile 患者手机号（取消依据）
     * @return true：取消成功；false：未找到对应预约，取消失败
     */
    public static boolean cancelBooking(ArrayList<Appointment> appointments, String patientMobile) {
        // 验证手机号是否有效
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Patient mobile number is required for cancellation!");
            return false;
        }

        // 遍历集合查找对应预约（通过手机号匹配）
        for (int i = 0; i < appointments.size(); i++) {
            Appointment currentAppt = appointments.get(i);
            if (currentAppt.getPatientMobile().equals(patientMobile)) {
                appointments.remove(i); // 移除预约
                System.out.println("Success: Appointment for mobile - " + patientMobile + " cancelled.");
                return true;
            }
        }

        // 未找到对应预约
        System.out.println("Error: Appointment for mobile - " + patientMobile + " not found!");
        return false;
    }

    // ------------------------------
    // 主方法：程序入口，按文档要求执行 Part3 和 Part5
    // ------------------------------
    public static void main(String[] args) {
        // Part 3 – Using classes and objects（文档强制注释要求）
        System.out.println("=====================================");
        System.out.println("Part 3: Health Professional Objects");
        System.out.println("=====================================");

        // 文档要求：创建3个GeneralPractitioner对象和2个其他医护人员对象（此处选Cardiologist）
        // 1. 创建3个全科医生（GeneralPractitioner）
        GeneralPractitioner gp1 = new GeneralPractitioner(1001, "Dr. Emma Watson", "Family Medicine", 15);
        GeneralPractitioner gp2 = new GeneralPractitioner(1002, "Dr. Liam Davis", "General Practice", 20);
        GeneralPractitioner gp3 = new GeneralPractitioner(1003, "Dr. Olivia Brown", "Primary Care", 15);

        // 2. 创建2个心脏病专家（Cardiologist，文档要求的“其他类型医护人员”）
        Cardiologist cardio1 = new Cardiologist(2001, "Dr. Noah Wilson", "Cardiology", "Coronary Heart Disease");
        Cardiologist cardio2 = new Cardiologist(2002, "Dr. Sophia Taylor", "Cardiology", "Heart Failure");

        // 文档要求：打印所有医护人员详情（调用子类重写的printDetails方法）
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        cardio1.printDetails();
        cardio2.printDetails();

        // 文档要求：添加分隔线
        System.out.println("------------------------------");

        // Part 5 – Collection of appointments（文档强制注释要求）
        System.out.println("=====================================");
        System.out.println("Part 5: Appointment Management");
        System.out.println("=====================================");

        // 1. 声明ArrayList存储Appointment对象（文档要求使用ArrayList）
        ArrayList<Appointment> appointmentList = new ArrayList<>();

        // 2. 文档要求：创建2个GP预约和2个其他医护人员预约
        // 2.1 创建2个GP预约（关联gp1、gp2）
        createAppointment(appointmentList, "Alice Smith", "0412345678", "09:00", gp1);
        createAppointment(appointmentList, "Bob Johnson", "0487654321", "11:30", gp2);

        // 2.2 创建2个心脏病专家预约（关联cardio1、cardio2）
        createAppointment(appointmentList, "Charlie Miller", "0423456789", "14:00", cardio1);
        createAppointment(appointmentList, "Diana Lee", "0498765432", "16:30", cardio2);

        // 3. 文档要求：打印现有预约
        printExistingAppointments(appointmentList);

        // 4. 文档要求：取消一个现有预约（示例：取消Alice的预约，手机号0412345678）
        System.out.println("\n--- Starting Cancellation ---");
        cancelBooking(appointmentList, "0412345678");

        // 5. 文档要求：再次打印预约，展示更新后的集合
        printExistingAppointments(appointmentList);

        // 文档要求：添加分隔线
        System.out.println("------------------------------");
    }
}