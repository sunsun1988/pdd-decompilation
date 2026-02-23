package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class x extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.ax> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24247a;
    private final View g;
    private final TextView h;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ax axVar) {
        com.xunmeng.pinduoduo.timeline.new_moments.c.b bVar;
        boolean z;
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{axVar}, this, f24247a, false, 23557).f1422a) {
            return;
        }
        String str = null;
        if (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.b) {
            bVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.b) this.x;
        } else {
            bVar = null;
        }
        if (bVar == null) {
            z(false);
        } else if (bVar.t() != 3) {
            z(false);
        } else {
            z(true);
            Moment moment = axVar.f22316a;
            if (moment != null) {
                str = moment.getBroadcastSn();
            }
            if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
                z = ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bW(str);
            } else {
                z = true;
            }
            View view = this.g;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            boolean z2 = bVar.as() != null;
            TextView textView = this.h;
            if (z2) {
                i2 = R.string.app_timeline_rec_history_no_new;
            } else {
                i2 = R.string.app_timeline_rec_history_all_over;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i2));
        }
    }

    public x(View view) {
        super(view);
        this.g = view.findViewById(R.id.pdd_res_0x7f091e28);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0919d7);
    }
}
