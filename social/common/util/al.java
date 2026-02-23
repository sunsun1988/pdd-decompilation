package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class al {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private static final int[][] Z = {new int[]{-16842910}, new int[]{16842908}, new int[]{16842913}, new int[]{16842919}, new int[]{16842910}};
        private int A;
        private int B;
        private int C;
        private int D;
        private int E;
        private String T;
        private String V;

        /* renamed from: a  reason: collision with root package name */
        protected Context f22119a;
        private Drawable w;
        private Drawable x;
        private Drawable y;
        private Drawable z;
        private final StateListDrawable u = new StateListDrawable();
        private Drawable v = new GradientDrawable();
        private float F = 0.0f;
        private float G = -1.0f;
        private float H = -1.0f;
        private float I = -1.0f;
        private float J = -1.0f;
        private float K = 0.0f;
        private float L = 0.0f;
        private int M = 0;
        private int N = 0;
        private int O = 0;
        private int P = 0;
        private int Q = 0;
        private int R = 0;
        private int S = 0;
        private int U = 0;
        private int W = 0;
        private int X = 0;
        private int Y = 0;
        private int[][] aa = new int[20];
        private List<Drawable> ab = new ArrayList();
        final float[] b = new float[8];

        private void ac() {
            for (int i = 0; i < 8; i++) {
                this.b[i] = this.F;
            }
            float f = this.G;
            if (f > 0.0f) {
                float[] fArr = this.b;
                fArr[1] = f;
                fArr[0] = f;
            }
            float f2 = this.I;
            if (f2 > 0.0f) {
                float[] fArr2 = this.b;
                fArr2[3] = f2;
                fArr2[2] = f2;
            }
            float f3 = this.J;
            if (f3 > 0.0f) {
                float[] fArr3 = this.b;
                fArr3[5] = f3;
                fArr3[4] = f3;
            }
            float f4 = this.H;
            if (f4 > 0.0f) {
                float[] fArr4 = this.b;
                fArr4[7] = f4;
                fArr4[6] = f4;
            }
        }

        private Drawable ag(int i) {
            if (i == 0) {
                return null;
            }
            String resourceTypeName = this.f22119a.getResources().getResourceTypeName(i);
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("color", resourceTypeName)) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(this.f22119a.getResources().getColor(i));
                return gradientDrawable;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("mipmap", resourceTypeName) || com.xunmeng.pinduoduo.aop_defensor.l.R("drawable", resourceTypeName)) {
                return this.f22119a.getResources().getDrawable(i);
            } else {
                return null;
            }
        }

        private void ae(Drawable drawable, int i) {
            if (drawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                gradientDrawable.setCornerRadii(this.b);
                gradientDrawable.setStroke(this.M, af(i), this.K, this.L);
            }
        }

        private int af(int i) {
            if (i != 0) {
                return this.f22119a.getResources().getColor(i);
            }
            if (this.N != 0) {
                return this.f22119a.getResources().getColor(this.N);
            }
            return 0;
        }

        public void p(View view) {
            if (view == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007502", "0");
            } else if (this.f22119a == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007503", "0");
            } else {
                ac();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.ab) > 0) {
                    for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ab); i++) {
                        this.u.addState(this.aa[i], (Drawable) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ab, i));
                    }
                }
                ad(new int[]{-16842910}, this.C, this.x, this.P);
                ad(new int[]{16842908}, this.D, this.y, this.Q);
                ad(new int[]{16842913}, this.E, this.z, this.R);
                ad(new int[]{16842919}, this.B, this.w, this.O);
                ad(new int[]{16842910}, this.A, this.v, this.N);
                if (Build.VERSION.SDK_INT < 16) {
                    view.setBackgroundDrawable(this.u);
                } else {
                    view.setBackground(this.u);
                }
            }
        }

        public a(Context context) {
            this.f22119a = context;
        }

        private void ad(int[] iArr, int i, Drawable drawable, int i2) {
            Drawable ag = ag(i);
            if (ag != null) {
                drawable = ag;
            }
            ae(drawable, i2);
            if (drawable != null) {
                this.u.addState(iArr, drawable);
            }
        }

        public void q(TextView textView) {
            int i;
            int i2;
            int i3;
            int i4;
            p(textView);
            Context context = this.f22119a;
            if (context != null && textView != null) {
                int color = context.getResources().getColor(R.color.pdd_res_0x7f060361);
                if (this.S != 0) {
                    color = this.f22119a.getResources().getColor(this.S);
                } else if (!TextUtils.isEmpty(this.T)) {
                    color = m.a(this.T, 0);
                }
                if (this.U != 0) {
                    i = this.f22119a.getResources().getColor(this.U);
                } else if (!TextUtils.isEmpty(this.V)) {
                    i = m.a(this.V, 0);
                } else {
                    i = color;
                }
                if (this.W != 0) {
                    i2 = this.f22119a.getResources().getColor(this.W);
                } else {
                    i2 = color;
                }
                if (this.X != 0) {
                    i3 = this.f22119a.getResources().getColor(this.X);
                } else {
                    i3 = color;
                }
                if (this.Y != 0) {
                    i4 = this.f22119a.getResources().getColor(this.Y);
                } else {
                    i4 = color;
                }
                textView.setTextColor(new ColorStateList(Z, new int[]{i2, i3, i4, i, color}));
            }
        }

        public a r() {
            g(R.color.pdd_res_0x7f060351);
            h(R.color.pdd_res_0x7f060352);
            j(ScreenUtil.dip2px(4.0f));
            c(R.color.pdd_res_0x7f060086);
            e(R.color.pdd_res_0x7f060220);
            return this;
        }

        public a s() {
            g(R.color.pdd_res_0x7f060086);
            h(R.color.pdd_res_0x7f0603ce);
            n(R.color.pdd_res_0x7f0602ae);
            m(ScreenUtil.dip2px(0.5f));
            j(ScreenUtil.dip2px(4.0f));
            c(R.color.pdd_res_0x7f060361);
            e(R.color.pdd_res_0x7f0602d3);
            return this;
        }

        public a t() {
            g(R.color.pdd_res_0x7f060086);
            h(R.color.pdd_res_0x7f0602a9);
            return this;
        }

        public a c(int i) {
            this.S = i;
            return this;
        }

        public a d(String str) {
            this.T = str;
            return this;
        }

        public a e(int i) {
            this.U = i;
            return this;
        }

        public a f(String str) {
            this.V = str;
            return this;
        }

        public a g(int i) {
            this.A = i;
            return this;
        }

        public a h(int i) {
            this.B = i;
            return this;
        }

        public a i(int i) {
            this.E = i;
            return this;
        }

        public a j(float f) {
            this.F = f;
            return this;
        }

        public a k(float f) {
            this.H = f;
            return this;
        }

        public a l(float f) {
            this.J = f;
            return this;
        }

        public a m(int i) {
            this.M = i;
            return this;
        }

        public a n(int i) {
            this.N = i;
            return this;
        }

        public a o(int i) {
            this.O = i;
            return this;
        }
    }

    public static a a(Context context) {
        return new a(context);
    }
}
