package com.xunmeng.pinduoduo.pisces.d;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.androidcamera.t;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pisces.widget.CameraFocusView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public t f19287a;
    public boolean b;
    public boolean c;
    public ScaleGestureDetector d;
    public float e;
    public Float f;
    public Float g;
    public ViewGroup h;
    public List<View> i;
    public PddHandler j;
    public InterfaceC0781a k;
    private ScaleGestureDetector.OnScaleGestureListener o;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pisces.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0781a {
        void a();
    }

    static /* synthetic */ float n(a aVar, float f) {
        float f2 = aVar.e * f;
        aVar.e = f2;
        return f2;
    }

    private void p() {
        List<View> list;
        if (this.h != null && (list = this.i) != null && l.u(list) > 0) {
            Iterator V = l.V(this.i);
            while (V.hasNext()) {
                this.h.removeView((View) V.next());
                V.remove();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073bq", "0");
            }
        }
    }

    public void l(final Context context, View view, ViewGroup viewGroup) {
        this.h = viewGroup;
        this.d = new ScaleGestureDetector(context, this.o);
        if (view == null) {
            return;
        }
        this.g = Float.valueOf(this.f19287a.S());
        this.f = Float.valueOf(this.f19287a.T());
        this.c = true;
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.pisces.d.a.3

            /* renamed from: a  reason: collision with root package name */
            float f19290a = 0.0f;
            boolean b = false;
            boolean c = false;
            boolean d = false;
            boolean e = false;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                a.this.d.onTouchEvent(motionEvent);
                boolean z = false;
                this.c = false;
                if (!a.this.b && motionEvent.getPointerCount() <= 1) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                if (Math.abs(motionEvent.getX() - this.f19290a) > 5.0f) {
                                    z = true;
                                }
                                this.b = z;
                            }
                        } else {
                            if (!this.d && !this.b && !aa.b(300L)) {
                                if (a.this.k != null) {
                                    a.this.k.a();
                                }
                                a.this.m(context, motionEvent.getX(), motionEvent.getY());
                                a.this.f19287a.N(motionEvent.getX(), motionEvent.getY(), ScreenUtil.getDisplayWidth(context), ScreenUtil.getDisplayHeight(context));
                            }
                            this.e = false;
                        }
                    } else {
                        this.b = false;
                        this.d = false;
                        this.f19290a = motionEvent.getX();
                    }
                    return this.c;
                }
                if (a.this.b) {
                    this.e = true;
                }
                if (this.e) {
                    return true;
                }
                if (motionEvent.getAction() != 6 && motionEvent.getAction() != 262) {
                    z = true;
                }
                this.d = z;
                return true;
            }
        });
    }

    public void m(Context context, final float f, final float f2) {
        final CameraFocusView cameraFocusView = new CameraFocusView(context);
        cameraFocusView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cameraFocusView.measure(0, 0);
        cameraFocusView.setX(f - ScreenUtil.dip2px(70.0f));
        cameraFocusView.setY(f2 - ScreenUtil.dip2px(70.0f));
        p();
        if (this.j.hasMessages(1)) {
            this.j.removeMessages(1);
        }
        this.h.addView(cameraFocusView);
        cameraFocusView.setListener(new CameraFocusView.a() { // from class: com.xunmeng.pinduoduo.pisces.d.a.4
            @Override // com.xunmeng.pinduoduo.pisces.widget.CameraFocusView.a
            public void e() {
                a.this.i.add(cameraFocusView);
                Message obtainMessage = a.this.j.obtainMessage("CameraFocusHelper#focus", 1);
                obtainMessage.obj = cameraFocusView;
                a.this.j.sendMessageDelayed("focusAnimate", obtainMessage, 800L);
            }

            @Override // com.xunmeng.pinduoduo.pisces.widget.CameraFocusView.a
            public void f(int i) {
                cameraFocusView.measure(0, 0);
                float f3 = i;
                cameraFocusView.setX(f - f3);
                cameraFocusView.setY(f2 - f3);
            }
        });
        cameraFocusView.a();
    }

    public a(t tVar) {
        Float valueOf = Float.valueOf(1.0f);
        this.e = 1.0f;
        this.f = valueOf;
        this.g = valueOf;
        this.i = new ArrayList();
        this.j = ThreadPool.getInstance().newMainHandler(ThreadBiz.PXQ, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.pisces.d.a.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (message.what == 1 && (message.obj instanceof CameraFocusView) && a.this.h != null) {
                    View view = (View) message.obj;
                    a.this.h.removeView(view);
                    a.this.i.remove(view);
                }
            }
        });
        this.o = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.xunmeng.pinduoduo.pisces.d.a.2
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                if (!a.this.c) {
                    return true;
                }
                if (a.this.g == null || p.d(a.this.g) == 1.0f) {
                    a aVar = a.this;
                    aVar.g = Float.valueOf(aVar.f19287a.S());
                }
                if (a.this.f == null) {
                    a aVar2 = a.this;
                    aVar2.f = Float.valueOf(aVar2.f19287a.T());
                }
                PLog.logI("CameraFocusHelper", "onScale maxScale is " + a.this.g + ", minScale is " + a.this.f, "0");
                if (a.this.g == null) {
                    return true;
                }
                a.n(a.this, scaleGestureDetector.getScaleFactor());
                if (a.this.e < p.d(a.this.f)) {
                    a aVar3 = a.this;
                    aVar3.e = p.d(aVar3.f);
                } else if (a.this.e > p.d(a.this.g)) {
                    a aVar4 = a.this;
                    aVar4.e = p.d(aVar4.g);
                }
                PLog.logI("CameraFocusHelper", "onScale maxScale is " + a.this.g + ", minScale is " + a.this.f + ", scaleFactor is " + a.this.e, "0");
                a.this.f19287a.R(a.this.e);
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                a.this.b = true;
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
                a.this.b = false;
            }
        };
        this.f19287a = tVar;
    }
}
