package com.xunmeng.pinduoduo.wallet.common.ocr;

import android.arch.lifecycle.Observer;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.almighty.ocr.AlmightyOcrDetector;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.androidcamera.CaptureSurfaceView;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;
import com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.ocr.CardCameraFragmentV3;
import com.xunmeng.pinduoduo.wallet.common.ocr.widget.CameraMaskView;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CardCameraFragmentV3 extends SlidePDDFragment implements View.OnClickListener, com.xunmeng.pdd_av_foundation.androidcamera.listener.j {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25584a;
    @EventTrackInfo(key = "type")
    private int cardDetectType;
    private int p;
    private com.xunmeng.pdd_av_foundation.androidcamera.t r;
    private CameraMaskView s;
    private com.xunmeng.pinduoduo.wallet.common.ocr.c.b t;
    private SurfaceHolder u;
    private boolean v;
    @EventTrackInfo(key = "page_name", value = "card_scan")
    private String pageName = "card_scan";
    @EventTrackInfo(key = "page_sn", value = "78224")
    private String pageSn = "78224";
    private boolean q = false;
    private final o w = o.a();
    private final Size x = com.xunmeng.pinduoduo.wallet.common.ocr.c.a.a();
    private final boolean y = com.xunmeng.pinduoduo.wallet.common.util.o.j();
    private final Observer<com.xunmeng.pinduoduo.wallet.common.ocr.a.a> z = new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.a

        /* renamed from: a  reason: collision with root package name */
        private final CardCameraFragmentV3 f25590a;

        @Override // android.arch.lifecycle.Observer
        public void onChanged(Object obj) {
            this.f25590a.b((com.xunmeng.pinduoduo.wallet.common.ocr.a.a) obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25590a = this;
        }
    };
    private final Observer<Integer> A = new AnonymousClass4();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.ocr.CardCameraFragmentV3$4  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass4 implements Observer<Integer> {

        /* renamed from: a  reason: collision with root package name */
        boolean f25588a = false;

        AnonymousClass4() {
        }

        @Override // android.arch.lifecycle.Observer
        /* renamed from: c */
        public void onChanged(Integer num) {
            if (num == null || !com.xunmeng.pinduoduo.wallet.common.util.n.e("DDPay.CardCameraFragmentV3", "onAlmightyOcrComponentLoadCallback", CardCameraFragmentV3.this)) {
                return;
            }
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b(num);
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        CardCameraFragmentV3.this.hideLoading();
                        if (this.f25588a) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hv", "0");
                            return;
                        }
                        Context context = CardCameraFragmentV3.this.getContext();
                        if (context == null) {
                            return;
                        }
                        this.f25588a = true;
                        o.F(context, CardCameraFragmentV3.this.p, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.b

                            /* renamed from: a  reason: collision with root package name */
                            private final CardCameraFragmentV3.AnonymousClass4 f25597a;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                this.f25597a.f(view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25597a = this;
                            }
                        }, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.c

                            /* renamed from: a  reason: collision with root package name */
                            private final CardCameraFragmentV3.AnonymousClass4 f25598a;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                this.f25598a.e(view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25598a = this;
                            }
                        }, new DialogInterface.OnShowListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.d

                            /* renamed from: a  reason: collision with root package name */
                            private final CardCameraFragmentV3.AnonymousClass4 f25602a;

                            @Override // android.content.DialogInterface.OnShowListener
                            public void onShow(DialogInterface dialogInterface) {
                                this.f25602a.d(dialogInterface);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25602a = this;
                            }
                        });
                        return;
                    }
                    return;
                }
                CardCameraFragmentV3.this.hideLoading();
                if (this.f25588a) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hv", "0");
                    return;
                }
                CardCameraFragmentV3.this.w.s(CardCameraFragmentV3.this.getContext(), true);
                CardCameraFragmentV3.this.w.p(CardCameraFragmentV3.this.getContext()).b();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075I5", "0");
            CardCameraFragmentV3.this.showLoading(ImString.get(R.string.wallet_common_ocr_preparing), LoadingType.MESSAGE);
            ITracker.event().with(CardCameraFragmentV3.this).impr().pageElSn(4062023).track();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(DialogInterface dialogInterface) {
            ITracker.event().with(CardCameraFragmentV3.this).pageElSn(4062024).impr().track();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view) {
            ITracker.event().with(CardCameraFragmentV3.this).pageElSn(4062029).click().track();
            CardCameraFragmentV3.this.finish();
            this.f25588a = false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(View view) {
            ITracker.event().with(CardCameraFragmentV3.this).pageElSn(4062028).click().track();
            this.f25588a = false;
            Context context = CardCameraFragmentV3.this.getContext();
            if (context != null) {
                CardCameraFragmentV3.this.w.e(context, CardCameraFragmentV3.this.A);
            }
        }
    }

    private void B() {
        JSONObject g;
        if (com.android.efix.d.c(new Object[0], this, f25584a, false, 23979).f1422a || (g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this)) == null) {
            return;
        }
        int optInt = g.optInt("CARD_BIZ_TYPE_KEY", -1);
        this.p = optInt;
        if (optInt == -1) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Hn", "0");
            this.p = 2;
        }
        int i = this.p;
        this.cardDetectType = i == 2 ? 1 : 0;
        if (i != 1) {
            if (i == 2) {
                this.q = com.xunmeng.pinduoduo.wallet.common.util.o.c();
                return;
            }
            return;
        }
        this.q = com.xunmeng.pinduoduo.wallet.common.util.o.d();
    }

    private void C(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f25584a, false, 23987).f1422a) {
            return;
        }
        CameraMaskView cameraMaskView = new CameraMaskView(getContext(), this.p);
        this.s = cameraMaskView;
        ((ViewGroup) view).addView(cameraMaskView, 1, new ConstraintLayout.LayoutParams(-1, -1));
        D(view);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091669);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090308);
        findViewById.setOnClickListener(this);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f0907f6);
        if (this.q) {
            textView2.setVisibility(0);
            textView2.setOnClickListener(this);
            ITracker.event().with(this).impr().pageElSn(4021447).track();
        } else {
            textView2.setVisibility(8);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.topMargin = ScreenUtil.getStatusBarHeight(getContext());
        findViewById.setLayoutParams(layoutParams);
        int i = this.p;
        if (i == 2) {
            textView.setText(R.string.wallet_common_camera_bank_title);
            this.s.setText(R.string.wallet_common_camera_bank_tips);
        } else if (i == 1) {
            textView.setText(R.string.wallet_common_ocr_camera_id_title_v2);
            this.s.setText(R.string.wallet_common_camera_id_tips);
        }
        this.w.b(view.getContext(), this.p, this.A);
        this.w.g(getContext(), this.z);
        com.xunmeng.pinduoduo.wallet.common.ocr.c.b bVar = new com.xunmeng.pinduoduo.wallet.common.ocr.c.b(this.r);
        this.t = bVar;
        bVar.d(this.w);
    }

    private void D(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f25584a, false, 23988).f1422a) {
            return;
        }
        CaptureSurfaceView captureSurfaceView = (CaptureSurfaceView) view.findViewById(R.id.pdd_res_0x7f0903de);
        SurfaceHolder holder = captureSurfaceView.getHolder();
        captureSurfaceView.setAspectRatio((this.x.getHeight() * 1.0f) / this.x.getWidth());
        holder.setFixedSize(this.x.getHeight(), this.x.getWidth());
        holder.addCallback(new SurfaceHolder.Callback() { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.CardCameraFragmentV3.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ho\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i2), Integer.valueOf(i3));
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                CardCameraFragmentV3.this.u = surfaceHolder;
                if ((CardCameraFragmentV3.this.y || !CardCameraFragmentV3.this.r.t()) && !CardCameraFragmentV3.this.F()) {
                    CardCameraFragmentV3.this.E();
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075H0", "0");
                }
                CardCameraFragmentV3.this.v = true;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                CardCameraFragmentV3.this.r.h();
                CardCameraFragmentV3.this.u = null;
            }
        });
        this.s.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.CardCameraFragmentV3.2

            /* renamed from: a  reason: collision with root package name */
            boolean f25586a = false;
            float b = 0.0f;
            float c = 0.0f;
            final float d;

            {
                this.d = ViewConfiguration.get(CardCameraFragmentV3.this.getContext()).getScaledTouchSlop();
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getPointerCount() <= 1) {
                    int action = motionEvent.getAction();
                    boolean z = false;
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                if (Math.abs(motionEvent.getX() - this.b) + Math.abs(motionEvent.getY() - this.c) > this.d) {
                                    z = true;
                                }
                                this.f25586a = z;
                            }
                        } else if (!this.f25586a && !com.xunmeng.pinduoduo.util.aa.a() && CardCameraFragmentV3.this.r != null) {
                            CardCameraFragmentV3.this.r.N(motionEvent.getX(), motionEvent.getY(), view2.getWidth(), view2.getHeight());
                        }
                    } else {
                        this.f25586a = false;
                        this.b = motionEvent.getX();
                        this.c = motionEvent.getY();
                    }
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        SurfaceHolder surfaceHolder;
        if (com.android.efix.d.c(new Object[0], this, f25584a, false, 23989).f1422a) {
            return;
        }
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.r;
        if (tVar != null && (surfaceHolder = this.u) != null) {
            tVar.g(surfaceHolder, new CameraOpenListener() { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.CardCameraFragmentV3.3
                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                public void onCameraOpenError(int i) {
                    Logger.logE("DDPay.CardCameraFragmentV3", "[onCameraOpenError] with code: " + i, "0");
                    WalletMarmot.d(WalletMarmot.MarmotError.OCR_CAMERA_OPEN_EXCEPTION).g(Collections.singletonMap("camera_open_error_code", String.valueOf(i))).l();
                    CardCameraFragmentV3.this.finish();
                }

                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                public void onCameraOpened() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075GW", "0");
                    if (CardCameraFragmentV3.this.t != null) {
                        int v = CardCameraFragmentV3.this.w.v();
                        if (v == 1) {
                            CardCameraFragmentV3.this.t.b(CardCameraFragmentV3.this.r, CardCameraFragmentV3.this.s);
                        } else if (v == 3) {
                            CardCameraFragmentV3.this.t.c(CardCameraFragmentV3.this.r, CardCameraFragmentV3.this.s);
                        }
                    }
                }
            });
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075HF\u0005\u0007%s\u0005\u0007%s", "0", tVar, this.u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25584a, false, 23993);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.util.a.f().b == 0;
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.j
    public void af(com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.g gVar) {
        if (!com.android.efix.d.c(new Object[]{gVar}, this, f25584a, false, 23999).f1422a && (gVar instanceof com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h)) {
            com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h hVar = (com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h) gVar;
            this.w.c(hVar.k(), hVar.i(), hVar.j(), hVar.h(), hVar.b());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f25584a, false, 23981);
        if (c.f1422a) {
            return (View) c.b;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0921, viewGroup, false);
        C(inflate);
        return inflate;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f25584a, false, 23975).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 1001 && intent != null) {
            FragmentActivity activity = getActivity();
            if (isAdded() && activity != null && !activity.isFinishing()) {
                activity.setResult(-1, intent);
                activity.finish();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f25584a, false, 23980).f1422a) {
            return;
        }
        super.onAttach(context);
        com.xunmeng.pdd_av_foundation.androidcamera.t d = com.xunmeng.pdd_av_foundation.androidcamera.t.d(context, com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().u(1).s(0).A());
        this.r = d;
        d.ac(this);
        this.r.ak("wallet_ocr");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25584a, false, 23994);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        this.w.p(getContext()).c(AlmightyOcrDetector.ReportResult.NO_RESULT);
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f25584a, false, 23992).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090308) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        } else if (id == R.id.pdd_res_0x7f0907f6) {
            if (!this.w.r()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075HG", "0");
                return;
            }
            o.C(this, "wallet_card_msg_select_pic_ok", 0);
            ITracker.event().with(this).pageElSn(4021447).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f25584a, false, 23978).f1422a) {
            return;
        }
        super.onCreate(bundle);
        B();
        if (this.q) {
            registerEvent("wallet_card_msg_select_pic_ok");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f25584a, false, 23998).f1422a) {
            return;
        }
        super.onDestroy();
        com.xunmeng.pinduoduo.wallet.common.ocr.c.b bVar = this.t;
        if (bVar != null) {
            bVar.g();
        }
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.r;
        if (tVar != null) {
            tVar.o();
        }
        this.w.k(getContext());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, f25584a, false, 23996).f1422a) {
            return;
        }
        this.w.j();
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.r;
        if (tVar != null) {
            tVar.h();
        }
        super.onPause();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (!com.android.efix.d.c(new Object[]{message0}, this, f25584a, false, 23974).f1422a && message0 != null && com.xunmeng.pinduoduo.aop_defensor.l.R("wallet_card_msg_select_pic_ok", message0.name)) {
            List fromJson2List = JSONFormatUtils.fromJson2List(message0.payload.optString("select_result"), String.class);
            if (fromJson2List.isEmpty()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075H1", "0");
            } else {
                ad.f(this, this.p, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, 0), 1001);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, f25584a, false, 23995).f1422a) {
            return;
        }
        super.onResume();
        if (this.v && (this.y || !this.r.t())) {
            E();
        }
        this.w.d(this.s);
        this.w.i(getContext());
        com.xunmeng.pinduoduo.wallet.common.ocr.c.b bVar = this.t;
        if (bVar != null) {
            bVar.f();
        }
        if (this.w.v() > 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075HX", "0");
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.ocr.c.b bVar2 = this.t;
        if (bVar2 != null) {
            bVar2.b(this.r, this.s);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, f25584a, false, 23997).f1422a) {
            return;
        }
        super.onStop();
        this.v = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(com.xunmeng.pinduoduo.wallet.common.ocr.a.a aVar) {
        CameraMaskView cameraMaskView;
        if (!com.xunmeng.pinduoduo.wallet.common.util.n.e("DDPay.CardCameraFragmentV3", "onOcrDetectResult", this)) {
            return;
        }
        if (aVar != null && aVar.l()) {
            if (this.r != null && (cameraMaskView = this.s) != null) {
                this.r.O(cameraMaskView.getDetectArea(), this.s.getWidth(), this.s.getHeight(), 0L);
            }
        } else if (aVar != null && aVar.f25591a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Id", "0");
            ad.e(this, aVar, 1001);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return true;
    }
}
