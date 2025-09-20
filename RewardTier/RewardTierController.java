package RewardTier;

import java.util.List;

public class RewardTierController {
    private List<RewardTier> rewardTiers;

    public RewardTierController(List<RewardTier> rewardTiers) {
        this.rewardTiers = rewardTiers;
    }

    public List<RewardTier> getAllRewardTiers() {
        return rewardTiers;
    }

    public RewardTier getRewardTierByName(String name) {
        for (RewardTier r : rewardTiers) {
            if (r.getNameRewardTier().equals(name)) {
                return r;
            }
        }
        return null;
    }
    // สามารถเพิ่ม method สำหรับกรอง/ค้นหาเพิ่มเติมได้
}
