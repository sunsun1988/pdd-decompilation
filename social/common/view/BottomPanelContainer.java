package com.xunmeng.pinduoduo.social.common.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BottomPanelContainer extends LinearLayout implements View.OnTouchListener, BottomBoardContainer.a {
    private static final int J = ScreenUtil.dip2px(380.0f);
    private static final boolean K = AbTest.instance().isFlowControl("app_timeline_enable_strike_panel_height_5980", true);
    private static final int U = ScreenUtil.dip2px(42.0f);
    private static final boolean V = AbTest.instance().isFlowControl("app_timeline_enable_monitor_top_5920", true);
    private static final boolean W = AbTest.instance().isFlowControl("app_timeline_enable_monitor_simplify_5930", true);
    private static final int ac = ScreenUtil.dip2px(100.0f);
    private static final int ad = ScreenUtil.dip2px(240.0f);
    private final int A;
    private ViewStub B;
    private FlexboxLayout C;
    private a D;
    private EditText E;
    private LinearLayout H;
    private c I;
    private boolean L;
    private int M;
    private View.OnClickListener N;
    private boolean O;
    private ViewTreeObserver.OnGlobalLayoutListener P;
    private final Rect Q;
    private int R;
    private int S;
    private int T;

    /* renamed from: a  reason: collision with root package name */
    public BottomBoardContainer f22155a;
    private boolean aa;
    private boolean ab;
    private final View.OnClickListener ae;
    List<String> b;
    List<String> c;
    public int d;
    private IconView z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void G_();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(boolean z);

        void b(boolean z);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface c {
        void a(int i);
    }

    public void e() {
        this.d = -1;
        IconView iconView = this.z;
        if (iconView != null) {
            iconView.setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
        }
        p();
    }

    public void f() {
        this.d = 1;
        BottomBoardContainer bottomBoardContainer = this.f22155a;
        if (bottomBoardContainer != null) {
            bottomBoardContainer.setVisibility(0);
        }
        IconView iconView = this.z;
        if (iconView != null) {
            iconView.setText(ImString.getString((int) R.string.app_social_common_icon_emoji));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(final View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752v\u0005\u0007%s", "0", Integer.valueOf(this.d));
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.N).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view) { // from class: com.xunmeng.pinduoduo.social.common.view.j
            private final View b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((View.OnClickListener) obj).onClick(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = view;
            }
        });
        if (this.d != 1) {
            this.d = 1;
            IconView iconView = this.z;
            if (iconView != null) {
                iconView.setText(ImString.getString((int) R.string.app_social_common_icon_emoji));
            }
            BottomBoardContainer bottomBoardContainer = this.f22155a;
            if (bottomBoardContainer != null) {
                bottomBoardContainer.setVisibility(0);
            }
            g();
            return;
        }
        this.d = 0;
        IconView iconView2 = this.z;
        if (iconView2 != null) {
            iconView2.setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
        }
        h();
        p();
    }

    private void ag(FlexboxLayout flexboxLayout, List<String> list) {
        if (flexboxLayout != null && list != null && !list.isEmpty()) {
            flexboxLayout.removeAllViews();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                String str = (String) V2.next();
                if (!TextUtils.isEmpty(str)) {
                    TextView textView = new TextView(getContext());
                    textView.setPadding(0, ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f));
                    flexboxLayout.addView(textView);
                    com.xunmeng.pinduoduo.rich.g.a(str).a(com.xunmeng.pinduoduo.rich.d.l().q(26)).q(textView);
                    textView.setTag(str);
                    textView.setOnClickListener(this.ae);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
    public void F(String str) {
        EditText editText = this.E;
        if (editText != null && editText.getText() != null && !TextUtils.isEmpty(str)) {
            this.E.getText().insert(this.E.getSelectionStart(), str);
        }
    }

    @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
    public void G() {
        EditText editText = this.E;
        if (editText != null) {
            editText.dispatchKeyEvent(new KeyEvent(0, 67));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751G", "0");
        if (this.O) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4) {
            a aVar = this.D;
            if (aVar != null) {
                aVar.G_();
                return true;
            }
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public void g() {
        if (!this.ab) {
            setSoftInputMode(48);
        }
        com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.E);
    }

    public void i() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f22155a).f(e.b);
    }

    public void j() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f22155a).f(f.b);
    }

    public boolean l() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    public void m() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751c", "0");
        BottomBoardContainer bottomBoardContainer = this.f22155a;
        if (bottomBoardContainer != null) {
            bottomBoardContainer.b();
        }
        if (this.z != null) {
            int i = 0;
            if (ci.m()) {
                this.z.setVisibility(0);
                return;
            }
            IconView iconView = this.z;
            if (!com.xunmeng.pinduoduo.rich.emoji.i.g()) {
                i = 8;
            }
            iconView.setVisibility(i);
        }
    }

    public ViewTreeObserver.OnGlobalLayoutListener n(final View view, final b bVar) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(this, bVar, view) { // from class: com.xunmeng.pinduoduo.social.common.view.g

            /* renamed from: a  reason: collision with root package name */
            private final BottomPanelContainer f22190a;
            private final BottomPanelContainer.b b;
            private final View c;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.f22190a.u(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22190a = this;
                this.b = bVar;
                this.c = view;
            }
        };
        view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        return onGlobalLayoutListener;
    }

    public void p() {
        if (this.aa) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "Timeline.BottomPanelContainer#dismissPanel", new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.common.view.h

            /* renamed from: a  reason: collision with root package name */
            private final BottomPanelContainer f22191a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22191a.s();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22191a = this;
            }
        }, com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.moments_hide_panel_internal", "200"), CommandConfig.VIDEO_DUMP));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s() {
        if (!this.L) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f22155a).f(i.b);
        }
        this.d = 0;
        setSoftInputMode(16);
    }

    public void setDeleteEnable(boolean z) {
        BottomBoardContainer bottomBoardContainer = this.f22155a;
        if (bottomBoardContainer == null) {
            return;
        }
        if (z) {
            bottomBoardContainer.c();
        } else {
            bottomBoardContainer.d();
        }
    }

    public void setIconEmojiColor(ColorStateList colorStateList) {
        IconView iconView = this.z;
        if (iconView != null) {
            iconView.setTextColor(colorStateList);
        }
    }

    public void setPanelHeight(int i) {
        int i2;
        if (K && i > (i2 = J)) {
            PLog.logI("Timeline.BottomPanelContainer", "panel height too large, height is " + i + ", MAX_PANEL_HEIGHT is " + i2, "0");
            return;
        }
        this.M = i;
        BottomBoardContainer bottomBoardContainer = this.f22155a;
        if (bottomBoardContainer != null) {
            bottomBoardContainer.setBordContainerHeight(i);
        }
    }

    public void setPanelVisibleListener(c cVar) {
        this.I = cVar;
        if (cVar != null) {
            cVar.a(getVisibility());
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 8) {
            this.d = 0;
            BottomBoardContainer bottomBoardContainer = this.f22155a;
            if (bottomBoardContainer != null) {
                bottomBoardContainer.setVisibility(8);
            }
            IconView iconView = this.z;
            if (iconView != null) {
                iconView.setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
            }
        }
        super.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(b bVar, View view) {
        boolean z;
        int height;
        int i;
        int i2 = 0;
        if (W && getVisibility() != 0) {
            if (bVar != null) {
                bVar.a(false);
            }
            this.T = Integer.MIN_VALUE;
            this.S = Integer.MIN_VALUE;
            return;
        }
        view.getWindowVisibleDisplayFrame(this.Q);
        if (this.R == 0) {
            this.R = this.Q.bottom;
        }
        int i3 = this.A - this.Q.bottom;
        if (i3 > ac) {
            z = true;
        } else {
            z = false;
        }
        if (z && (com.xunmeng.pinduoduo.social.common.util.y.j() != (i3 = Math.max(Math.max(i3, this.R - this.Q.bottom), ad)) || this.M != i3)) {
            com.xunmeng.pinduoduo.social.common.util.y.k(i3);
            setPanelHeight(i3);
        }
        FlexboxLayout flexboxLayout = this.C;
        if (flexboxLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            flexboxLayout.setVisibility(i);
        }
        if (bVar != null) {
            bVar.a(z);
            LinearLayout linearLayout = this.H;
            if (linearLayout == null) {
                height = 0;
            } else {
                height = linearLayout.getHeight() + 1;
            }
            FlexboxLayout flexboxLayout2 = this.C;
            if (flexboxLayout2 != null && flexboxLayout2.getVisibility() == 0) {
                height += U;
            }
            int height2 = getHeight();
            if (height > height2) {
                PLog.logI("Timeline.BottomPanelContainer", "ignore height is " + height + ", contentHeights is " + height2, "0");
                return;
            }
            BottomBoardContainer bottomBoardContainer = this.f22155a;
            if (bottomBoardContainer != null) {
                i2 = bottomBoardContainer.getHeight();
            }
            int i4 = height2 + i2 + i3;
            if (getVisibility() != 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000752u", "0");
            } else if (this.T != i4) {
                PLog.logI("Timeline.BottomPanelContainer", "lastTopNew is " + this.T + ", topHeight is " + i4, "0");
                this.T = i4;
                bVar.b(z);
            }
        }
    }

    public BottomPanelContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = (int) ScreenUtil.getScreenHeight();
        this.b = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.goods_emoji_list", "[\"[点赞]\",\"[拍手]\",\"[抱拳]\",\"[玫瑰]\",\"[微笑]\",\"[小心心]\",\"[好有钱]\",\"[买买买]\"]"), String.class);
        this.c = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.ugc_emoji_list", "[\"[点赞]\",\"[拍手]\",\"[抱拳]\",\"[玫瑰]\",\"[微笑]\",\"[小心心]\",\"[羡慕]\",\"[爱心]\"]"), String.class);
        this.d = -1;
        this.O = false;
        this.Q = new Rect();
        this.ae = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.b

            /* renamed from: a  reason: collision with root package name */
            private final BottomPanelContainer f22179a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22179a.r(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22179a = this;
            }
        };
    }

    public BottomPanelContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A = (int) ScreenUtil.getScreenHeight();
        this.b = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.goods_emoji_list", "[\"[点赞]\",\"[拍手]\",\"[抱拳]\",\"[玫瑰]\",\"[微笑]\",\"[小心心]\",\"[好有钱]\",\"[买买买]\"]"), String.class);
        this.c = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.ugc_emoji_list", "[\"[点赞]\",\"[拍手]\",\"[抱拳]\",\"[玫瑰]\",\"[微笑]\",\"[小心心]\",\"[羡慕]\",\"[爱心]\"]"), String.class);
        this.d = -1;
        this.O = false;
        this.Q = new Rect();
        this.ae = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.c

            /* renamed from: a  reason: collision with root package name */
            private final BottomPanelContainer f22180a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22180a.r(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22180a = this;
            }
        };
    }

    private void af() {
        BottomBoardContainer bottomBoardContainer = (BottomBoardContainer) findViewById(R.id.pdd_res_0x7f09034e);
        this.f22155a = bottomBoardContainer;
        if (bottomBoardContainer != null) {
            bottomBoardContainer.setEmojiIconClickListener(this);
        }
        if (com.xunmeng.pinduoduo.social.common.util.y.j() != 0) {
            setPanelHeight(com.xunmeng.pinduoduo.social.common.util.y.j());
        }
        this.z = (IconView) findViewById(R.id.pdd_res_0x7f090a64);
        this.E = (EditText) findViewById(R.id.pdd_res_0x7f090624);
        this.H = (LinearLayout) findViewById(R.id.pdd_res_0x7f090ea0);
        EditText editText = this.E;
        if (editText != null) {
            editText.setOnTouchListener(this);
        }
        if (this.z != null) {
            int i = 0;
            if (ci.m()) {
                this.z.setVisibility(0);
            } else {
                IconView iconView = this.z;
                if (!com.xunmeng.pinduoduo.rich.emoji.i.g()) {
                    i = 8;
                }
                iconView.setVisibility(i);
            }
            this.z.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.d

                /* renamed from: a  reason: collision with root package name */
                private final BottomPanelContainer f22181a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f22181a.x(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22181a = this;
                }
            });
        }
        this.B = (ViewStub) findViewById(R.id.pdd_res_0x7f091eae);
    }

    private void setSoftInputMode(int i) {
        Activity d = com.xunmeng.pinduoduo.util.x.d(getContext());
        if (d == null || d.getWindow() == null) {
            return;
        }
        d.getWindow().setSoftInputMode(i);
    }

    public void h() {
        com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), this.E);
    }

    public void k(b bVar) {
        this.P = n(getRootView(), bVar);
    }

    public void o() {
        if (getRootView() != null && this.P != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.P);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751q", "0");
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        af();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            e();
            return false;
        }
        return false;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        c cVar = this.I;
        if (cVar != null && view == this) {
            cVar.a(i);
        }
        PLog.logI("Timeline.BottomPanelContainer", "onVisibilityChanged changedView is " + view + ", visibility is " + i, "0");
    }

    public void q(Moment moment) {
        if (!com.xunmeng.pinduoduo.rich.emoji.i.g()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751H", "0");
        } else if (this.B == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751I", "0");
        } else if (moment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751J", "0");
        } else {
            if (this.C == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751K", "0");
                this.C = (FlexboxLayout) this.B.inflate();
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751L", "0");
            }
            if (SocialConsts.e(moment.getStorageType())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751Z", "0");
                ag(this.C, this.b);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752i", "0");
            ag(this.C, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        if (view.getTag() instanceof String) {
            String str = (String) view.getTag();
            PLog.logI("Timeline.BottomPanelContainer", "emojiTag is " + str, "0");
            F(str);
            EventTrackSafetyUtils.with(getContext()).pageElSn(5460450).append("emoji_type", str).click().track();
        }
    }

    public void setDisableChangeInputMode(boolean z) {
        this.ab = z;
    }

    public void setDisallowGonePanel(boolean z) {
        this.aa = z;
    }

    public void setIntercept(boolean z) {
        this.O = z;
    }

    public void setOnBottomPanelListener(a aVar) {
        this.D = aVar;
    }

    public void setOnEmojiIconClickListener(View.OnClickListener onClickListener) {
        this.N = onClickListener;
    }

    public void setShowEmotionPanelAlways(boolean z) {
        this.L = z;
    }

    public int getPanelHeight() {
        return this.M;
    }

    public c getPanelVisibleListener() {
        return this.I;
    }
}
