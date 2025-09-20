package Project;

import java.util.List;

public class ProjectController {
    private List<Project> projects;

    public ProjectController(List<Project> projects) {
        this.projects = projects;
    }

    public List<Project> getAllProjects() {
        return projects;
    }

    public Project getProjectByCode(int codeProject) {
        for (Project p : projects) {
            if (p.getCodeProject() == codeProject) {
                return p;
            }
        }
        return null;
    }

    // สามารถเพิ่ม method สำหรับค้นหา/กรอง/เรียงลำดับได้
}
