package com.xunmeng.pinduoduo.timeline.view.c;

import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n extends com.xunmeng.pinduoduo.amui.popupwindow.a {
    private LinearLayout E;
    private TextView F;
    private TextView G;
    private FlexibleIconView H;

    public n(View view, Moment moment, int i) {
        super(view, (int) R.layout.pdd_res_0x7f0c06ba);
        int i2;
        int color;
        String a2;
        float f;
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.AdaptivePopupWindow");
        LinearLayout linearLayout = this.E;
        if (1 == i) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        TextView textView = this.G;
        if (1 == i) {
            color = ContextCompat.getColor(view.getContext(), R.color.pdd_res_0x7f06021b);
        } else {
            color = ContextCompat.getColor(view.getContext(), R.color.pdd_res_0x7f060086);
        }
        textView.setTextColor(color);
        long timestamp = moment.getTimestamp();
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getMallUpdateInfo()).h(o.f25014a).j(-1L));
        int dip2px = ScreenUtil.dip2px(12.0f);
        if (2 == i) {
            int dip2px2 = ScreenUtil.dip2px(8.0f);
            this.b.setPadding(dip2px, dip2px2, dip2px, dip2px2);
            a2 = com.xunmeng.pinduoduo.social.topic.b.a.a(c, com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
        } else {
            this.b.setPadding(dip2px, ScreenUtil.dip2px(5.0f), dip2px, ScreenUtil.dip2px(6.0f));
            a2 = com.xunmeng.pinduoduo.social.topic.b.a.a(timestamp, com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
        }
        TextView textView2 = this.G;
        if (1 == i) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView2.setTextSize(1, f);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.G, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_timeline_recent_tip_subtitle), a2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.amui.popupwindow.a
    public void x(View view) {
        super.x(view);
        this.E = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f34);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091abc);
        this.F = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_recent_tip_title));
        this.G = (TextView) view.findViewById(R.id.pdd_res_0x7f091abb);
        FlexibleIconView flexibleIconView = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090679);
        this.H = flexibleIconView;
        flexibleIconView.setOnClickListener(new q(this) { // from class: com.xunmeng.pinduoduo.timeline.view.c.p
            private final n b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.D(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(View view) {
        dismiss();
    }
}
