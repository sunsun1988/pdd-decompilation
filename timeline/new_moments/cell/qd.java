package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class qd extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.at> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24237a;
    private static final float g = ScreenUtil.getDisplayHeight() * 0.25f;
    private static final int h = ScreenUtil.dip2px(80.0f);
    private static final int l = ScreenUtil.dip2px(60.0f);
    private static final int m = ScreenUtil.dip2px(48.0f);
    private static final int n = ScreenUtil.dip2px(12.0f);
    private static final int o = ScreenUtil.dip2px(8.0f);
    private IconSVGView p;
    private TextView q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.at atVar) {
        boolean z;
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{atVar}, this, f24237a, false, 23881).f1422a) {
            return;
        }
        if (this.y != null && (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a)) {
            z = ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).aU();
        } else {
            z = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jY\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (!z) {
            z(false);
            return;
        }
        boolean z2 = atVar.f22322a;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jZ\u0005\u0007%s", "0", Boolean.valueOf(z2));
        this.p.setFontSize(h);
        View view = this.itemView;
        int i3 = (int) g;
        if (z2) {
            i = 0;
        } else {
            i = n;
        }
        view.setPadding(0, i3, 0, i);
        TextView textView = this.q;
        if (z2) {
            i2 = 8;
        }
        textView.setVisibility(i2);
        z(true);
    }

    public qd(View view) {
        super(view);
        this.p = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0909b1);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f09170e);
    }
}
