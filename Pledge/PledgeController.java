package Pledge;

import java.util.List;

public class PledgeController {
    private List<Pledge> pledges;

    public PledgeController(List<Pledge> pledges) {
        this.pledges = pledges;
    }

    public List<Pledge> getAllPledges() {
        return pledges;
    }

    public Pledge getPledgeByUser(String user) {
        for (Pledge p : pledges) {
            if (p.getUser().equals(user)) {
                return p;
            }
        }
        return null;
    }
    // สามารถเพิ่ม method สำหรับค้นหา/กรองเพิ่มเติมได้
}
