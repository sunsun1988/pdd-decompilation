package com.xunmeng.pinduoduo.social.common.side;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SideBar extends View {
    public static final SideBarIndex.a b = new SideBarIndex.a();

    /* renamed from: a  reason: collision with root package name */
    public List<SideBarIndex.IBarIndex> f22106a;
    private int g;
    private int h;
    private Paint i;
    private Paint j;
    private DrawFilter k;
    private int l;
    private int m;
    private int n;
    private float o;
    private float p;
    private float q;
    private Vibrator r;
    private boolean s;
    private c t;
    private b u;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        SideBarIndex.IBarIndex a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(float f, float f2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface c {
        void a(float f, float f2, float f3, SideBarIndex.IBarIndex iBarIndex);
    }

    private List<SideBarIndex.IBarIndex> w(List<SideBarIndex.IBarIndex> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            SideBarIndex.IBarIndex iBarIndex = (SideBarIndex.IBarIndex) V.next();
            if (!(iBarIndex instanceof SideBarIndex.DrawableBarIndex) || ((SideBarIndex.DrawableBarIndex) iBarIndex).valid()) {
                arrayList.add(iBarIndex);
            }
        }
        return arrayList;
    }

    public void c(SideBarIndex.IBarIndex iBarIndex) {
        if (iBarIndex != null) {
            for (int i = 0; i < l.u(this.f22106a); i++) {
                if (l.y(this.f22106a, i) == iBarIndex) {
                    this.g = i;
                    invalidate();
                    return;
                }
            }
        }
    }

    public void d(List<SideBarIndex.IBarIndex> list) {
        if (list != null) {
            this.f22106a.clear();
            this.f22106a.addAll(w(list));
            requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        if (r3 != 2) goto L13;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.util.List<com.xunmeng.pinduoduo.social.common.side.SideBarIndex$IBarIndex> r0 = r6.f22106a
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto La
            return r1
        La:
            float r0 = r7.getY()
            float r2 = r6.q
            float r0 = r0 / r2
            int r0 = (int) r0
            if (r0 >= 0) goto L16
            r0 = 0
            goto L26
        L16:
            java.util.List<com.xunmeng.pinduoduo.social.common.side.SideBarIndex$IBarIndex> r2 = r6.f22106a
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.u(r2)
            int r2 = r2 - r1
            if (r0 <= r2) goto L26
            java.util.List<com.xunmeng.pinduoduo.social.common.side.SideBarIndex$IBarIndex> r0 = r6.f22106a
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r0)
            int r0 = r0 - r1
        L26:
            float r2 = r6.q
            int r3 = r0 + 1
            float r3 = (float) r3
            float r2 = r2 * r3
            float r3 = r6.o
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            float r2 = r2 - r3
            int r3 = r7.getAction()
            if (r3 == 0) goto L60
            if (r3 == r1) goto L3f
            r4 = 2
            if (r3 == r4) goto L60
            goto L95
        L3f:
            com.xunmeng.pinduoduo.social.common.side.SideBar$b r0 = r6.u
            if (r0 == 0) goto L4e
            float r3 = r7.getX()
            float r4 = r7.getY()
            r0.a(r3, r4)
        L4e:
            com.xunmeng.pinduoduo.social.common.side.SideBar$c r0 = r6.t
            if (r0 == 0) goto L95
            float r3 = r7.getX()
            float r7 = r7.getY()
            com.xunmeng.pinduoduo.social.common.side.SideBarIndex$a r4 = com.xunmeng.pinduoduo.social.common.side.SideBar.b
            r0.a(r3, r7, r2, r4)
            goto L95
        L60:
            r6.g = r0
            com.xunmeng.pinduoduo.social.common.side.SideBar$c r0 = r6.t
            if (r0 == 0) goto L7b
            float r3 = r7.getX()
            float r7 = r7.getY()
            java.util.List<com.xunmeng.pinduoduo.social.common.side.SideBarIndex$IBarIndex> r4 = r6.f22106a
            int r5 = r6.g
            java.lang.Object r4 = com.xunmeng.pinduoduo.aop_defensor.l.y(r4, r5)
            com.xunmeng.pinduoduo.social.common.side.SideBarIndex$IBarIndex r4 = (com.xunmeng.pinduoduo.social.common.side.SideBarIndex.IBarIndex) r4
            r0.a(r3, r7, r2, r4)
        L7b:
            boolean r7 = r6.s
            if (r7 == 0) goto L8e
            int r7 = r6.h
            int r0 = r6.g
            if (r7 == r0) goto L8e
            android.os.Vibrator r7 = r6.r
            r2 = 30
            java.lang.String r0 = "com.xunmeng.pinduoduo.social.common.side.SideBar"
            com.xunmeng.pinduoduo.sensitive_api.o.a.a(r7, r2, r0)
        L8e:
            int r7 = r6.g
            r6.h = r7
            r6.invalidate()
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.side.SideBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22106a = new ArrayList();
        this.g = -1;
        this.h = -1;
        this.i = new Paint();
        this.j = new Paint();
        this.k = new PaintFlagsDrawFilter(0, 3);
        this.s = false;
        v(context, attributeSet, 0, 0);
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22106a = new ArrayList();
        this.g = -1;
        this.h = -1;
        this.i = new Paint();
        this.j = new Paint();
        this.k = new PaintFlagsDrawFilter(0, 3);
        this.s = false;
        v(context, attributeSet, i, 0);
    }

    private void v(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cM, i, i2);
        if (obtainStyledAttributes != null) {
            this.l = obtainStyledAttributes.getColor(4, h.a("#9c9c9c"));
            this.m = obtainStyledAttributes.getColor(6, h.a("#FFFFFF"));
            this.o = obtainStyledAttributes.getDimension(2, 11.0f);
            this.n = obtainStyledAttributes.getColor(5, h.a("#E02E24"));
            this.p = obtainStyledAttributes.getDimension(0, 18.0f);
            this.q = obtainStyledAttributes.getDimension(1, 0.0f);
            obtainStyledAttributes.recycle();
        }
        this.r = (Vibrator) l.P(getContext(), "vibrator");
    }

    public void f(RecyclerView recyclerView, int i, a aVar) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            if (findFirstVisibleItemPosition >= i) {
                setVisibility(0);
                c(aVar.a(findFirstVisibleItemPosition));
                return;
            }
            setVisibility(8);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (l.u(this.f22106a) == 0) {
            return;
        }
        this.j.setColor(this.n);
        this.j.setAntiAlias(true);
        canvas.setDrawFilter(this.k);
        int width = getWidth();
        for (int i = 0; i < l.u(this.f22106a); i++) {
            if (l.y(this.f22106a, i) instanceof SideBarIndex.CharBarIndex) {
                String word = ((SideBarIndex.CharBarIndex) l.y(this.f22106a, i)).getWord();
                this.i.setColor(this.l);
                this.i.setTypeface(Typeface.DEFAULT);
                this.i.setAntiAlias(true);
                this.i.setTextSize(this.o);
                Paint.FontMetrics fontMetrics = this.i.getFontMetrics();
                float f = (width * 1.0f) / 2.0f;
                float b2 = f - (h.b(this.i, word) / 2.0f);
                float f2 = this.q;
                float f3 = i + 1;
                float f4 = f2 * f3;
                float abs = (f2 * f3) - ((Math.abs(fontMetrics.ascent) - Math.abs(fontMetrics.descent)) / 2.0f);
                if (this.g == i) {
                    this.i.setColor(this.m);
                    canvas.drawCircle(f, abs, this.p, this.j);
                }
                canvas.drawText(word, b2, f4, this.i);
                this.i.reset();
            } else if (l.y(this.f22106a, i) instanceof SideBarIndex.DrawableBarIndex) {
                int selected = ((SideBarIndex.DrawableBarIndex) l.y(this.f22106a, i)).getSelected();
                float f5 = (width * 1.0f) / 2.0f;
                float f6 = (this.q * (i + 1)) - (this.o / 2.0f);
                Drawable drawable = getContext().getResources().getDrawable(selected);
                if (this.g == i) {
                    canvas.drawCircle(f5, f6, this.p, this.j);
                } else {
                    drawable = com.xunmeng.pinduoduo.social.common.side.a.a(drawable, getContext().getResources().getColor(R.color.pdd_res_0x7f060363));
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                double d = this.o;
                Double.isNaN(d);
                int i2 = (int) (d - 0.5d);
                int i3 = (intrinsicHeight * i2) / intrinsicWidth;
                if (i3 > i2) {
                    i3 = i2;
                }
                int i4 = (int) (f5 - (i2 / 2));
                int i5 = (int) (f6 - (i3 / 2));
                drawable.setFilterBitmap(true);
                drawable.setBounds(i4, i5, i2 + i4, i3 + i5);
                drawable.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        float max = Math.max(this.p * 2.0f, this.o);
        if (this.q == 0.0f) {
            this.q = (measuredHeight * 1.0f) / (l.u(this.f22106a) + 1);
        }
        setMeasuredDimension(((int) max) * 2, ((int) this.q) * (l.u(this.f22106a) + 1));
    }

    public void e(boolean z) {
        this.s = z;
    }

    public void setTouchUpListener(b bVar) {
        this.u = bVar;
    }

    public void setWordsChangeListener(c cVar) {
        this.t = cVar;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
