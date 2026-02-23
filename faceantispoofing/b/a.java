package com.xunmeng.pinduoduo.faceantispoofing.b;

import android.content.Context;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener;
import com.xunmeng.pdd_av_foundation.androidcamera.preview.SurfaceRenderView;
import com.xunmeng.pdd_av_foundation.androidcamera.t;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pdd_av_foundation.androidcamera.c.e, CameraOpenListener {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pdd_av_foundation.androidcamera.g f14877a;
    private final t i;
    private InterfaceC0634a j;
    private int k;
    private boolean l;
    private final Size m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.faceantispoofing.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0634a {
        void a(int i, int i2);

        void b(int i);

        void c(int i);

        void d(byte[] bArr, int i, int i2, int i3, int i4);
    }

    public void b() {
        this.i.f(this);
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.c.e
    public void c(byte[] bArr, int i, int i2, int i3, int i4) {
        InterfaceC0634a interfaceC0634a;
        if (bArr == null) {
            int i5 = this.k + 1;
            this.k = i5;
            if (i5 > 5 && !this.l && (interfaceC0634a = this.j) != null) {
                this.l = true;
                interfaceC0634a.b(10013);
                return;
            }
            return;
        }
        this.k = 0;
        InterfaceC0634a interfaceC0634a2 = this.j;
        if (interfaceC0634a2 != null) {
            interfaceC0634a2.d(bArr, i, i2, i3, i4);
        }
    }

    public View d() {
        View ax = this.f14877a.ax();
        if (ax instanceof SurfaceRenderView) {
            ((SurfaceRenderView) ax).setPreLimitRatio(this.m);
        }
        return ax;
    }

    public void e() {
        this.f14877a.aL();
    }

    public void f() {
        this.f14877a.aM();
    }

    public void g() {
        this.f14877a.aO();
        t tVar = this.i;
        if (tVar != null) {
            tVar.h();
        }
    }

    public void h() {
        this.f14877a.aP();
        this.j = null;
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
    public void onCameraOpenError(int i) {
        Logger.logE("FaceAntiSpoofing.CameraUtil", "camera open error: " + i, "0");
        InterfaceC0634a interfaceC0634a = this.j;
        if (interfaceC0634a != null) {
            interfaceC0634a.c(i);
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
    public void onCameraOpened() {
        Size z = this.i.z();
        Logger.logI("FaceAntiSpoofing.CameraUtil", "current fps: " + this.i.x(), "0");
        Logger.logI("FaceAntiSpoofing.CameraUtil", "preview size: " + z, "0");
        InterfaceC0634a interfaceC0634a = this.j;
        if (interfaceC0634a != null) {
            interfaceC0634a.a(z.getHeight(), z.getWidth());
        }
    }

    public a(Context context, InterfaceC0634a interfaceC0634a, int i, int i2, int i3) {
        this.j = interfaceC0634a;
        Size size = new Size(i2, i3);
        this.m = size;
        com.xunmeng.pdd_av_foundation.androidcamera.g ag = com.xunmeng.pdd_av_foundation.androidcamera.g.ag(context, com.xunmeng.pdd_av_foundation.androidcamera.config.g.f().g(false).h(true).m());
        this.f14877a = ag;
        ag.aT("face_anti_spoofing");
        ag.aU(this);
        Logger.logI("FaceAntiSpoofing.CameraUtil", "ab camera api policy: " + i, "0");
        t d = t.d(context, com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().r(i).o(15).q(false).t(size).s(1).A());
        this.i = d;
        ag.aw(d);
    }
}
