package RewardTier;

import java.util.List;

public class RewardTierView {
    public void showRewardTierList(List<RewardTier> rewardTiers) {
        System.out.println("รายการระดับรางวัล:");
        for (RewardTier r : rewardTiers) {
            System.out.println("- " + r.getNameRewardTier() + " (ขั้นต่ำ: " + r.getValueRewardTier() + ", คงเหลือ: " + r.getNowReward() + ")");
        }
    }

    public void showRewardTierDetail(RewardTier rewardTier) {
        System.out.println("รายละเอียดระดับรางวัล:");
        System.out.println("ชื่อ: " + rewardTier.getNameRewardTier());
        System.out.println("ขั้นต่ำ: " + rewardTier.getValueRewardTier());
        System.out.println("คงเหลือ: " + rewardTier.getNowReward());
    }
}
