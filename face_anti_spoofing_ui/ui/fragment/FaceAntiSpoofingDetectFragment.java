package com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.fragment;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.Group;
import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ScaleXSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.androidcamera.preview.SurfaceRenderView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.entity.UploadUrlResponse;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.FaceAntiSpoofingDetectPresenter;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.presenter.IPresenter;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.dialog.c;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.HoloView;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.Result;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.TextCountDownTimer;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.f;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.k;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FaceAntiSpoofingDetectFragment extends FaceAntiSpoofingBaseFragment implements View.OnClickListener, com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b, com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.dialog.b, TextCountDownTimer.a {
    private static final int t = 2131758386;
    private static final int u = 2131758387;
    private HoloView A;
    private ConstraintLayout B;
    private TextView C;
    private LinearLayout D;
    private TextView E;
    private TextView F;
    private Group G;
    private com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b H;
    private IPresenter I;
    private final com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.dialog.a J = new c();
    private TextCountDownTimer K;
    private AnimatorSet L;
    private boolean M;
    private boolean N;
    private TextView v;
    private TextView w;
    private ImageView x;
    private RelativeLayout y;
    private TextView z;

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void e(int i, Result result, UploadUrlResponse uploadUrlResponse) {
        this.M = true;
        S();
        this.K.cancelTiming();
        this.J.a(this.o, i, result, uploadUrlResponse, this);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.dialog.b
    public void m(int i, Result result) {
        this.M = false;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return;
                        }
                    } else {
                        this.I.handleActivityFinish(result);
                        return;
                    }
                } else {
                    this.I.initAndStart(true);
                    return;
                }
            }
            this.I.initAndStart(false);
            return;
        }
        this.I.handleCallbackFailed(result);
    }

    private void O(SurfaceRenderView surfaceRenderView) {
        if (this.rootView == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0903d0);
        if (surfaceRenderView != null && frameLayout != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073m7", "0");
            if (surfaceRenderView.getParent() != null) {
                ((ViewGroup) surfaceRenderView.getParent()).removeView(surfaceRenderView);
            }
            frameLayout.addView(surfaceRenderView, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private void P() {
        FrameLayout frameLayout;
        if (this.rootView != null && (frameLayout = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0903d0)) != null) {
            frameLayout.removeAllViews();
        }
    }

    private void Q(int i) {
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b bVar = this.H;
        if (bVar != null && bVar.e) {
            this.D.setVisibility(i);
        }
    }

    private void R(int i) {
        this.y.setVisibility(0);
        this.w.setVisibility(0);
        l.U(this.x, 0);
        l.O(this.w, ImString.getStringForAop(this, i));
        Animation loadAnimation = AnimationUtils.loadAnimation(this.o, R.anim.pdd_res_0x7f01002c);
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.x.startAnimation(loadAnimation);
    }

    private void S() {
        this.w.setVisibility(8);
        l.U(this.x, 8);
    }

    private void T() {
        this.y.setVisibility(8);
        this.w.setVisibility(8);
        l.U(this.x, 8);
        this.x.clearAnimation();
    }

    private void U(float f) {
        Window window = this.n.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = f;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void r(int i) {
        if (i == -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nr", "0");
            this.v.setTextColor(h.a(ImString.get(R.color.pdd_res_0x7f060361)));
            this.C.setTextColor(ContextCompat.getColorStateList(this.o, R.color.pdd_res_0x7f0602dd));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ns", "0");
        this.v.setTextColor(h.a(ImString.get(R.color.pdd_res_0x7f0603cf)));
        this.C.setTextColor(ContextCompat.getColorStateList(this.o, R.color.pdd_res_0x7f0602de));
    }

    public static FaceAntiSpoofingDetectFragment p(Bundle bundle) {
        FaceAntiSpoofingDetectFragment faceAntiSpoofingDetectFragment = new FaceAntiSpoofingDetectFragment();
        faceAntiSpoofingDetectFragment.setArguments(bundle);
        return faceAntiSpoofingDetectFragment;
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void a() {
        this.v.setVisibility(0);
        R(t);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void b(String str) {
        l.O(this.E, ImString.getString(R.string.face_anti_spoofing_real_name_info, str));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(h.a("#25B513"));
        ScaleXSpan scaleXSpan = new ScaleXSpan(0.5f);
        SpannableString spannableString = new SpannableString(ImString.getString(R.string.face_anti_spoofing_real_name_hint, "\ue9e6"));
        spannableString.setSpan(foregroundColorSpan, 0, 1, 33);
        spannableString.setSpan(scaleXSpan, 1, 2, 33);
        l.O(this.F, spannableString);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073mK", "0");
        R(u);
        l.O(this.v, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void d(final int i) {
        g.a("FaceAntiSpoofing.FaceAniSpoofingDetectFragment#setStatePrompt", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.fragment.a

            /* renamed from: a  reason: collision with root package name */
            private final FaceAntiSpoofingDetectFragment f14862a;
            private final int b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14862a.s(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14862a = this;
                this.b = i;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void f(boolean z) {
        if (!k.d(this.o)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073me", "0");
            return;
        }
        Q(0);
        d(R.string.face_anti_spoofing_state_prompt_face_to_center);
        T();
        this.K.startTiming();
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void g() {
        R(t);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void h(String str, float f) {
        if (!k.d(this.n)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073mO", "0");
            return;
        }
        Logger.logI("FaceAntiSpoofing.FaceAniSpoofingDetectFragment", "[onSetViewColor] set color: " + str, "0");
        int a2 = h.a(str);
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.A.setHoloBackgroundColor(a2);
        this.B.setBackgroundColor(a2);
        r(a2);
        U(f);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void i(String str, String str2, float f) {
        if (!k.d(this.n)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073nn", "0");
            return;
        }
        Logger.logI("FaceAntiSpoofing.FaceAniSpoofingDetectFragment", "[onSetViewColorWithAnim] set color: " + str2, "0");
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.L = new AnimatorSet();
        int a2 = h.a(str);
        final int a3 = h.a(str2);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.A, "holoBackgroundColor", a2, a3);
        ofInt.setDuration(300L);
        ofInt.setEvaluator(new ArgbEvaluator());
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(this.B, "backgroundColor", a2, a3);
        ofInt2.setDuration(300L);
        ofInt2.setEvaluator(new ArgbEvaluator());
        this.L.playTogether(ofInt, ofInt2);
        this.L.start();
        g.b("FaceAntiSpoofing.FaceAniSpoofingDetectFragment#setBgColorWithAnim", new Runnable(this, a3) { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.fragment.b

            /* renamed from: a  reason: collision with root package name */
            private final FaceAntiSpoofingDetectFragment f14863a;
            private final int b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14863a.r(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14863a = this;
                this.b = a3;
            }
        }, 150L);
        U(f);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void j(int i) {
        this.A.startProgress(i * 300);
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public void k() {
        this.A.stopProgress();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073o2", "0");
        S();
        this.I.handleBackPressed();
        return true;
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.TextCountDownTimer.a
    public void q() {
        Q(8);
        this.I.startDetect();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(int i) {
        if (!k.d(this.n)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073o3", "0");
            return;
        }
        l.O(this.v, ImString.getStringForAop(this, i));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0740, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0915af);
        this.v = textView;
        textView.getPaint().setFakeBoldText(true);
        this.y = (RelativeLayout) inflate.findViewById(R.id.pdd_res_0x7f090fca);
        this.x = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090a78);
        this.w = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091868);
        this.z = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0917f8);
        this.B = (ConstraintLayout) inflate.findViewById(R.id.pdd_res_0x7f090485);
        this.A = (HoloView) inflate.findViewById(R.id.pdd_res_0x7f090631);
        this.G = (Group) inflate.findViewById(R.id.pdd_res_0x7f090861);
        TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090382);
        this.C = textView2;
        textView2.setOnClickListener(this);
        this.D = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f0912f3);
        TextView textView3 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091aaf);
        this.E = textView3;
        textView3.getPaint().setFakeBoldText(true);
        TextView textView4 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091ab0);
        this.F = textView4;
        textView4.setTypeface(com.xunmeng.pinduoduo.basekit.util.k.a(getContext()).b());
        U(1.0f);
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090382) {
            onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b c = com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().c();
        this.H = c;
        this.N = !k.e(c.d);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.H = null;
        P();
        getLifecycle().b(this.K);
        getLifecycle().b(this.I);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        super.onViewCreated(view, bundle);
        FaceAntiSpoofingDetectPresenter faceAntiSpoofingDetectPresenter = new FaceAntiSpoofingDetectPresenter(this, this.n);
        this.I = faceAntiSpoofingDetectPresenter;
        faceAntiSpoofingDetectPresenter.attachView(this);
        O((SurfaceRenderView) this.I.getCameraView());
        this.K = new TextCountDownTimer(this.z, this);
        getLifecycle().a(this.K);
        getLifecycle().a(this.I);
        Group group = this.G;
        if (this.N) {
            i = 0;
        } else {
            i = 8;
        }
        group.setVisibility(i);
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b bVar = this.H;
        if (bVar != null && bVar.e) {
            Q(0);
        }
        f.a(this.o, "4390445");
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.a.b
    public boolean l() {
        return this.M;
    }
}
