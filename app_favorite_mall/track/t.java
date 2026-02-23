package com.xunmeng.pinduoduo.app_favorite_mall.track;

import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t extends Trackable<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> {
    private final int d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Goods.TagEntity b(List list) {
        return (Goods.TagEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    public void a(PDDFragment pDDFragment) {
        if (pDDFragment != null && this.t != 0) {
            Goods.TagEntity tagEntity = (Goods.TagEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) this.t).m()).g(u.f7463a).h(v.f7464a).j(null);
            EventTrackSafetyUtils.with(pDDFragment).pageElSn(5836664).appendSafely("idx", (Object) Integer.valueOf(this.d)).appendSafely("rec_tag_type", (Object) ((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) this.t).o()).appendSafely("goods_id", ((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) this.t).j()).appendSafely("p_rec", (Object) ((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) this.t).i()).impr().track();
        }
    }

    public t(com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar, String str, int i) {
        super(cVar, str);
        this.d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean c(List list) {
        return !list.isEmpty();
    }
}
