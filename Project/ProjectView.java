package Project;

import java.util.List;

public class ProjectView {
    public void showProjectList(List<Project> projects) {
        System.out.println("รายการโครงการ:");
        for (Project p : projects) {
            System.out.println("- " + p.getNameProject() + " (เป้าหมาย: " + p.getMainTarget() + ", Deadline: " + p.getDeadline() + ")");
        }
    }

    public void showProjectDetail(Project project) {
        System.out.println("รายละเอียดโครงการ:");
        System.out.println("ชื่อ: " + project.getNameProject());
        System.out.println("รหัส: " + project.getCodeProject());
        System.out.println("เป้าหมาย: " + project.getMainTarget());
        System.out.println("Deadline: " + project.getDeadline());
        System.out.println("ยอดปัจจุบัน: " + project.getNowTarget());
    }
}
