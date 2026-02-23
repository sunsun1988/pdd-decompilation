package com.xunmeng.pinduoduo.chat.camera;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.androidcamera.ICapture;
import com.xunmeng.pdd_av_foundation.androidcamera.IRecorder;
import com.xunmeng.pdd_av_foundation.androidcamera.c.a;
import com.xunmeng.pdd_av_foundation.androidcamera.config.PictureConfig;
import com.xunmeng.pdd_av_foundation.androidcamera.config.VideoConfig;
import com.xunmeng.pdd_av_foundation.androidcamera.j.a;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener;
import com.xunmeng.pdd_av_foundation.androidcamera.sdk.AudioRecordMode;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    private com.xunmeng.pinduoduo.chat.camera.c.a A;
    private IRecorder B;
    private ICapture C;
    private View D;
    private Size G;
    private Size J;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h f9742a;
    private com.xunmeng.pdd_av_foundation.androidcamera.t y;
    private com.xunmeng.pdd_av_foundation.androidcamera.g z;
    private boolean E = false;
    private boolean F = false;
    private com.xunmeng.pdd_av_foundation.androidcamera.listener.j H = new com.xunmeng.pdd_av_foundation.androidcamera.listener.j() { // from class: com.xunmeng.pinduoduo.chat.camera.g.1
        @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.j
        public void af(com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.g gVar) {
            if (gVar instanceof com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h) {
                com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h hVar = (com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h) gVar;
                if (hVar.k() != null) {
                    g.this.f9742a = hVar;
                }
            }
        }
    };
    private com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean> I = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.camera.g$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements CameraOpenListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.arch.foundation.a.a f9744a;

        AnonymousClass2(com.xunmeng.pinduoduo.arch.foundation.a.a aVar) {
            this.f9744a = aVar;
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
        public void onCameraOpenError(final int i) {
            g.this.v(this.f9744a, new com.xunmeng.pinduoduo.arch.foundation.a.a(i) { // from class: com.xunmeng.pinduoduo.chat.camera.l
                private final int b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.arch.foundation.a.a) obj).a(Integer.valueOf(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = i;
                }
            });
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
        public void onCameraOpened() {
            g.this.v(this.f9744a, k.b);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.camera.g$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements CameraSwitchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.arch.foundation.a.a f9745a;

        AnonymousClass3(com.xunmeng.pinduoduo.arch.foundation.a.a aVar) {
            this.f9745a = aVar;
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener
        public void onCameraSwitchError(int i) {
            g.this.v(this.f9745a, n.b);
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener
        public void onCameraSwitched(int i) {
            g.this.v(this.f9745a, m.b);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.camera.g$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 implements ICapture.PictureCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pdd_av_foundation.androidcamera.l.b f9746a;

        AnonymousClass4(com.xunmeng.pdd_av_foundation.androidcamera.l.b bVar) {
            this.f9746a = bVar;
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.ICapture.PictureCallback
        public void onPictureFailure(int i) {
            g.this.v(this.f9746a, p.b);
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.ICapture.PictureCallback
        public void onPictureSuccess(final String str) {
            g.this.v(this.f9746a, new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.chat.camera.o
                private final String b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pdd_av_foundation.androidcamera.l.b) obj).c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = str;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.camera.g$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass5 implements IRecorder.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0211a f9747a;

        AnonymousClass5(a.InterfaceC0211a interfaceC0211a) {
            this.f9747a = interfaceC0211a;
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
        public void onRecordError(int i) {
            g.this.v(this.f9747a, r.b);
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
        public void onRecorded() {
            g.this.v(this.f9747a, q.b);
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
        public void onReportFinishInfo(HashMap hashMap, HashMap hashMap2, float f) {
            com.xunmeng.pdd_av_foundation.androidcamera.e.b(this, hashMap, hashMap2, f);
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRecorder.Callback
        public void onStarted() {
            com.xunmeng.pdd_av_foundation.androidcamera.e.a(this);
        }
    }

    public void f(com.xunmeng.pinduoduo.arch.foundation.a.a<Integer> aVar) {
        this.I = null;
        if (this.y != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072T6", "0");
            this.y.f(new AnonymousClass2(aVar));
        }
    }

    public void b() {
        com.xunmeng.pdd_av_foundation.androidcamera.g gVar = this.z;
        if (gVar != null) {
            gVar.aP();
            this.y = null;
            this.z = null;
            this.B = null;
        }
    }

    public void c(ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        com.xunmeng.pdd_av_foundation.androidcamera.g gVar = this.z;
        if (gVar != null) {
            View ax = gVar.ax();
            this.D = ax;
            if (ax != null && ax.getParent() != null) {
                ((ViewGroup) this.D.getParent()).removeView(this.D);
            }
            viewGroup.addView(this.D, 0, layoutParams);
        }
    }

    public int d() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            return tVar.s();
        }
        return -1;
    }

    public void e(a.C0209a<float[]> c0209a, float[] fArr) {
        Size z;
        if (this.y != null && c0209a == com.xunmeng.pdd_av_foundation.androidcamera.c.a.f3139a && (z = this.y.z()) != null) {
            this.y.N(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1), z.getWidth(), z.getHeight());
        }
    }

    public boolean g() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            return tVar.A();
        }
        return false;
    }

    public boolean h() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            return tVar.v();
        }
        return false;
    }

    public void i(com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean> aVar) {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            tVar.l(new AnonymousClass3(aVar));
        }
    }

    public void j() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            tVar.h();
        }
    }

    public void k() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            int K = tVar.K();
            if (K != 2 && K != 1) {
                this.y.D(2);
            } else {
                this.y.D(0);
            }
        }
    }

    public void l(boolean z) {
        int i;
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null && tVar.A()) {
            com.xunmeng.pdd_av_foundation.androidcamera.t tVar2 = this.y;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            tVar2.D(i);
        }
    }

    public boolean m() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar != null) {
            return tVar.p();
        }
        return false;
    }

    public boolean n() {
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.y;
        if (tVar == null) {
            return false;
        }
        int K = tVar.K();
        PLog.logI("chat_camera_CameraDelegate", "mode: %s", "0", Integer.valueOf(K));
        if (K != 1 && K != 2) {
            return false;
        }
        return true;
    }

    public void o(String str, com.xunmeng.pdd_av_foundation.androidcamera.l.b bVar) {
        com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h hVar = this.f9742a;
        if (hVar != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ty", "0");
            byte[] bArr = new byte[this.A.f9739a * this.A.b * 4];
            com.xunmeng.pdd_av_foundation.pdd_media_core.b.b.a(hVar.k(), bArr, hVar.i(), hVar.j(), this.A.f9739a, this.A.b, 0, hVar.h(), false);
            Bitmap createBitmap = Bitmap.createBitmap(this.A.f9739a, this.A.b, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
            final String c = com.xunmeng.pinduoduo.chat.camera.b.c.c(createBitmap, str);
            if (new File(c).length() <= 0) {
                v(bVar, h.b);
                return;
            } else {
                v(bVar, new com.xunmeng.pinduoduo.arch.foundation.a.a(c) { // from class: com.xunmeng.pinduoduo.chat.camera.i
                    private final String b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((com.xunmeng.pdd_av_foundation.androidcamera.l.b) obj).c(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = c;
                    }
                });
                return;
            }
        }
        ICapture iCapture = this.C;
        if (iCapture != null) {
            iCapture.captureScreen(PictureConfig.builder().picSavePath(str).picSize(new Size(this.A.f9739a, this.A.b)).build(), new AnonymousClass4(bVar));
        }
    }

    public void p(int i) {
        View view = this.D;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public void q(String str, VideoConfig videoConfig, a.InterfaceC0211a interfaceC0211a, boolean z) throws IOException {
        AudioRecordMode audioRecordMode;
        if (this.B != null) {
            this.J = videoConfig.getVideoSize();
            if (z) {
                audioRecordMode = AudioRecordMode.SYSTEM_RECORD_MODE;
            } else {
                audioRecordMode = AudioRecordMode.NO_AUDIO_MODE;
            }
            this.B.startRecord(audioRecordMode, videoConfig, str, new AnonymousClass5(interfaceC0211a));
        }
    }

    public void r() {
        IRecorder iRecorder = this.B;
        if (iRecorder != null) {
            iRecorder.stopRecord();
        }
    }

    public boolean s() {
        IRecorder iRecorder = this.B;
        if (iRecorder != null) {
            return iRecorder.isRecording();
        }
        return false;
    }

    public void t(View.OnTouchListener onTouchListener) {
        View view = this.D;
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
        }
    }

    public void u() {
        IRecorder iRecorder = this.B;
        if (iRecorder != null) {
            iRecorder.forceStopMediaMux();
        }
    }

    public <T> void v(final T t, final com.xunmeng.pinduoduo.arch.foundation.a.a<T> aVar) {
        if (t == null) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            aVar.a(t);
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("cameraDelegate#invokeUI", new Runnable(aVar, t) { // from class: com.xunmeng.pinduoduo.chat.camera.j

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.arch.foundation.a.a f9748a;
                private final Object b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9748a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9748a = aVar;
                    this.b = t;
                }
            });
        }
    }

    public g(Activity activity) {
        com.xunmeng.pdd_av_foundation.androidcamera.config.g m;
        this.A = new com.xunmeng.pinduoduo.chat.camera.c.a(activity);
        if (com.xunmeng.pinduoduo.chat.camera.b.a.e()) {
            m = com.xunmeng.pdd_av_foundation.androidcamera.config.g.f().g(false).h(true).m();
        } else {
            m = com.xunmeng.pdd_av_foundation.androidcamera.config.g.f().g(false).m();
        }
        this.z = com.xunmeng.pdd_av_foundation.androidcamera.g.ag(activity, m);
        this.G = new Size(this.A.f9739a, this.A.b);
        this.y = com.xunmeng.pdd_av_foundation.androidcamera.t.d(activity, com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().s(0).t(this.G).A());
        this.z.aT("app_chat");
        this.z.aw(this.y);
        this.B = this.z.ba();
        this.C = this.z.bb();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072SC", "0");
    }
}
