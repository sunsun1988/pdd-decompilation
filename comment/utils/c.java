package com.xunmeng.pinduoduo.comment.utils;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.androidcamera.ICapture;
import com.xunmeng.pdd_av_foundation.androidcamera.IEffectManager;
import com.xunmeng.pdd_av_foundation.androidcamera.IRecorder;
import com.xunmeng.pdd_av_foundation.androidcamera.config.PictureConfig;
import com.xunmeng.pdd_av_foundation.androidcamera.config.VideoConfig;
import com.xunmeng.pdd_av_foundation.androidcamera.config.g;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener;
import com.xunmeng.pdd_av_foundation.androidcamera.preview.SurfaceRenderView;
import com.xunmeng.pdd_av_foundation.androidcamera.sdk.AudioRecordMode;
import com.xunmeng.pdd_av_foundation.androidcamera.t;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.filter.FilterModel;
import com.xunmeng.pdd_av_foundation.pdd_media_core_api.x;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.pdd_av_foundation.androidcamera.listener.e {
    public static com.android.efix.a b;
    private com.xunmeng.pdd_av_foundation.androidcamera.g aa;
    private t ab;
    private IRecorder ac;
    private ICapture ad;
    private IEffectManager ae;
    private final com.xunmeng.pinduoduo.comment.model.b af;
    private final boolean ai;
    private boolean aj;
    private final com.xunmeng.pdd_av_foundation.androidcamera.listener.b ak;
    public boolean c;
    public boolean e;
    public com.xunmeng.pinduoduo.comment.manager.a f;
    public long g;
    public final com.xunmeng.pinduoduo.comment.h.b h;
    public final Context i;
    public boolean j;
    public boolean k;
    private final String Z = "CameraSource";
    public boolean d = true;
    private final boolean ag = com.xunmeng.pinduoduo.comment.utils.a.i();
    private final boolean ah = com.xunmeng.pinduoduo.comment.utils.a.G();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void e();

        void f();
    }

    private void al() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, b, false, 21718).f1422a) {
            return;
        }
        g.a f = com.xunmeng.pdd_av_foundation.androidcamera.config.g.f();
        if (Build.VERSION.SDK_INT > 22 && com.xunmeng.pinduoduo.comment.utils.a.k()) {
            f.g(true).i(true);
        } else {
            f.g(false).i(false);
        }
        this.aa = com.xunmeng.pdd_av_foundation.androidcamera.g.ag(this.i, f.m());
        if (com.xunmeng.pinduoduo.comment.utils.a.y().contains(Build.MODEL)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073bk", "0");
            i = 1;
        } else {
            i = 0;
        }
        this.ab = t.d(this.i, com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().r(i).z(CommentInfo.CARD_COMMENT).x(true).s(0).t(new Size(this.af.b, this.af.c)).A());
        this.aa.aT(CommentInfo.CARD_COMMENT);
        this.aa.aw(this.ab);
        this.ac = this.aa.ba();
        this.ad = this.aa.bb();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073bx", "0");
    }

    private void am() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 21726).f1422a) {
            return;
        }
        boolean z = Build.VERSION.SDK_INT >= 23;
        Logger.logI("CameraSource", "openFaceDetect: " + z, "0");
        this.aa.aG(z);
    }

    private void an() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 21756).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.comment_base.a.v("call open camera");
        if (this.ab != null) {
            if (this.aj) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073do", "0");
                this.ab.ag(this);
            }
            if (com.xunmeng.pinduoduo.comment.utils.a.ae()) {
                this.aa.aN();
            } else {
                this.aa.aL();
            }
            this.ab.f(new CameraOpenListener() { // from class: com.xunmeng.pinduoduo.comment.utils.c.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f13725a;

                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                public void onCameraOpenError(int i) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13725a, false, 21716).f1422a) {
                        return;
                    }
                    if (c.this.f != null) {
                        c.this.f.d = false;
                    }
                    com.xunmeng.pinduoduo.comment_base.a.v("open camera failed");
                    c.this.h.ak(i);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073bg", "0");
                }

                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                public void onCameraOpened() {
                    if (com.android.efix.d.c(new Object[0], this, f13725a, false, 21713).f1422a) {
                        return;
                    }
                    if (c.this.f != null) {
                        c.this.f.d = true;
                    }
                    c.this.d = false;
                    com.xunmeng.pinduoduo.comment_base.a.v("open camera success");
                    c.this.h.aj();
                    c.this.g = TimeStamp.getRealLocalTimeV2();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073bf", "0");
                }
            });
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dp", "0");
        this.c = false;
        com.xunmeng.pinduoduo.comment.manager.a aVar = this.f;
        if (aVar != null) {
            aVar.d = true;
        }
    }

    private void ao(com.xunmeng.pdd_av_foundation.androidcamera.listener.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, b, false, 21759).f1422a) {
            return;
        }
        this.aa.br(dVar);
    }

    public void A() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 21736).f1422a) {
            return;
        }
        if (q() != null) {
            q().stopEffect();
            q().releaseEffect();
        }
        this.aa.aW(null);
        this.aa.aX(null);
        this.aa.aP();
    }

    public float B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21737);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        t tVar = this.ab;
        if (tVar != null) {
            return tVar.Y().ac();
        }
        return 0.0f;
    }

    public void D(MotionEvent motionEvent, Context context) {
        t tVar;
        if (!com.android.efix.d.c(new Object[]{motionEvent, context}, this, b, false, 21738).f1422a && context != null && (tVar = this.ab) != null) {
            tVar.N(motionEvent.getX(), motionEvent.getY(), ScreenUtil.getDisplayWidth(context), ScreenUtil.getDisplayHeight(context));
        }
    }

    public void E(float f) {
        t tVar;
        if (!com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 21739).f1422a && (tVar = this.ab) != null) {
            tVar.R(f);
        }
    }

    public float F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21740);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        t tVar = this.ab;
        if (tVar != null) {
            return tVar.S();
        }
        return 0.0f;
    }

    public float G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21741);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        t tVar = this.ab;
        if (tVar != null) {
            return tVar.T();
        }
        return 0.0f;
    }

    public void H(float f) {
        if (!com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 21742).f1422a && q() != null) {
            q().setSkinGrindLevel(f);
        }
    }

    public void I(float f) {
        if (!com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 21743).f1422a && q() != null) {
            if (com.xunmeng.pinduoduo.comment.utils.a.ac()) {
                q().setBeautyIntensity(2, f);
            } else {
                q().setWhiteLevel(f);
            }
        }
    }

    public void J(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 21744).f1422a && q() != null) {
            q().setFilterMode(i);
        }
    }

    public void K(float f) {
        if (!com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 21745).f1422a && q() != null) {
            q().setBigEyeIntensity(f);
        }
    }

    public void L(float f) {
        if (!com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 21746).f1422a && q() != null) {
            q().setFaceLiftIntensity(f);
        }
    }

    public void M(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 21747).f1422a && q() != null) {
            q().openFaceLift(z);
        }
    }

    public void N() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 21748).f1422a) {
            return;
        }
        this.aa.aH(true);
    }

    public void O(x xVar) {
        if (com.android.efix.d.c(new Object[]{xVar}, this, b, false, 21749).f1422a) {
            return;
        }
        this.aa.aX(xVar);
    }

    public void P(com.xunmeng.pdd_av_foundation.androidcamera.k.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, b, false, 21750).f1422a) {
            return;
        }
        this.aa.aW(aVar);
    }

    public void Q(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 21751).f1422a && q() != null) {
            q().setEnableBeauty(z);
        }
    }

    public GLSurfaceView R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21752);
        if (c.f1422a) {
            return (GLSurfaceView) c.b;
        }
        return (SurfaceRenderView) this.aa.ax();
    }

    public View S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21753);
        if (c.f1422a) {
            return (View) c.b;
        }
        return this.aa.ax();
    }

    public void T() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 21754).f1422a && this.ah) {
            if (com.xunmeng.pinduoduo.comment.utils.a.ae()) {
                this.aa.aN();
            } else {
                this.aa.aL();
            }
        }
    }

    public void U() {
        com.xunmeng.pinduoduo.comment.manager.a aVar;
        com.xunmeng.pinduoduo.comment.manager.a aVar2;
        if (com.android.efix.d.c(new Object[0], this, b, false, 21755).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.comment.utils.a.H()) {
            if (com.xunmeng.pinduoduo.util.a.c(this.i)) {
                com.xunmeng.pinduoduo.comment_base.a.y("activity_finish");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cm", "0");
                return;
            } else if (!com.xunmeng.pinduoduo.app_status.c.a()) {
                com.xunmeng.pinduoduo.comment_base.a.y("app_at_background");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cw", "0");
                return;
            }
        }
        if (com.xunmeng.pinduoduo.comment.utils.a.I()) {
            if (this.ab == null || ((aVar2 = this.f) != null && aVar2.d)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cQ", "0");
                return;
            }
        } else {
            t tVar = this.ab;
            if (tVar == null || tVar.t() || ((aVar = this.f) != null && aVar.d)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cQ", "0");
                return;
            }
        }
        if (com.xunmeng.pinduoduo.comment.utils.a.j()) {
            Logger.i("CameraSource", new Throwable());
        }
        if (this.ag && !this.d) {
            this.c = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073d1", "0");
            return;
        }
        an();
    }

    public void V() {
        com.xunmeng.pinduoduo.comment.manager.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 21757).f1422a && this.ab != null && (aVar = this.f) != null && aVar.d) {
            if (this.aj) {
                this.ab.ag(null);
            }
            if (this.ag) {
                this.ab.i(this.ak);
            } else {
                this.ab.h();
            }
            this.f.d = false;
            if (q() != null) {
                q().enableSticker(false);
            }
            this.aa.aO();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dC", "0");
        }
    }

    public void W() {
        com.xunmeng.pinduoduo.comment.manager.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 21758).f1422a && this.ab != null && (aVar = this.f) != null && aVar.d) {
            if (this.ah) {
                this.aa.aM();
            }
            if (this.aj) {
                this.ab.ag(null);
            }
            if (this.ag) {
                this.ab.i(this.ak);
            } else {
                this.ab.h();
            }
            this.f.d = false;
            if (q() != null) {
                q().enableSticker(false);
            }
            this.aa.aO();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dC", "0");
        }
    }

    public boolean X() {
        t tVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21760);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.comment.utils.a.D() && (tVar = this.ab) != null && tVar.ao();
    }

    public void Y(FilterModel filterModel) {
        if (!com.android.efix.d.c(new Object[]{filterModel}, this, b, false, 21761).f1422a && q() != null) {
            q().setGeneralFilter(filterModel);
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.e
    public void a(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 21762).f1422a) {
            return;
        }
        Logger.logI("CameraSource", "onDetectDarkLightEnv res = " + i, "0");
        if (!this.ai) {
            return;
        }
        if (i == 1 || i == 2) {
            this.h.be();
            t tVar = this.ab;
            if (tVar != null) {
                tVar.ag(null);
                this.aj = false;
            }
        }
    }

    public boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21717);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        t tVar = this.ab;
        return tVar != null && tVar.A();
    }

    public void m() {
        t tVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 21719).f1422a && (tVar = this.ab) != null) {
            tVar.D(2);
        }
    }

    public void n() {
        t tVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 21721).f1422a && (tVar = this.ab) != null) {
            tVar.D(0);
        }
    }

    public boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21722);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        t tVar = this.ab;
        return tVar != null && tVar.p();
    }

    public IEffectManager q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21728);
        if (c.f1422a) {
            return (IEffectManager) c.b;
        }
        if (this.ae == null) {
            this.ae = this.aa.ak();
        }
        return this.ae;
    }

    public void r(com.xunmeng.pdd_av_foundation.androidcamera.f.b bVar) {
        if (!com.android.efix.d.c(new Object[]{bVar}, this, b, false, 21729).f1422a && q() != null) {
            q().registerEffectEvent(bVar);
        }
    }

    public void s() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 21730).f1422a) {
            return;
        }
        this.ac.stopRecord();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073bQ", "0");
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 21731).f1422a) {
            return;
        }
        try {
            this.ac.forceStopMediaMux();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073bR", "0");
        } catch (Exception e) {
            Logger.i("CameraSource", e);
        }
    }

    public void u(final String str, VideoConfig videoConfig, final a aVar) {
        if (com.android.efix.d.c(new Object[]{str, videoConfig, aVar}, this, b, false, 21732).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.comment_base.a.m(this.g, TimeStamp.getRealLocalTimeV2());
        this.ac.startRecord(AudioRecordMode.SYSTEM_RECORD_MODE, videoConfig, str, new IRecorder.Callback() { // from class: com.xunmeng.pinduoduo.comment.utils.c.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13721a;

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
            public void onRecordError(int i) {
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13721a, false, 21715).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.comment_base.a.r(i);
                aVar.f();
            }

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
            public void onRecorded() {
                if (com.android.efix.d.c(new Object[0], this, f13721a, false, 21712).f1422a) {
                    return;
                }
                aVar.e();
                if (c.this.j) {
                    com.xunmeng.pinduoduo.comment_base.c.e.l(Collections.singletonList(str));
                }
            }

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
            public void onReportFinishInfo(HashMap hashMap, HashMap hashMap2, float f) {
                if (com.android.efix.d.c(new Object[]{hashMap, hashMap2, new Float(f)}, this, f13721a, false, 21727).f1422a) {
                    return;
                }
                com.xunmeng.pdd_av_foundation.androidcamera.e.b(this, hashMap, hashMap2, f);
            }

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
            public void onStarted() {
                if (com.android.efix.d.c(new Object[0], this, f13721a, false, 21720).f1422a) {
                    return;
                }
                com.xunmeng.pdd_av_foundation.androidcamera.e.a(this);
            }
        });
    }

    public void x() {
        t tVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 21733).f1422a && (tVar = this.ab) != null) {
            tVar.l(new CameraSwitchListener() { // from class: com.xunmeng.pinduoduo.comment.utils.c.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f13722a;

                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener
                public void onCameraSwitchError(int i) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13722a, false, 21709).f1422a) {
                        return;
                    }
                    ActivityToastUtil.showActivityToast((Activity) c.this.i, ImString.get(R.string.app_comment_camera_toggle_camera_failed));
                }

                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener
                public void onCameraSwitched(int i) {
                }
            });
        }
    }

    public void y(final com.xunmeng.pinduoduo.comment.h.b bVar, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{bVar, new Integer(i), new Integer(i2)}, this, b, false, 21734).f1422a) {
            return;
        }
        PictureConfig build = PictureConfig.builder().picSavePath(com.xunmeng.pinduoduo.comment_base.c.e.h()).picFormat(0).picSize(new Size(i, i2)).scaleType(2).build();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00073c4", "0");
        this.ad.captureScreen(build, new ICapture.PictureCallback() { // from class: com.xunmeng.pinduoduo.comment.utils.c.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13723a;

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.ICapture.PictureCallback
            public void onPictureFailure(int i3) {
                if (com.android.efix.d.c(new Object[]{new Integer(i3)}, this, f13723a, false, 21714).f1422a) {
                    return;
                }
                bVar.bd();
            }

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.ICapture.PictureCallback
            public void onPictureSuccess(final String str) {
                if (com.android.efix.d.c(new Object[]{str}, this, f13723a, false, 21711).f1422a) {
                    return;
                }
                Logger.logD("CameraSource", "takePicture. picture saved path: " + str, "0");
                ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "CameraSource#onPictureSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.utils.c.4.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f13724a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f13724a, false, 21710).f1422a) {
                            return;
                        }
                        bVar.bb(str);
                    }
                });
            }
        });
    }

    public float z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21735);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        return this.aa.bt();
    }

    public c(com.xunmeng.pinduoduo.comment.h.b bVar, Context context, com.xunmeng.pinduoduo.comment.manager.a aVar, com.xunmeng.pdd_av_foundation.androidcamera.listener.d dVar) {
        boolean T = com.xunmeng.pinduoduo.comment.utils.a.T();
        this.ai = T;
        this.ak = new com.xunmeng.pdd_av_foundation.androidcamera.listener.b() { // from class: com.xunmeng.pinduoduo.comment.utils.c.1
            public static com.android.efix.a b;

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.b
            public void a() {
                if (com.android.efix.d.c(new Object[0], this, b, false, 21708).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073bj", "0");
                c.this.d = true;
                if (c.this.c && !c.this.e && com.xunmeng.pinduoduo.util.a.f().b != 0) {
                    c.this.U();
                }
            }
        };
        this.af = com.xunmeng.pinduoduo.comment.model.b.d();
        this.i = context;
        this.h = bVar;
        this.f = aVar;
        al();
        am();
        ao(dVar);
        if (T) {
            if (com.xunmeng.pinduoduo.comment.utils.a.U()) {
                if (DateUtil.isToday(com.xunmeng.pinduoduo.comment.k.a.C())) {
                    if (com.xunmeng.pinduoduo.comment.k.a.E() >= com.xunmeng.pinduoduo.aop_defensor.p.b(com.xunmeng.pinduoduo.comment.utils.a.V())) {
                        this.aj = false;
                        return;
                    } else {
                        this.aj = true;
                        return;
                    }
                }
                com.xunmeng.pinduoduo.comment.k.a.D(0);
                this.aj = true;
                return;
            }
            this.aj = !DateUtil.isToday(com.xunmeng.pinduoduo.comment.k.a.C());
        }
    }

    public void o(boolean z) {
        this.e = z;
    }

    public void v(boolean z) {
        this.j = z;
    }

    public void w(a aVar) {
    }

    public boolean C() {
        return true;
    }
}
