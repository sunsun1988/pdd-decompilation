package com.xunmeng.pinduoduo.timeline.view.compose;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.util.as;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ThumbUpLayout extends LinearLayout {
    private a b;
    protected FlexibleIconView d;
    protected TextView e;
    protected boolean f;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public void a(boolean z) {
        FlexibleIconView flexibleIconView = this.d;
        if (flexibleIconView == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075q4", "0");
            return;
        }
        if (z) {
            flexibleIconView.setText(ImString.get(R.string.app_timeline_thumb_up_enable_icon));
            this.d.getRender().aN().a(-2085340).c();
            this.d.getRender().as().f(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f060216)).j(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f060216)).o();
            this.e.setText(R.string.app_timeline_video_already_add_like);
        } else {
            flexibleIconView.setText(ImString.get(R.string.app_timeline_thumb_up_enable_icon));
            this.d.getRender().aN().a(-1).c();
            this.d.getRender().as().f(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f060216)).j(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06021f)).o();
            this.e.setText(R.string.app_timeline_video_add_like);
        }
        this.f = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(this.f);
        }
    }

    private void c() {
        this.d = (FlexibleIconView) findViewById(R.id.pdd_res_0x7f090671);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0907d7);
        this.e = textView;
        l.O(textView, ImString.getString((int) R.string.app_timeline_video_add_like));
        as.l(this.e);
        if (AbTest.instance().isFlowControl("ab_timeline_enable_thumb_up_not_fast_click_6470", true)) {
            setOnClickListener(new q(this) { // from class: com.xunmeng.pinduoduo.timeline.view.compose.a
                private final ThumbUpLayout b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.h(view);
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
                public void onClick(View view) {
                    r.a(this, view);
                }
            });
        } else {
            setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.compose.b

                /* renamed from: a  reason: collision with root package name */
                private final ThumbUpLayout f25015a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25015a.g(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25015a = this;
                }
            });
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        c();
    }

    public ThumbUpLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setThumbListener(a aVar) {
        this.b = aVar;
    }

    public ThumbUpLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
