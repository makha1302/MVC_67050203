package Pledge;

import java.util.List;

public class PledgeView {
    public void showPledgeList(List<Pledge> pledges) {
        System.out.println("รายการการสนับสนุน:");
        for (Pledge p : pledges) {
            System.out.println("- ผู้ใช้: " + p.getUser() + " | โครงการ: " + p.getProject().getNameProject() + " | จำนวนเงิน: " + p.getAmount());
        }
    }

    public void showPledgeDetail(Pledge pledge) {
        System.out.println("รายละเอียดการสนับสนุน:");
        System.out.println("ผู้ใช้: " + pledge.getUser());
        System.out.println("โครงการ: " + pledge.getProject().getNameProject());
        System.out.println("เวลา: " + pledge.getDateTime());
        System.out.println("จำนวนเงิน: " + pledge.getAmount());
        if (pledge.getRewardTier() != null) {
            System.out.println("รางวัลที่เลือก: " + pledge.getRewardTier().getNameRewardTier());
        } else {
            System.out.println("รางวัลที่เลือก: ไม่มี");
        }
    }
}
