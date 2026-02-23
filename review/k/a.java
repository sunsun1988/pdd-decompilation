package com.xunmeng.pinduoduo.review.k;

import com.google.gson.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.review.entity.j;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends Trackable<j> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19884a;
    private int c;
    private String d;

    public void b(PDDFragment pDDFragment) {
        String str;
        if (com.android.efix.d.c(new Object[]{pDDFragment}, this, f19884a, false, 10954).f1422a || this.t == 0) {
            return;
        }
        if (((j) this.t).u instanceof l) {
            str = ((j) this.t).u.getAsString();
        } else {
            str = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.with(pDDFragment).pageElSn(3011009).appendSafely("idx", (Object) Integer.valueOf(this.c)).appendSafely("rec_goods_id", this.d).appendSafely("p_rec", str).impr().track();
    }

    public a(j jVar, String str, int i) {
        super(jVar);
        this.d = str;
        this.c = i;
    }
}
