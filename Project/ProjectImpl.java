package Project;

public class ProjectImpl implements Project {
    private int codeProject;
    private String nameProject;
    private int mainTarget;
    private int deadline;
    private int nowTarget = 0;

    public ProjectImpl(int codeProject, String nameProject, int mainTarget, int deadline) {
        this.codeProject = codeProject;
        this.nameProject = nameProject;
        this.mainTarget = mainTarget;
        this.deadline = deadline;
    }

    @Override
    public int getCodeProject() {
        return codeProject;
    }

    @Override
    public String getNameProject() {
        return nameProject;
    }

    @Override
    public int getMainTarget() {
        return mainTarget;
    }

    @Override
    public int getDeadline() {
        return deadline;
    }

    @Override
    public int getNowTarget() {
        return nowTarget;
    }

    public void setNowTarget(int nowTarget) {
        this.nowTarget = nowTarget;
    }
}
