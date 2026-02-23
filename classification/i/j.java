package com.xunmeng.pinduoduo.classification.i;

import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.classification.entity.TitleHeaderEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends Trackable<TitleHeaderEntity> {
    public void a(PDDFragment pDDFragment, int i) {
        if (this.t == 0) {
            return;
        }
        EventTrackSafetyUtils.with(pDDFragment).pageElSn(6478368).appendSafely("opt_cate2_id", ((TitleHeaderEntity) this.t).getOptId()).appendSafely("opt_cate2_idx", (Object) Integer.valueOf(((TitleHeaderEntity) this.t).getTitlePos())).appendSafely("opt_cate1_idx", (Object) Integer.valueOf(i)).appendSafely("opt_cate1_id", ((TitleHeaderEntity) this.t).getMainOptId()).impr().track();
    }

    public j(TitleHeaderEntity titleHeaderEntity) {
        super(titleHeaderEntity);
    }
}
