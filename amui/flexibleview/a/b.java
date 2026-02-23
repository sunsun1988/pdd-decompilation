package com.xunmeng.pinduoduo.amui.flexibleview.a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.amui.flexibleview.a.a<TextView> {
    public int aA;
    public int aB;
    protected ColorStateList aC;
    protected int[][] aD;
    protected boolean aE;
    protected boolean aF;
    protected boolean aG;
    public int ay;
    public int az;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private b d;

        public a a(int i) {
            this.d.ay = i;
            if (!this.d.aE) {
                this.d.az = i;
            }
            if (!this.d.aF) {
                this.d.aA = i;
            }
            if (!this.d.aG) {
                this.d.aB = i;
            }
            return this;
        }

        public a b(int i) {
            this.d.az = i;
            this.d.aE = true;
            return this;
        }

        public void c() {
            this.d.aM();
        }

        public a(b bVar) {
            this.d = bVar;
        }
    }

    protected void aM() {
        int i = this.az;
        this.aC = new ColorStateList(this.aD, new int[]{this.aA, i, i, this.aB, this.ay});
        ((TextView) this.b).setTextColor(this.aC);
    }

    private void aO() {
        if (!this.aE) {
            this.az = this.ay;
        }
        if (!this.aF) {
            this.aA = this.ay;
        }
        if (!this.aG) {
            this.aB = this.ay;
        }
        int[][] iArr = this.aD;
        int[] iArr2 = new int[1];
        iArr2[0] = -16842910;
        iArr[0] = iArr2;
        int[] iArr3 = new int[1];
        iArr3[0] = 16842908;
        iArr[1] = iArr3;
        int[] iArr4 = new int[1];
        iArr4[0] = 16842919;
        iArr[2] = iArr4;
        int[] iArr5 = new int[1];
        iArr5[0] = 16842913;
        iArr[3] = iArr5;
        int[] iArr6 = new int[1];
        iArr6[0] = 16842910;
        iArr[4] = iArr6;
        aM();
    }

    protected void aH(Context context, AttributeSet attributeSet) {
        boolean z;
        boolean z2;
        if (context != null && attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.aP);
            this.ay = obtainStyledAttributes.getColor(6, ((TextView) this.b).getCurrentTextColor());
            boolean z3 = false;
            this.az = obtainStyledAttributes.getColor(27, 0);
            this.aA = obtainStyledAttributes.getColor(1, 0);
            this.aB = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            if (this.az != 0) {
                z = true;
            } else {
                z = false;
            }
            this.aE = z;
            if (this.aA != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.aF = z2;
            if (this.aB != 0) {
                z3 = true;
            }
            this.aG = z3;
            aO();
            return;
        }
        aO();
    }

    public b aI(int i) {
        this.ay = i;
        if (!this.aE) {
            this.az = i;
        }
        if (!this.aF) {
            this.aA = i;
        }
        if (!this.aG) {
            this.aB = i;
        }
        aM();
        return this;
    }

    public b aJ(int i) {
        this.az = i;
        this.aE = true;
        aM();
        return this;
    }

    public b aK(int i) {
        this.aB = i;
        this.aG = true;
        aM();
        return this;
    }

    public b aL(int i, int i2, int i3, int i4) {
        this.ay = i;
        this.az = i2;
        this.aA = i3;
        this.aB = i4;
        this.aE = true;
        this.aF = true;
        this.aG = true;
        aM();
        return this;
    }

    public a aN() {
        return new a(this);
    }

    public b(Context context, TextView textView, AttributeSet attributeSet) {
        super(context, textView, attributeSet);
        this.aD = new int[5];
        aH(context, attributeSet);
    }
}
