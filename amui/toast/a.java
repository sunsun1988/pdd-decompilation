package com.xunmeng.pinduoduo.amui.toast;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.xunmeng.pinduoduo.amui.b.c;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.aop_defensor.h;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Typeface f6417a = Typeface.create("sans-serif-condensed", 0);
    public static int b = h.a("#FFFFFF");
    public static int c = h.a("#CC000000");
    private CharSequence f;
    private int g;
    private int h;
    private float i;
    private int j;
    private Drawable k;
    private float l;
    private float m;
    private float n;
    private float o;
    private int p;
    private Typeface q;
    private float r;
    private float s;
    private float t;
    private float u;
    private float v;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.amui.toast.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0346a {

        /* renamed from: a  reason: collision with root package name */
        public final CharSequence f6418a;
        public int b;
        public int c;
        public float d;
        public int e;
        public Drawable f;
        public float g;
        public float h;
        public float i;
        public float j;
        public int k;
        public Typeface l;
        public float m;
        public float n;
        public float o;
        public float p;
        public float q;

        public a w() {
            return new a(this);
        }

        private C0346a(CharSequence charSequence) {
            this.b = 0;
            this.c = a.c;
            this.d = 5.0f;
            this.e = -1;
            this.f = null;
            this.g = 30.0f;
            this.h = 20.0f;
            this.i = 30.0f;
            this.j = 0.0f;
            this.k = a.b;
            this.l = a.f6417a;
            this.m = 16.0f;
            this.n = 20.0f;
            this.o = 12.0f;
            this.p = 20.0f;
            this.q = 12.0f;
            this.f6418a = charSequence;
        }

        public void x(Context context) {
            w().d(context);
        }

        public C0346a r(int i) {
            this.b = i;
            return this;
        }

        public C0346a s(int i) {
            this.c = i;
            return this;
        }

        public C0346a t(float f) {
            this.d = f;
            return this;
        }

        public C0346a u(int i) {
            this.e = i;
            return this;
        }

        public C0346a v(Drawable drawable) {
            this.f = drawable;
            return this;
        }
    }

    public static C0346a e(CharSequence charSequence) {
        return new C0346a(charSequence);
    }

    public void d(Context context) {
        FlexibleLinearLayout flexibleLinearLayout = new FlexibleLinearLayout(context);
        flexibleLinearLayout.setOrientation(1);
        flexibleLinearLayout.setGravity(17);
        flexibleLinearLayout.getRender().T(this.h);
        flexibleLinearLayout.getRender().ai(c.a(context, this.i));
        flexibleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        if (this.j != -1 || this.k != null) {
            AmuiCustomToastImage amuiCustomToastImage = new AmuiCustomToastImage(context);
            int i = this.j;
            if (i != -1) {
                amuiCustomToastImage.setImageResource(i);
            } else {
                amuiCustomToastImage.setImageDrawable(this.k);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(c.a(context, this.l), c.a(context, this.m), c.a(context, this.n), c.a(context, this.o));
            flexibleLinearLayout.addView(amuiCustomToastImage, layoutParams);
        }
        AmuiCustomToastText amuiCustomToastText = new AmuiCustomToastText(context);
        amuiCustomToastText.setGravity(17);
        amuiCustomToastText.setText(this.f);
        amuiCustomToastText.setTextColor(this.p);
        amuiCustomToastText.setTypeface(this.q);
        amuiCustomToastText.setTextSize(1, this.r);
        amuiCustomToastText.setLineSpacing(2.0f, 1.2f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(c.a(context, this.s), c.a(context, this.t), c.a(context, this.u), c.a(context, this.v));
        amuiCustomToastText.setLayoutParams(layoutParams2);
        flexibleLinearLayout.addView(amuiCustomToastText, layoutParams2);
        Toast makeText = Toast.makeText(context, com.pushsdk.a.d, this.g);
        makeText.setView(flexibleLinearLayout);
        makeText.setGravity(17, 0, 0);
        makeText.show();
    }

    private a(C0346a c0346a) {
        this.g = c0346a.b;
        this.f = c0346a.f6418a;
        this.h = c0346a.c;
        this.i = c0346a.d;
        this.j = c0346a.e;
        this.k = c0346a.f;
        this.l = c0346a.g;
        this.n = c0346a.i;
        this.m = c0346a.h;
        this.o = c0346a.j;
        this.p = c0346a.k;
        this.q = c0346a.l;
        this.r = c0346a.m;
        this.s = c0346a.n;
        this.u = c0346a.p;
        this.t = c0346a.o;
        this.v = c0346a.q;
    }
}
