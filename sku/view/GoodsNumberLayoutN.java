package com.xunmeng.pinduoduo.sku.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class GoodsNumberLayoutN extends LinearLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20990a;
    private long A;
    private long B;
    private float C;
    private a D;
    private Context E;
    private ImageView j;
    private ImageView k;
    private TextView l;
    private EditText m;
    private Space n;
    private Space o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private long z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void C(boolean z);

        boolean K();

        void aH();

        void w(long j);

        void z(boolean z);
    }

    private void F(Context context, AttributeSet attributeSet, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{context, attributeSet, new Integer(i), new Integer(i2)}, this, f20990a, false, 12201).f1422a) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00ba, this);
        this.E = context;
        this.j = (ImageView) linearLayout.findViewById(R.id.pdd_res_0x7f090b43);
        this.k = (ImageView) linearLayout.findViewById(R.id.pdd_res_0x7f090b96);
        this.l = (TextView) linearLayout.findViewById(R.id.pdd_res_0x7f0919ea);
        this.m = (EditText) linearLayout.findViewById(R.id.pdd_res_0x7f09061d);
        this.n = (Space) linearLayout.findViewById(R.id.pdd_res_0x7f09157f);
        this.o = (Space) linearLayout.findViewById(R.id.pdd_res_0x7f091580);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dV);
        if (obtainStyledAttributes != null) {
            this.w = obtainStyledAttributes.getDimensionPixelSize(1, H(47.0f));
            this.x = obtainStyledAttributes.getDimensionPixelSize(6, H(2.0f));
            this.y = obtainStyledAttributes.getDimensionPixelSize(7, H(2.0f));
            this.z = obtainStyledAttributes.getInt(5, 0);
            this.A = obtainStyledAttributes.getInt(4, 1);
            this.p = obtainStyledAttributes.getResourceId(0, R.drawable.pdd_res_0x7f0704c9);
            this.q = obtainStyledAttributes.getResourceId(8, R.drawable.pdd_res_0x7f070550);
            this.r = obtainStyledAttributes.getResourceId(9, R.drawable.pdd_res_0x7f070551);
            this.s = obtainStyledAttributes.getResourceId(10, R.drawable.pdd_res_0x7f070552);
            this.t = obtainStyledAttributes.getResourceId(11, R.drawable.pdd_res_0x7f070553);
            this.u = obtainStyledAttributes.getResourceId(2, R.drawable.pdd_res_0x7f0704c9);
            this.v = obtainStyledAttributes.getResourceId(3, R.drawable.pdd_res_0x7f0704ca);
            obtainStyledAttributes.recycle();
        }
        this.j.setBackgroundResource(this.u);
        this.k.setBackgroundResource(this.u);
        this.m.setBackgroundResource(this.p);
        this.l.setBackgroundResource(this.p);
        this.m.setVisibility(8);
        this.m.setTextSize(1, 15.0f);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.m.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20991a;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, f20991a, false, 12187).f1422a && !z) {
                    GoodsNumberLayoutN.this.g();
                }
            }
        });
        this.m.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20992a;

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, new Integer(i3), keyEvent}, this, f20992a, false, 12188);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (i3 == 6) {
                    GoodsNumberLayoutN.this.g();
                }
                return false;
            }
        });
        this.m.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20993a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{view, motionEvent}, this, f20993a, false, 12190);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (GoodsNumberLayoutN.this.D != null) {
                    GoodsNumberLayoutN.this.D.aH();
                    if (GoodsNumberLayoutN.this.D.K()) {
                        GoodsNumberLayoutN.this.m.setCursorVisible(true);
                    }
                }
                return false;
            }
        });
        int i3 = this.w;
        if (i3 > 0) {
            this.l.setMinWidth(i3);
            this.l.setMinimumWidth(this.w);
            this.m.setMinWidth(this.w);
            this.m.setMinimumWidth(this.w);
        }
    }

    private int H(float f) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Float(f)}, this, f20990a, false, 12241);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.C == -1.0f) {
            this.C = getContext().getApplicationContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f * this.C) + 0.5f);
    }

    private boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20990a, false, 12245);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        a aVar = this.D;
        return aVar == null || aVar.K();
    }

    public boolean b(long j, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j), new Byte(z ? (byte) 1 : (byte) 0)}, this, f20990a, false, 12211);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return d(this.z, this.A, j, z, false, false);
    }

    public boolean c(long j, boolean z, boolean z2, boolean z3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f20990a, false, 12214);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return d(this.z, this.A, j, z, z2, z3);
    }

    public boolean d(long j, long j2, long j3, boolean z, boolean z2, boolean z3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j), new Long(j2), new Long(j3), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f20990a, false, 12220);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (j > j2) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074VZ\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j), Long.valueOf(j2));
            return false;
        }
        if (z2 && this.m.isFocused() && !z3) {
            this.m.setCursorVisible(false);
        }
        if (j3 < j) {
            if (z3) {
                this.j.setImageResource(this.r);
                this.j.setBackgroundResource(this.v);
            } else {
                a aVar = this.D;
                if (aVar != null) {
                    aVar.C(z2);
                }
                b(j, z);
                return false;
            }
        } else if (j3 > j2) {
            a aVar2 = this.D;
            if (aVar2 != null) {
                aVar2.z(z2);
            }
            b(j2, z);
            return false;
        }
        setMinNumber(j);
        setMaxNumber(j2);
        boolean G = G(j3);
        if (j3 == this.z) {
            this.j.setImageResource(this.r);
            this.j.setBackgroundResource(this.v);
        } else {
            this.j.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(this.E, this.q, (int) R.color.pdd_res_0x7f0601f5, (int) R.color.pdd_res_0x7f0601f4));
            this.j.setBackgroundResource(this.u);
        }
        if (j3 == this.A) {
            this.k.setImageResource(this.t);
            this.k.setBackgroundResource(this.v);
        } else {
            this.k.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(this.E, this.s, (int) R.color.pdd_res_0x7f0601f5, (int) R.color.pdd_res_0x7f0601f4));
            this.k.setBackgroundResource(this.u);
        }
        setNumberMinWidth(j3);
        if (!z2) {
            l.O(this.l, String.valueOf(j3));
            if (G && com.xunmeng.pinduoduo.sku.a.a.h()) {
                this.m.setEnabled(false);
                this.m.setText(String.valueOf(j3));
                this.m.setSelection(l.m(String.valueOf(j3)));
                this.m.setEnabled(true);
            } else {
                this.m.setText(String.valueOf(j3));
                this.m.setSelection(l.m(String.valueOf(j3)));
            }
        }
        a aVar3 = this.D;
        if (aVar3 != null && z && G) {
            aVar3.w(j3);
        }
        l.O(this.l, this.m.getText());
        return true;
    }

    public void e(int i, boolean z) {
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f20990a, false, 12240).f1422a) {
            return;
        }
        if (i != -1) {
            if (i != 1) {
                if (i == 2) {
                    if (z) {
                        this.l.setVisibility(8);
                        this.m.setVisibility(0);
                        return;
                    }
                    this.m.setVisibility(8);
                    this.l.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView = this.k;
            if (!z) {
                i2 = 8;
            }
            l.U(imageView, i2);
            return;
        }
        ImageView imageView2 = this.j;
        if (!z) {
            i2 = 8;
        }
        l.U(imageView2, i2);
    }

    public boolean f(boolean z) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f20990a, false, 12243);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.m.getText() != null) {
            str = this.m.getText().toString();
        } else {
            str = com.pushsdk.a.d;
        }
        return c(com.xunmeng.pinduoduo.basekit.commonutil.b.f(str, 0L), true, true, z);
    }

    public boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20990a, false, 12244);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return f(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f20990a, false, 12242).f1422a || !I()) {
            return;
        }
        a aVar = this.D;
        if (aVar != null) {
            aVar.aH();
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090b43) {
            b(this.B - 1, true);
        } else if (id == R.id.pdd_res_0x7f090b96) {
            b(this.B + 1, true);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, f20990a, false, 12206).f1422a) {
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (this.n.getMeasuredWidth() != this.x) {
            this.n.getLayoutParams().width = this.x;
            this.n.requestLayout();
        }
        if (this.o.getMeasuredWidth() != this.y) {
            this.o.getLayoutParams().width = this.y;
            this.o.requestLayout();
        }
    }

    public void setMaxNumber(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f20990a, false, 12239).f1422a) {
            return;
        }
        if (this.A < j) {
            this.k.setImageResource(this.s);
            this.k.setBackgroundResource(this.u);
        }
        this.A = j;
    }

    public void setMinNumber(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f20990a, false, 12238).f1422a) {
            return;
        }
        if (this.z > j) {
            this.j.setImageResource(this.q);
            this.j.setBackgroundResource(this.u);
        }
        this.z = j;
    }

    public void setNumberMinWidth(long j) {
        int m;
        if (!com.android.efix.d.c(new Object[]{new Long(j)}, this, f20990a, false, 12233).f1422a && this.w > 0 && (m = l.m(String.valueOf(j))) != l.t(this.l.getText())) {
            int i = this.w;
            if (m > 3) {
                double d = i;
                double d2 = m - 3;
                Double.isNaN(d2);
                Double.isNaN(d);
                i = (int) (d * ((d2 / 4.0d) + 1.0d));
            }
            this.l.setMinWidth(i);
            this.l.setMinimumWidth(i);
            this.m.setMinWidth(i);
            this.m.setMinimumWidth(i);
        }
    }

    private boolean G(long j) {
        boolean z;
        if (this.B != j) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.B = j;
        }
        return z;
    }

    public GoodsNumberLayoutN(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = -1L;
        this.C = -1.0f;
        F(context, attributeSet, 0, 0);
    }

    public GoodsNumberLayoutN(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.B = -1L;
        this.C = -1.0f;
        F(context, attributeSet, i, 0);
    }

    public void setOnChangedListener(a aVar) {
        this.D = aVar;
    }

    public long getCurrentNumber() {
        return this.B;
    }

    public long getMaxNumber() {
        return this.A;
    }

    public long getMinNumber() {
        return this.z;
    }
}
