package com.xunmeng.pinduoduo.wallet.patternlock;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PatternLockView extends View {
    private final ArrayList<a> c;
    private final List<b> d;
    private final boolean[][] e;
    private Paint f;
    private Paint g;
    private final Path h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final float n;
    private boolean o;
    private boolean p;
    private boolean q;
    private final float r;
    private final float s;
    private float t;
    private float u;
    private float v;
    private float w;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void b();

        void c();

        void d();

        void e();
    }

    private void E() {
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.e[i][i2] = false;
            }
        }
        this.c.clear();
        this.p = false;
        invalidate();
    }

    private a F(float f, float f2) {
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= 3) {
                    break;
                }
                float abs = Math.abs(f - y(i3));
                float abs2 = Math.abs(f2 - z(i4));
                float f3 = (abs * abs) + (abs2 * abs2);
                float f4 = this.s;
                if (f3 < f4 * f4) {
                    i2 = i3;
                    i = i4;
                    break;
                }
                i4++;
            }
            if (i2 >= 0) {
                break;
            }
        }
        if (i2 >= 0 && i >= 0 && !this.e[i][i2]) {
            a aVar = a.f25731a[i][i2];
            this.e[i][i2] = true;
            this.c.add(aVar);
            H();
            return aVar;
        }
        return null;
    }

    private void x() {
        setClickable(true);
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        this.f.setDither(true);
        this.f.setColor(-16727457);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeJoin(Paint.Join.ROUND);
        this.f.setStrokeCap(Paint.Cap.ROUND);
        this.f.setStrokeWidth(this.n);
        Paint paint2 = new Paint();
        this.g = paint2;
        paint2.setAntiAlias(true);
        this.g.setDither(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static a[][] f25731a = (a[][]) Array.newInstance(a.class, 3, 3);
        private final int d;
        private final int e;

        static {
            for (int i = 0; i < 3; i++) {
                for (int i2 = 0; i2 < 3; i2++) {
                    f25731a[i][i2] = new a(i, i2);
                }
            }
        }

        public a(int i, int i2) {
            this.d = i;
            this.e = i2;
        }

        public int b() {
            return this.d;
        }

        public int c() {
            return this.e;
        }
    }

    private void C(MotionEvent motionEvent) {
        if (!this.c.isEmpty()) {
            this.o = false;
            I();
            invalidate();
        }
    }

    private void G() {
        List<b> list = this.d;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ((b) V.next()).b();
            }
        }
    }

    private void H() {
        List<b> list = this.d;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ((b) V.next()).c();
            }
        }
    }

    private void I() {
        List<b> list = this.d;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ((b) V.next()).d();
            }
        }
    }

    private void J() {
        List<b> list = this.d;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ((b) V.next()).e();
            }
        }
    }

    public void a(b bVar) {
        List<b> list = this.d;
        if (list != null) {
            list.add(bVar);
        }
    }

    public String getCurrentPattern() {
        StringBuilder sb = new StringBuilder();
        Iterator W = l.W(this.c);
        while (W.hasNext()) {
            a aVar = (a) W.next();
            sb.append(aVar.c() + 1 + (aVar.b() * 3));
        }
        return new String(sb);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.q) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                    this.o = false;
                    E();
                    J();
                    return true;
                }
                D(motionEvent);
                return true;
            }
            C(motionEvent);
            return true;
        }
        B(motionEvent);
        return true;
    }

    public void setErrorState(boolean z) {
        this.p = z;
        invalidate();
    }

    public PatternLockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new Path();
        this.i = -16727457;
        this.j = -2085340;
        this.k = -723724;
        this.l = -135186;
        this.m = -3476770;
        this.n = ScreenUtil.dip2px(2.0f);
        this.r = ScreenUtil.dip2px(11.0f);
        this.s = ScreenUtil.dip2px(31.0f);
        this.c = new ArrayList<>(9);
        this.d = new ArrayList();
        this.e = (boolean[][]) Array.newInstance(boolean.class, 3, 3);
        x();
    }

    private int A(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                return size;
            }
            return i2;
        }
        return Math.max(size, i2);
    }

    private void B(MotionEvent motionEvent) {
        E();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        a F = F(x, y);
        if (F != null) {
            this.o = true;
            this.p = false;
            G();
        } else {
            this.o = false;
            J();
        }
        if (F != null) {
            invalidate();
        }
        this.v = x;
        this.w = y;
    }

    private void D(MotionEvent motionEvent) {
        float x;
        float y;
        int historySize = motionEvent.getHistorySize();
        boolean z = false;
        for (int i = 0; i < historySize + 1; i++) {
            if (i < historySize) {
                x = motionEvent.getHistoricalX(i);
            } else {
                x = motionEvent.getX();
            }
            if (i < historySize) {
                y = motionEvent.getHistoricalY(i);
            } else {
                y = motionEvent.getY();
            }
            a F = F(x, y);
            int v = l.v(this.c);
            if (F != null && v == 1) {
                this.o = true;
                G();
            }
            float abs = Math.abs(x - this.v);
            float abs2 = Math.abs(y - this.w);
            if (abs > 0.0f || abs2 > 0.0f) {
                z = true;
            }
        }
        this.v = motionEvent.getX();
        this.w = motionEvent.getY();
        if (z) {
            invalidate();
        }
    }

    private float y(int i) {
        float f = this.t;
        return getPaddingLeft() + (i * f) + (f / 2.0f);
    }

    private float z(int i) {
        float f = this.u;
        return getPaddingTop() + (i * f) + (f / 2.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        super.onDraw(canvas);
        for (int i3 = 0; i3 < 3; i3++) {
            for (int i4 = 0; i4 < 3; i4++) {
                if (this.e[i3][i4]) {
                    Paint paint = this.g;
                    if (this.p) {
                        i2 = -135186;
                    } else {
                        i2 = -3476770;
                    }
                    paint.setColor(i2);
                } else {
                    this.g.setColor(-723724);
                }
                canvas.drawCircle(y(i4), z(i3), this.s, this.g);
            }
        }
        Paint paint2 = this.f;
        int i5 = -2085340;
        if (this.p) {
            i = -2085340;
        } else {
            i = -16727457;
        }
        paint2.setColor(i);
        Paint paint3 = this.g;
        if (!this.p) {
            i5 = -16727457;
        }
        paint3.setColor(i5);
        float f2 = 0.0f;
        if (this.c != null) {
            f = 0.0f;
            for (int i6 = 0; i6 < l.v(this.c); i6++) {
                a aVar = (a) l.z(this.c, i6);
                if (aVar == null) {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00075JO", "0");
                } else {
                    float y = y(aVar.c());
                    float z = z(aVar.b());
                    canvas.drawCircle(y, z, this.r, this.g);
                    if (i6 != 0) {
                        this.h.rewind();
                        this.h.moveTo(f2, f);
                        this.h.lineTo(y, z);
                        canvas.drawPath(this.h, this.f);
                    }
                    f = z;
                    f2 = y;
                }
            }
        } else {
            f = 0.0f;
        }
        if (this.o) {
            this.h.rewind();
            this.h.moveTo(f2, f);
            this.h.lineTo(this.v, this.w);
            canvas.drawPath(this.h, this.f);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int min = Math.min(A(i, getSuggestedMinimumWidth()), A(i2, getSuggestedMinimumHeight()));
        setMeasuredDimension(min, min);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.t = ((i - getPaddingLeft()) - getPaddingRight()) / 3.0f;
        this.u = ((i2 - getPaddingTop()) - getPaddingBottom()) / 3.0f;
    }

    public void setInputEnabled(boolean z) {
        this.q = z;
    }

    public void b() {
        E();
    }
}
