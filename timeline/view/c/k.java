package com.xunmeng.pinduoduo.timeline.view.c;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k extends com.xunmeng.pinduoduo.amui.popupwindow.a implements View.OnClickListener {
    private boolean F;
    private Context G;
    private a H;
    private TextView I;
    private TextView J;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    private void K() {
        if (this.F) {
            this.J.setTextColor(-2085340);
        } else {
            this.I.setTextColor(-2085340);
        }
    }

    public k(View view, boolean z, a aVar) {
        super(view, (int) R.layout.pdd_res_0x7f0c06b1);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.AdaptivePopupWindow");
        this.F = z;
        this.H = aVar;
        K();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        dismiss();
        if (id == R.id.pdd_res_0x7f090f9a) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.H).f(l.b);
            EventTrackSafetyUtils.with(this.G).pageElSn(3640193).click().track();
        } else if (id == R.id.pdd_res_0x7f090e50) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.H).f(m.b);
            EventTrackSafetyUtils.with(this.G).pageElSn(3640194).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.amui.popupwindow.a
    protected void x(View view) {
        this.G = view.getContext();
        this.I = (TextView) view.findViewById(R.id.pdd_res_0x7f091c01);
        this.J = (TextView) view.findViewById(R.id.pdd_res_0x7f091876);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.I, ImString.get(R.string.app_timeline_profile_page_filter_all));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.J, ImString.get(R.string.app_timeline_profile_page_filter_selected));
        view.findViewById(R.id.pdd_res_0x7f090f9a).setOnClickListener(this);
        view.findViewById(R.id.pdd_res_0x7f090e50).setOnClickListener(this);
    }
}
