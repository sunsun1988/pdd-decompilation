package com.xunmeng.pinduoduo.search.search_bar;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.fragment.BaseResultFragment;
import com.xunmeng.pinduoduo.search.fragment.EventTrackInfoModel;
import com.xunmeng.pinduoduo.search.fragment.LiveDataBus;
import com.xunmeng.pinduoduo.search.o.a;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.OptionsViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchResultBarView extends RelativeLayout implements View.OnClickListener, View.OnTouchListener, com.xunmeng.pinduoduo.search.k.g, m {
    private HorizontalScrollView B;
    private LinearLayout C;
    private ConstraintLayout D;
    private Context E;
    private j F;
    private List<Float> G;
    private int H;
    private int I;
    private int J;
    private int K;
    private k L;
    private GestureDetector M;
    private int N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private b R;
    private MainSearchViewModel S;
    private OptionsViewModel T;
    private EventTrackInfoModel U;
    private IconSVGView V;
    private IconSVGView W;
    private View.OnClickListener aa;
    private LiveDataBus ab;
    private boolean ac;
    private PopupWindow ad;
    TextView b;
    private static final int[] z = {255, 255, 255};
    private static final int[] A = {237, 237, 237};

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20407a;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            View childAt;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, f20407a, false, 11730);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (SearchResultBarView.this.S != null && SearchResultBarView.this.S.b() && SearchResultBarView.this.C != null && (childAt = SearchResultBarView.this.C.getChildAt(0)) != null) {
                SearchResultBarView.this.ai(childAt);
            } else {
                SearchResultBarView.this.al();
            }
            return true;
        }

        private a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void s(String str);

        void t(String str, l lVar);
    }

    public SearchResultBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ak(boolean z2, l lVar) {
        String str;
        String str2 = null;
        if (z2) {
            str2 = this.L.e(true);
            this.G.clear();
            LinearLayout linearLayout = this.C;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            this.S.n(2);
        } else {
            if (!this.L.h() && l.h(lVar.c())) {
                EventTrackInfoModel eventTrackInfoModel = this.U;
                if (eventTrackInfoModel != null) {
                    str = eventTrackInfoModel.h();
                } else {
                    str = null;
                }
                if (str != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.L.f(false, " "))) {
                    h();
                    af(new l(str, 1));
                } else {
                    this.L.j();
                }
            }
            this.S.n(1);
            af(lVar);
        }
        return str2;
    }

    private int ao(int i) {
        int[] iArr = new int[3];
        for (int i2 = 0; i2 < 3; i2++) {
            ap(iArr, i, i2);
        }
        return Color.argb(255, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 2), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0));
    }

    private void ae() {
        boolean z2;
        MainSearchViewModel mainSearchViewModel = this.S;
        if (mainSearchViewModel == null) {
            return;
        }
        boolean b2 = mainSearchViewModel.b();
        OptionsViewModel optionsViewModel = this.T;
        if (optionsViewModel != null && optionsViewModel.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Q = z2;
        if (b2) {
            this.Q = false;
            this.ac = false;
        } else if (this.S.a()) {
            this.Q = false;
            this.ac = true;
        } else if (this.Q) {
            this.ac = false;
        } else {
            this.ac = true;
        }
        if (this.Q) {
            ConstraintLayout constraintLayout = this.D;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            IconSVGView iconSVGView = this.W;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(8);
            }
            setCurrentType(this.S.u().getValue());
            EventTrackSafetyUtils.with(this.E).pageElSn(3293313).impr().track();
            return;
        }
        ConstraintLayout constraintLayout2 = this.D;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        IconSVGView iconSVGView2 = this.W;
        if (iconSVGView2 != null) {
            if (this.ac) {
                iconSVGView2.setVisibility(0);
            } else {
                iconSVGView2.setVisibility(8);
            }
        }
        an(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fd A[LOOP:0: B:56:0x01f7->B:58:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void af(com.xunmeng.pinduoduo.search.search_bar.l r17) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.af(com.xunmeng.pinduoduo.search.search_bar.l):void");
    }

    private void ag() {
        try {
            PopupWindow popupWindow = this.ad;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.ad = null;
            }
        } catch (Exception e) {
            PLog.logI("Search#SearchResultBarView", "dismissSimilarDeletePopup exception" + e, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai(View view) {
        boolean z2;
        LinearLayout linearLayout = this.C;
        if (linearLayout != null && linearLayout.getChildCount() > 0) {
            ag();
            int childCount = this.C.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.C.getChildAt(i);
                if (childAt != null) {
                    boolean z3 = true;
                    if (childAt == view) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (childCount <= 1) {
                        z3 = false;
                    }
                    ah(childAt, z2, z3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aj(int i) {
        if (this.C != null && l.f(i)) {
            if (!this.L.h() || this.C.getChildCount() != 0) {
                h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void al() {
        String ak = ak(true, new l(null, null, 1));
        this.ab.a("refresh_sug_data", String.class).setValue("checkoutView");
        b bVar = this.R;
        if (bVar != null) {
            if ((bVar instanceof BaseResultFragment) && !((BaseResultFragment) bVar).isAdded()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ly", "0");
            } else {
                this.R.s(ak);
            }
        }
    }

    private int am() {
        int i = this.N;
        this.N = i + 1;
        return i;
    }

    private void an(int i) {
        IconSVGView iconSVGView;
        int i2;
        int i3;
        if (this.B != null && this.D != null && (iconSVGView = this.W) != null && this.V != null) {
            if (iconSVGView.getVisibility() == 0) {
                i2 = com.xunmeng.pinduoduo.app_search_common.b.a.F;
            } else if (this.D.getVisibility() == 0) {
                i2 = i + com.xunmeng.pinduoduo.app_search_common.b.a.j;
            } else {
                i2 = com.xunmeng.pinduoduo.app_search_common.b.a.k;
            }
            if (this.V.getVisibility() == 0) {
                i3 = com.xunmeng.pinduoduo.app_search_common.b.a.G;
            } else {
                i3 = 0;
            }
            this.B.setPadding(i2, 0, i3, 0);
        }
    }

    private void ap(int[] iArr, int i, int i2) {
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(A, i2);
        int[] iArr2 = z;
        iArr[i2] = ((i * (b2 - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i2))) / 255) + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i2);
    }

    @Override // com.xunmeng.pinduoduo.search.k.g
    public void a(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        if (this.C != null) {
            int i = this.L.i(dVar);
            for (int i2 = 0; i2 < this.C.getChildCount(); i2++) {
                View childAt = this.C.getChildAt(i2);
                if ((childAt.getTag() instanceof Integer) && p.b((Integer) childAt.getTag()) == i) {
                    this.G.remove(i2);
                    this.C.removeViewAt(i2);
                    return;
                }
            }
        }
    }

    public void c() {
        if (this.B == null) {
            return;
        }
        this.O = true;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.G);
        int i = 0;
        while (V.hasNext()) {
            i = (int) (i + p.d((Float) V.next()));
        }
        int paddingLeft = (i - this.K) + this.B.getPaddingLeft() + this.B.getPaddingRight();
        if (paddingLeft <= 0) {
            return;
        }
        this.B.scrollTo(paddingLeft, 0);
    }

    public void d(boolean z2) {
        if (z2) {
            ag();
        }
        ae();
    }

    public String getShareQuery() {
        return this.L.f(false, " ");
    }

    public void h() {
        this.L.g();
        this.G.clear();
        LinearLayout linearLayout = this.C;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(String str) {
        String str2;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.S.u().getValue())) {
            return;
        }
        char c = 65535;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 3343892 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mall")) {
            c = 0;
        }
        if (c != 0) {
            str2 = ImString.get(R.string.app_search_type_goods);
            EventTrackSafetyUtils.with(this.E).click().pageElSn(3293315).track();
            this.b.setContentDescription(str2);
        } else {
            str2 = ImString.get(R.string.app_search_type_mall);
            EventTrackSafetyUtils.with(this.E).click().pageElSn(3661554).track();
            this.b.setContentDescription(str2);
        }
        this.U.d("search_tag_change");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str2);
        LinearLayout linearLayout = this.C;
        if (linearLayout != null && linearLayout.getChildCount() == 1) {
            f(this.L.e(false), 1);
        }
        ConstraintLayout constraintLayout = this.D;
        if (constraintLayout != null) {
            an(constraintLayout.getMeasuredWidth());
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.S.u().getValue())) {
            this.S.v(str);
            j jVar = this.F;
            if (jVar != null) {
                jVar.R(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(boolean z2, View view) {
        if (aa.b(500L)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074LX", "0");
        if (z2) {
            ai(view);
        } else {
            al();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074LY", "0");
        ViewParent parent = view.getParent();
        if (!(parent instanceof View)) {
            return;
        }
        View view2 = (View) parent;
        Object tag = view2.getTag();
        if ((tag instanceof Integer) && this.L.c(p.b((Integer) tag))) {
            e(view2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        HorizontalScrollView horizontalScrollView = this.B;
        if (horizontalScrollView != null) {
            this.K = horizontalScrollView.getMeasuredWidth();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str) {
        if (!this.Q) {
            return;
        }
        EventTrackInfoModel eventTrackInfoModel = this.U;
        if (eventTrackInfoModel != null) {
            eventTrackInfoModel.g(str);
        }
        setCurrentType(str);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.M.onTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.m
    public void q(boolean z2) {
        if (!z2) {
            return;
        }
        r(false);
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.m
    public void r(boolean z2) {
        int i;
        this.W.setTextColor("#FF9C9C9C");
        HorizontalScrollView horizontalScrollView = this.B;
        if (horizontalScrollView != null) {
            if (z2) {
                i = R.drawable.pdd_res_0x7f0703a8;
            } else {
                i = R.drawable.pdd_res_0x7f0703a2;
            }
            horizontalScrollView.setBackgroundResource(i);
        }
        LinearLayout linearLayout = this.C;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.C.getChildAt(i2);
            if (this.J != -1 && (childAt instanceof ViewGroup)) {
                y((ViewGroup) childAt, -1, -1);
            }
            childAt.setBackgroundResource(this.H);
            childAt.setAlpha(1.0f);
        }
        this.J = -1;
        IconSVGView iconSVGView = this.V;
        if (iconSVGView != null) {
            iconSVGView.setTextColor("#FF9C9C9C", "#FF7B7B7A");
        }
    }

    public void setBackgroundColorWithAlphaChange(int i) {
        Drawable background;
        HorizontalScrollView horizontalScrollView = this.B;
        if (horizontalScrollView == null || (background = horizontalScrollView.getBackground()) == null) {
            return;
        }
        Drawable current = background.getCurrent();
        int ao = ao(i);
        if (current instanceof GradientDrawable) {
            ((GradientDrawable) current).setColor(ao);
        } else {
            current.setColorFilter(ao, PorterDuff.Mode.DST);
        }
    }

    public void setCameraIconVisibility(int i) {
        IconSVGView iconSVGView = this.V;
        if (iconSVGView == null) {
            return;
        }
        if (i == 0 && this.P && this.B != null) {
            iconSVGView.setVisibility(0);
            HorizontalScrollView horizontalScrollView = this.B;
            horizontalScrollView.setPadding(horizontalScrollView.getPaddingLeft(), 0, com.xunmeng.pinduoduo.app_search_common.b.a.G, 0);
        } else if (this.B != null) {
            iconSVGView.setVisibility(8);
            HorizontalScrollView horizontalScrollView2 = this.B;
            horizontalScrollView2.setPadding(horizontalScrollView2.getPaddingLeft(), 0, 0, 0);
        }
    }

    public void setCurrentType(String str) {
        int measuredWidth;
        int measuredWidth2;
        if (this.S.a()) {
            an(0);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "goods";
        }
        if (this.D != null && com.xunmeng.pinduoduo.aop_defensor.l.R("mall", str) && !this.Q && this.B != null) {
            this.D.setVisibility(8);
            IconSVGView iconSVGView = this.W;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(0);
            }
            an(0);
            return;
        }
        char c = 65535;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 3343892 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mall")) {
            c = 0;
        }
        if (c != 0) {
            if (this.Q) {
                String str2 = ImString.get(R.string.app_search_type_goods);
                int measuredWidth3 = this.b.getMeasuredWidth();
                int measureText = (int) this.b.getPaint().measureText(str2);
                int dip2px = (ScreenUtil.dip2px(29.0f) + measureText) - measuredWidth3;
                ConstraintLayout constraintLayout = this.D;
                if (constraintLayout != null) {
                    if (constraintLayout.getMeasuredWidth() == 0) {
                        measuredWidth2 = ScreenUtil.dip2px(29.0f);
                    } else {
                        measuredWidth2 = this.D.getMeasuredWidth();
                    }
                    dip2px = (measuredWidth2 + measureText) - measuredWidth3;
                    this.D.setVisibility(0);
                }
                this.W.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str2);
                an(dip2px);
            } else {
                ConstraintLayout constraintLayout2 = this.D;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
                if (this.ac) {
                    this.W.setVisibility(0);
                } else {
                    this.W.setVisibility(8);
                }
                an(0);
            }
        } else {
            String str3 = ImString.get(R.string.app_search_type_mall);
            int measuredWidth4 = this.b.getMeasuredWidth();
            int measureText2 = (int) this.b.getPaint().measureText(str3);
            int dip2px2 = (ScreenUtil.dip2px(29.0f) + measureText2) - measuredWidth4;
            ConstraintLayout constraintLayout3 = this.D;
            if (constraintLayout3 != null) {
                if (constraintLayout3.getMeasuredWidth() == 0) {
                    measuredWidth = ScreenUtil.dip2px(29.0f);
                } else {
                    measuredWidth = this.D.getMeasuredWidth();
                }
                dip2px2 = (measuredWidth + measureText2) - measuredWidth4;
                this.D.setVisibility(0);
            }
            this.W.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str3);
            an(dip2px2);
        }
        if (this.F != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.S.u().getValue())) {
            this.F.R(str);
        }
    }

    public void setText(CharSequence charSequence) {
        f(charSequence, 16);
    }

    public SearchResultBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.G = new ArrayList();
        this.L = new k();
        this.N = 0;
        this.O = true;
        this.E = context;
        this.ac = true;
        this.M = new GestureDetector(context, new a());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cH);
        if (obtainStyledAttributes != null) {
            this.H = obtainStyledAttributes.getResourceId(2, R.drawable.pdd_res_0x7f0703ad);
            this.J = obtainStyledAttributes.getColor(0, -1);
            if (z.c(context).a()) {
                this.I = ScreenUtil.dip2px(18.0f);
            } else {
                this.I = obtainStyledAttributes.getDimensionPixelSize(1, com.xunmeng.pinduoduo.app_search_common.b.a.q);
            }
            obtainStyledAttributes.recycle();
        }
    }

    private void ah(View view, boolean z2, boolean z3) {
        View view2;
        if (!view.isSelected() && z2) {
            ArrayList arrayList = new ArrayList();
            if (z3) {
                arrayList.add("全部删除");
                view2 = this;
            } else {
                arrayList.add("删除");
                view2 = view;
            }
            this.ad = com.xunmeng.pinduoduo.search.o.c.a(view2, this.E, arrayList, true, new a.InterfaceC0830a() { // from class: com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.2
                @Override // com.xunmeng.pinduoduo.search.o.a.InterfaceC0830a
                public void a(String str) {
                    if (SearchResultBarView.this.S != null) {
                        SearchResultBarView.this.S.c(false);
                    }
                    SearchResultBarView.this.ab.a("input_checkout", String.class).setValue(com.pushsdk.a.d);
                    SearchResultBarView.this.d(false);
                    SearchResultBarView.this.h();
                }
            });
        }
        if (view.isSelected()) {
            view.setBackgroundResource(this.H);
            view.setSelected(false);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-15044379);
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(13.0f));
        view.setBackgroundDrawable(gradientDrawable);
        view.setSelected(true);
    }

    public void e(View view, boolean z2) {
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            int b2 = p.b((Integer) tag);
            int i = -1;
            LinearLayout linearLayout = this.C;
            if (linearLayout != null) {
                i = linearLayout.indexOfChild(view);
            }
            if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.G)) {
                this.G.remove(i);
            }
            this.C.removeView(view);
            l b3 = this.L.b(b2);
            String e = this.L.e(false);
            if (this.L.h()) {
                if (this.R != null) {
                    al();
                }
            } else if (z2 && b3 != null) {
                this.O = false;
                b bVar = this.R;
                if (bVar != null) {
                    bVar.t(e, b3);
                }
            }
            NewEventTrackerUtils.with(getContext()).pageElSn(22542).append("new_query", e).click().track();
        }
    }

    public void g(final CharSequence charSequence, final CharSequence charSequence2, final int i) {
        aj(i);
        if (this.K == 0 && this.B != null) {
            ThreadPool.getInstance().postTaskWithView(this.B, ThreadBiz.Search, "SearchResultBarView#setText", new Runnable() { // from class: com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.3
                @Override // java.lang.Runnable
                public void run() {
                    if (SearchResultBarView.this.B != null) {
                        SearchResultBarView searchResultBarView = SearchResultBarView.this;
                        searchResultBarView.K = searchResultBarView.B.getMeasuredWidth();
                        SearchResultBarView.this.aj(i);
                        SearchResultBarView.this.ak(false, new l(charSequence, charSequence2, i));
                    }
                }
            });
        } else {
            ak(false, new l(charSequence, charSequence2, i));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0908c3) {
            View.OnClickListener onClickListener = this.aa;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } else if (id == R.id.pdd_res_0x7f0908a2) {
            EventTrackSafetyUtils.with(this.E).click().pageElSn(3309344).track();
            al();
        } else if (id == R.id.pdd_res_0x7f09141f) {
            EventTrackSafetyUtils.with(this.E).click().pageElSn(3307794).track();
            ArrayList arrayList = new ArrayList();
            arrayList.add("goods");
            if (this.Q) {
                arrayList.add("mall");
            }
            com.xunmeng.pinduoduo.search.o.c.a(this.b, this.E, arrayList, false, new a.InterfaceC0830a(this) { // from class: com.xunmeng.pinduoduo.search.search_bar.i
                private final SearchResultBarView b;

                @Override // com.xunmeng.pinduoduo.search.o.a.InterfaceC0830a
                public void a(String str) {
                    this.b.i(str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        boolean z2;
        super.onFinishInflate();
        this.B = (HorizontalScrollView) findViewById(R.id.pdd_res_0x7f0908a2);
        this.C = (LinearLayout) findViewById(R.id.pdd_res_0x7f090f7f);
        IconSVGView iconSVGView = (IconSVGView) findViewById(R.id.pdd_res_0x7f0908c3);
        this.V = iconSVGView;
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(this);
        }
        this.W = (IconSVGView) findViewById(R.id.icon);
        this.D = (ConstraintLayout) findViewById(R.id.pdd_res_0x7f09141f);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f091805);
        HorizontalScrollView horizontalScrollView = this.B;
        if (horizontalScrollView != null) {
            horizontalScrollView.setOnTouchListener(this);
            this.B.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout = this.D;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(this);
        }
        this.S = (MainSearchViewModel) ViewModelProviders.of((FragmentActivity) getContext()).get(MainSearchViewModel.class);
        this.T = (OptionsViewModel) ViewModelProviders.of((FragmentActivity) getContext()).get(OptionsViewModel.class);
        this.U = (EventTrackInfoModel) ViewModelProviders.of((FragmentActivity) getContext()).get(EventTrackInfoModel.class);
        this.ab = (LiveDataBus) ViewModelProviders.of((FragmentActivity) getContext()).get(LiveDataBus.class);
        this.S.u().observe((FragmentActivity) getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.search.search_bar.e

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultBarView f20411a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20411a.m((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20411a = this;
            }
        });
        OptionsViewModel optionsViewModel = this.T;
        if (optionsViewModel != null && optionsViewModel.c()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.P = z2;
        if (z2 && this.B != null) {
            this.V.setVisibility(0);
            com.xunmeng.pinduoduo.search.r.c.v(getContext());
        }
        ae();
        if (this.B != null) {
            ThreadPool.getInstance().postTaskWithView(this.B, ThreadBiz.Search, "SearchResultBarView#onFinishInflate", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.search_bar.f

                /* renamed from: a  reason: collision with root package name */
                private final SearchResultBarView f20412a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20412a.l();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20412a = this;
                }
            });
            this.B.setContentDescription(ImString.getString((int) R.string.app_search_result_bar_search_description));
        }
    }

    public void y(ViewGroup viewGroup, int i, int i2) {
        n.a(this, viewGroup, i, i2);
    }

    public void setOnCameraClickListener(View.OnClickListener onClickListener) {
        this.aa = onClickListener;
    }

    public void setOnSearchListener(b bVar) {
        this.R = bVar;
    }

    public void f(CharSequence charSequence, int i) {
        g(charSequence, charSequence, i);
    }
}
