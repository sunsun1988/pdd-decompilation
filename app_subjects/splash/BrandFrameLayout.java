package com.xunmeng.pinduoduo.app_subjects.splash;

import android.content.Context;
import android.os.Message;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BrandFrameLayout extends FrameLayout {
    private Interpolator A;
    private VelocityTracker B;
    private PddHandler C;
    private Runnable D;
    private View.OnClickListener E;
    private View n;
    private TextView o;
    private View p;
    private TextView q;
    private float r;
    private float s;
    private float t;
    private float u;
    private int v;
    private b w;
    private Scroller x;
    private int y;
    private int z;

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        c(3);
        int scrollY = this.n.getScrollY();
        L(scrollY, this.v - scrollY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i) {
        c(3);
        int scrollY = this.n.getScrollY();
        M(scrollY, this.v - scrollY, i);
    }

    private void F(boolean z) {
        if (this.p.getVisibility() == 8) {
            return;
        }
        if (z) {
            l.T(this.p, 0);
        } else {
            l.T(this.p, 4);
        }
    }

    private void G(String str) {
        if (!TextUtils.equals(this.q.getText().toString(), str)) {
            l.O(this.q, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        int b;
        Object tag = this.o.getTag();
        if (tag == null) {
            b = this.w.j();
        } else {
            b = p.b((Integer) tag);
        }
        if (b == 0) {
            this.o.setVisibility(8);
            c(3);
            int scrollY = this.n.getScrollY();
            M(scrollY, this.v - scrollY, 1000);
            return;
        }
        TextView textView = this.o;
        l.O(textView, b + " 秒关闭");
        this.o.setTag(Integer.valueOf(b + (-1)));
        this.C.sendEmptyMessageDelayed("BrandFrameLayout#startCountDown", 2, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        G("正在刷新");
        this.w.h();
        this.C.sendEmptyMessageDelayed("BrandFrameLayout#doRefresh", 1, 3000L);
    }

    private void M(int i, int i2, int i3) {
        PLog.logI("PddHome.BrandFrameLayout", "scroll start=" + i + " dy=" + i2 + " duration=" + i3, "0");
        this.x.startScroll(0, i, 0, i2, i3);
        u.m(this, this.D);
    }

    private void O() {
        this.r = -1.0f;
        this.s = -1.0f;
        this.t = -1.0f;
        this.u = -1.0f;
    }

    private void P() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_el_sn", "276064");
        EventTrackSafetyUtils.trackEvent(getContext(), EventStat.Event.GENERAL_IMPR, hashMap);
    }

    public void a() {
        b bVar = this.w;
        if (bVar != null && bVar.g()) {
            this.o.setVisibility(0);
            c(7);
            int scrollY = this.n.getScrollY();
            M(scrollY, (-this.w.i()) - scrollY, 1000);
            H();
        }
    }

    public void b() {
        if (this.C.hasMessages(1)) {
            this.C.removeMessages(1);
        }
        if (this.y == 6) {
            G("刷新成功");
            I();
        }
    }

    public void c(int i) {
        this.y = i;
        PLog.logI("PddHome.BrandFrameLayout", "state switch to " + i, "0");
        int i2 = this.y;
        if (i2 == 1) {
            F(false);
        } else if (i2 == 0) {
            F(true);
            G(com.pushsdk.a.d);
            int scrollY = this.n.getScrollY();
            int i3 = this.v;
            if (scrollY != i3) {
                this.n.setScrollY(i3);
            }
            O();
        } else if (i2 == 7) {
            F(false);
            G(com.pushsdk.a.d);
        } else if (i2 == 3) {
            this.o.setVisibility(8);
        } else if (i == 4) {
            P();
        }
    }

    public BrandFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = -1.0f;
        this.s = -1.0f;
        this.t = -1.0f;
        this.u = -1.0f;
        this.v = 0;
        this.y = 0;
        this.A = new DecelerateInterpolator();
        this.B = VelocityTracker.obtain();
        this.C = ThreadPool.getInstance().newMainHandler(ThreadBiz.Subjects, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                int i = message.what;
                if (i != 1) {
                    if (i == 2 && BrandFrameLayout.this.o.getVisibility() == 0) {
                        BrandFrameLayout.this.H();
                    }
                } else if (BrandFrameLayout.this.y == 6) {
                    BrandFrameLayout.this.I();
                }
            }
        });
        this.D = new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.2
            @Override // java.lang.Runnable
            public void run() {
                if (BrandFrameLayout.this.x.computeScrollOffset()) {
                    BrandFrameLayout.this.n.setScrollY(BrandFrameLayout.this.x.getCurrY());
                    BrandFrameLayout brandFrameLayout = BrandFrameLayout.this;
                    u.m(brandFrameLayout, brandFrameLayout.D);
                    return;
                }
                int i = BrandFrameLayout.this.y;
                if (i != 3) {
                    if (i != 5) {
                        if (i == 7) {
                            BrandFrameLayout.this.c(4);
                            return;
                        }
                        return;
                    }
                    BrandFrameLayout.this.c(6);
                    BrandFrameLayout.this.K();
                    return;
                }
                BrandFrameLayout.this.c(0);
            }
        };
        this.E = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view == BrandFrameLayout.this.o) {
                    if (BrandFrameLayout.this.C.hasMessages(2)) {
                        BrandFrameLayout.this.C.removeMessages(2);
                    }
                    BrandFrameLayout.this.o.setVisibility(8);
                    BrandFrameLayout.this.J(500);
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "page_el_sn", "276063");
                    EventTrackSafetyUtils.trackEvent(view.getContext(), EventStat.Event.GENERAL_CLICK, hashMap);
                }
            }
        };
    }

    public BrandFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = -1.0f;
        this.s = -1.0f;
        this.t = -1.0f;
        this.u = -1.0f;
        this.v = 0;
        this.y = 0;
        this.A = new DecelerateInterpolator();
        this.B = VelocityTracker.obtain();
        this.C = ThreadPool.getInstance().newMainHandler(ThreadBiz.Subjects, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2 && BrandFrameLayout.this.o.getVisibility() == 0) {
                        BrandFrameLayout.this.H();
                    }
                } else if (BrandFrameLayout.this.y == 6) {
                    BrandFrameLayout.this.I();
                }
            }
        });
        this.D = new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.2
            @Override // java.lang.Runnable
            public void run() {
                if (BrandFrameLayout.this.x.computeScrollOffset()) {
                    BrandFrameLayout.this.n.setScrollY(BrandFrameLayout.this.x.getCurrY());
                    BrandFrameLayout brandFrameLayout = BrandFrameLayout.this;
                    u.m(brandFrameLayout, brandFrameLayout.D);
                    return;
                }
                int i2 = BrandFrameLayout.this.y;
                if (i2 != 3) {
                    if (i2 != 5) {
                        if (i2 == 7) {
                            BrandFrameLayout.this.c(4);
                            return;
                        }
                        return;
                    }
                    BrandFrameLayout.this.c(6);
                    BrandFrameLayout.this.K();
                    return;
                }
                BrandFrameLayout.this.c(0);
            }
        };
        this.E = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view == BrandFrameLayout.this.o) {
                    if (BrandFrameLayout.this.C.hasMessages(2)) {
                        BrandFrameLayout.this.C.removeMessages(2);
                    }
                    BrandFrameLayout.this.o.setVisibility(8);
                    BrandFrameLayout.this.J(500);
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "page_el_sn", "276063");
                    EventTrackSafetyUtils.trackEvent(view.getContext(), EventStat.Event.GENERAL_CLICK, hashMap);
                }
            }
        };
    }

    private void L(int i, int i2) {
        int abs = Math.abs(i2) / 1;
        if (abs < 300) {
            abs = CommandConfig.VIDEO_DUMP;
        } else if (abs > 500) {
            abs = 500;
        }
        M(i, i2, abs);
    }

    private void N(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.dispatchTouchEvent(obtain);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        b bVar = this.w;
        if (bVar != null && bVar.g()) {
            this.B.addMovement(motionEvent);
            boolean z = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.n.setScrollY(this.v);
                            c(0);
                            N(motionEvent);
                            O();
                        }
                    } else {
                        if (this.s == -1.0f) {
                            this.r = x;
                            this.s = y;
                            this.t = x;
                            this.u = y;
                        }
                        int i = this.y;
                        if (i == 2) {
                            return super.dispatchTouchEvent(motionEvent);
                        }
                        if (i == 0) {
                            int i2 = (int) (y - this.s);
                            int abs = Math.abs((int) (x - this.r));
                            int abs2 = Math.abs(i2);
                            if (i2 >= 0 && i2 < this.z) {
                                z = true;
                            } else {
                                int i3 = this.z;
                                if (i2 >= i3 && abs2 > abs) {
                                    c(1);
                                    return true;
                                } else if (abs > i3 && abs > abs2) {
                                    c(2);
                                }
                            }
                        } else if (i == 4) {
                            int i4 = (int) (x - this.r);
                            int i5 = (int) (y - this.s);
                            int abs3 = Math.abs(i4);
                            int abs4 = Math.abs(i5);
                            if (i5 < 0 && abs4 > this.z * 5 && abs4 > abs3) {
                                if (this.C.hasMessages(1)) {
                                    this.C.removeMessages(1);
                                }
                                c(3);
                                M(this.n.getScrollY(), this.v - this.n.getScrollY(), 500);
                            }
                            return true;
                        } else if (i == 1) {
                            int i6 = (int) (y - this.u);
                            int scrollY = this.v - this.n.getScrollY();
                            if (i6 != 0 && scrollY < this.w.i()) {
                                int interpolation = (int) (i6 * (1.0f - this.A.getInterpolation((scrollY * 1.0f) / this.w.i())));
                                if (interpolation == 0) {
                                    if (i6 > 0) {
                                        interpolation = 1;
                                    } else {
                                        interpolation = -1;
                                    }
                                }
                                int i7 = scrollY + interpolation;
                                if (i7 > this.w.i()) {
                                    interpolation = this.w.i() - scrollY;
                                } else if (i7 < 0) {
                                    interpolation = 0;
                                }
                                if (interpolation != 0) {
                                    this.n.scrollBy(0, -interpolation);
                                }
                            }
                            if (scrollY >= a.f7950a && scrollY <= a.b) {
                                G("松开刷新");
                            } else {
                                G(com.pushsdk.a.d);
                            }
                            this.t = x;
                            this.u = y;
                            return true;
                        } else if (i != 3 && i != 5 && i != 7 && i != 6) {
                            this.t = x;
                            this.u = y;
                        } else {
                            if (Math.abs(y - this.s) < this.z * 2) {
                                int i8 = (Math.abs(x - this.r) > (this.z * 2) ? 1 : (Math.abs(x - this.r) == (this.z * 2) ? 0 : -1));
                            }
                            return true;
                        }
                    }
                } else {
                    O();
                    int i9 = this.y;
                    if (i9 == 1) {
                        int scrollY2 = this.n.getScrollY();
                        int i10 = this.v - scrollY2;
                        if (i10 < a.f7950a) {
                            c(3);
                            L(scrollY2, this.v - scrollY2);
                        } else if (i10 >= a.f7950a && i10 < a.b) {
                            c(5);
                            L(scrollY2, (this.v - a.f7950a) - scrollY2);
                        } else if (i10 >= a.b && i10 < this.w.i()) {
                            this.B.computeCurrentVelocity(1000);
                            if (this.B.getYVelocity() >= -20.0f) {
                                c(7);
                                L(scrollY2, (this.v - this.w.i()) - scrollY2);
                            } else {
                                c(3);
                                L(scrollY2, this.v - scrollY2);
                            }
                        } else if (i10 >= this.w.i()) {
                            c(4);
                        }
                        N(motionEvent);
                        return true;
                    } else if (i9 != 3) {
                        if (i9 == 2) {
                            c(0);
                        }
                    } else {
                        N(motionEvent);
                        return true;
                    }
                }
            } else {
                this.r = x;
                this.s = y;
                this.t = x;
                this.u = y;
            }
            if (z) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        int i11 = this.y;
        if (i11 != 3 && i11 != 5 && i11 != 7 && i11 != 6) {
            O();
            return super.dispatchTouchEvent(motionEvent);
        } else if (action == 2 && (Math.abs(y - this.s) >= this.z * 2 || Math.abs(x - this.r) >= this.z * 2)) {
            N(motionEvent);
            return true;
        } else {
            if (action != 0) {
                if (action == 1 || action == 3) {
                    O();
                }
            } else {
                this.r = x;
                this.s = y;
                this.t = x;
                this.u = y;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.x = new Scroller(getContext(), this.A);
        this.n = findViewById(R.id.pdd_res_0x7f0902a8);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0902a3);
        this.o = textView;
        textView.setOnClickListener(this.E);
        this.p = findViewById(R.id.pdd_res_0x7f091615);
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f0902a5);
        this.q = textView2;
        textView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.4
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                final int i9 = i4 - i2;
                if (i9 != i8 - i6) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "BrandFrameLayout$4#onLayoutChange", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ((ViewGroup.MarginLayoutParams) BrandFrameLayout.this.n.getLayoutParams()).topMargin = -i9;
                            BrandFrameLayout.this.n.requestLayout();
                        }
                    });
                }
            }
        });
        this.z = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public void setBrandBannerManager(b bVar) {
        this.w = bVar;
    }
}
