package com.xunmeng.pinduoduo.classification.i;

import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.classification.entity.BrandDiscountEntity;
import com.xunmeng.pinduoduo.classification.entity.BrandDiscountListEntity;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends Trackable<BrandDiscountListEntity> {
    private void b(PDDFragment pDDFragment, String str, int i, String str2) {
        if (this.t != 0) {
            NewEventTrackerUtils.with(pDDFragment).pageElSn(738861).appendSafely("opt_cate1_id", ((BrandDiscountListEntity) this.t).getOprCate1Id()).appendSafely("opt_cate1_idx", ((BrandDiscountListEntity) this.t).getOprCate1Idx()).appendSafely("opt_cate2_id", ((BrandDiscountListEntity) this.t).getOprCate2Id()).appendSafely("opt_cate2_idx", ((BrandDiscountListEntity) this.t).getOprCate2Idx()).appendSafely("opt_cate3_id", str).appendSafely("opt_cate3_idx", (Object) Integer.valueOf(i)).appendSafely("opt_cate3_name", str2).impr().track();
        }
    }

    private int c() {
        try {
            return Integer.parseInt(((BrandDiscountListEntity) this.t).getOprCate3Idx());
        } catch (Exception unused) {
            PLog.logE("BrandDiscountTrackable", "parseInt Error" + ((BrandDiscountListEntity) this.t).getOprCate3Idx(), "0");
            return 0;
        }
    }

    public void a(PDDFragment pDDFragment) {
        ArrayList<BrandDiscountEntity> children = ((BrandDiscountListEntity) this.t).getChildren();
        if (children != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(children); i++) {
                b(pDDFragment, com.pushsdk.a.d + ((BrandDiscountEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(children, i)).getBrandId(), (c() * 4) + i, null);
            }
        }
        b(pDDFragment, "2000001", (c() * 4) + 3, "to_see_more");
    }

    public c(BrandDiscountListEntity brandDiscountListEntity) {
        super(brandDiscountListEntity);
    }
}
