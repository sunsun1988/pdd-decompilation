package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.service.du;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class NewTopUgcGuideLayout extends ConstraintLayout implements com.xunmeng.pinduoduo.social.common.view.q {
    private boolean A;
    private du B;
    private View t;
    private UgcCellDynamicIndicatorView u;
    private ViewStub v;
    private RelativeLayout w;
    private FlexibleTextView x;
    private IconView y;
    private com.xunmeng.pinduoduo.timeline.listener.h z;

    public NewTopUgcGuideLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void D(boolean z, int i) {
        boolean z2;
        if (!z && i <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qo", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.t, 8);
            this.u.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = -UgcCellDynamicIndicatorView.f24969a;
                setLayoutParams(layoutParams2);
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qp", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.t, 0);
            this.u.setVisibility(8);
        }
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075r3", "0");
            RelativeLayout relativeLayout = this.w;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                return;
            } else {
                b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.view.bf
                    private final NewTopUgcGuideLayout b;

                    @Override // com.xunmeng.pinduoduo.amui.a.c
                    public void a() {
                        this.b.r();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }).c("NewTopUgcGuideLayout");
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075r4", "0");
        RelativeLayout relativeLayout2 = this.w;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
    }

    private void F() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075r8", "0");
        com.xunmeng.pinduoduo.timeline.manager.q.n().v(true);
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "NewTopUgcGuideLayout#delayHideStarFriendGuide", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.view.bg

            /* renamed from: a  reason: collision with root package name */
            private final NewTopUgcGuideLayout f24997a;

            @Override // java.lang.Runnable
            public void run() {
                this.f24997a.q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24997a = this;
            }
        }, 300L);
    }

    public void o(int i) {
        UgcCellDynamicIndicatorView ugcCellDynamicIndicatorView = this.u;
        if (ugcCellDynamicIndicatorView != null) {
            ugcCellDynamicIndicatorView.setCurrentX(i);
        }
    }

    public boolean p() {
        RelativeLayout relativeLayout = this.w;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075r8", "0");
        du duVar = this.B;
        if (duVar != null) {
            duVar.n(true);
            this.B.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        ViewStub viewStub = this.v;
        if (viewStub != null) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.bh

                /* renamed from: a  reason: collision with root package name */
                private final NewTopUgcGuideLayout f24998a;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub2, View view) {
                    this.f24998a.s(viewStub2, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24998a = this;
                }
            });
            this.v.inflate();
        }
    }

    private void C(View view) {
        this.t = view.findViewById(R.id.pdd_res_0x7f091597);
        this.u = (UgcCellDynamicIndicatorView) view.findViewById(R.id.pdd_res_0x7f091edf);
        this.v = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ebd);
    }

    private void E(View view) {
        float f;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f09141e);
        this.w = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
            this.w.setOnClickListener(this);
        }
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091baa);
        this.x = flexibleTextView;
        if (flexibleTextView != null) {
            if (this.A) {
                f = 13.0f;
            } else {
                f = 14.0f;
            }
            flexibleTextView.setTextSize(1, f);
            this.x.setText(ImString.get(R.string.app_timeline_ugc_cell_text_star_friend_guide));
        }
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f090c19);
        this.y = iconView;
        if (iconView != null) {
            iconView.setOnClickListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090c19) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075r6", "0");
            F();
        } else if (id == R.id.pdd_res_0x7f09141e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075r7", "0");
            F();
            com.xunmeng.pinduoduo.timeline.listener.h hVar = this.z;
            if (hVar != null) {
                hVar.b("manager");
            }
            EventTrackSafetyUtils.with(getContext()).pageElSn(5388558).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    public void n(boolean z, int i) {
        boolean z2;
        if (ScreenUtil.getDisplayWidth(getContext()) < ScreenUtil.dip2px(360.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.A = z2;
        if (!z && i <= 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qn", "0");
            setVisibility(8);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ql", "0");
        setVisibility(0);
        D(z, i);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        C(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(ViewStub viewStub, View view) {
        E(view);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }

    public void setCallback(du duVar) {
        this.B = duVar;
    }

    public void setListener(com.xunmeng.pinduoduo.timeline.listener.h hVar) {
        this.z = hVar;
    }

    public NewTopUgcGuideLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
