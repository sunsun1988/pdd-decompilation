package com.xunmeng.pinduoduo.business_ui.components.cell;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.r;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends a {
    public TextView k;
    private ImageView q;
    private TextView r;
    private TextView s;
    private int t;

    public static SpannableString p(CharSequence charSequence, Context context) {
        if (charSequence == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString(charSequence);
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < l.t(charSequence); i3++) {
            char charAt = charSequence.charAt(i3);
            if (i < i2) {
                if (charAt != '.' && charAt != ' ' && (charAt < '0' || charAt > '9')) {
                    i = i3 - 1;
                } else if (i3 == l.t(charSequence) - 1) {
                    i = i3;
                }
                if (i > i2) {
                    spannableString.setSpan(com.xunmeng.pinduoduo.widget.pay.a.c(context), i2, i + 1, 33);
                }
            }
            if (charAt == ImString.get(R.string.business_ui_pay_RMB_symbol).charAt(0)) {
                i2 = i3;
            }
        }
        return spannableString;
    }

    private void v(CharSequence charSequence) {
        this.k.setText(charSequence, TextView.BufferType.SPANNABLE);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.cell.a
    public int g() {
        if (this.d) {
            return R.layout.pdd_res_0x7f0c0711;
        }
        return R.layout.pdd_res_0x7f0c0712;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.cell.a
    public int i() {
        int i = this.t;
        if (i == 0) {
            if (this.d) {
                i = b.c;
            } else {
                i = b.b;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(i, 1073741824);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.cell.a
    public void j(d dVar) {
        this.t = dVar.f8872a;
        if (dVar.f != 0) {
            this.q.getLayoutParams().width = dVar.f;
            this.q.getLayoutParams().height = dVar.f;
            ImageView imageView = this.q;
            imageView.setLayoutParams(imageView.getLayoutParams());
        }
        if (dVar.e != null) {
            this.q.setScaleType(dVar.e);
        }
        if (!TextUtils.isEmpty(dVar.b)) {
            u(dVar.b);
        } else {
            l(dVar.d, dVar.g);
        }
        m(dVar.y, dVar.t, dVar.z);
        n(dVar.h, dVar.i, dVar.j);
        if (!TextUtils.isEmpty(dVar.n)) {
            v(dVar.n);
        } else {
            o(dVar.l, dVar.k, dVar.m, dVar.o);
        }
    }

    public void l(int i, float f) {
        this.q.setImageResource(i);
        this.q.setAlpha(f);
    }

    public void n(String str, String str2, int i) {
        if (i != 0) {
            this.r.setTextSize(1, i);
        }
        TextView textView = this.r;
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        l.O(textView, str);
        this.r.setTextColor(r.b(str2, this.f8870a.getResources().getColor(R.color.pdd_res_0x7f0602aa)));
    }

    public void o(String str, String str2, int i, boolean z) {
        String str3;
        if (i != 0) {
            this.k.setTextSize(1, i);
        }
        TextView textView = this.k;
        if (TextUtils.isEmpty(str)) {
            str3 = com.pushsdk.a.d;
        } else {
            str3 = str;
        }
        l.O(textView, str3);
        this.k.setTextColor(r.b(str2, this.f8870a.getResources().getColor(R.color.pdd_res_0x7f0602b8)));
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        if (z) {
            l.O(this.k, p(str, this.f8870a));
        } else {
            l.O(this.k, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, ViewGroup viewGroup, boolean z) {
        super(context, viewGroup, z);
        this.t = 0;
    }

    private void u(String str) {
        if (TextUtils.isEmpty(str)) {
            l.U(this.q, 8);
            return;
        }
        l.U(this.q, 0);
        GlideUtils.with(this.f8870a).load(str).asBitmap().diskCacheStrategy(DiskCacheStrategy.RESULT).into(this.q);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.cell.a
    public void e() {
        this.q = (ImageView) f(R.id.pdd_res_0x7f090408);
        this.r = (TextView) f(R.id.pdd_res_0x7f090409);
        this.k = (TextView) f(R.id.pdd_res_0x7f09040a);
        this.s = (TextView) f(R.id.pdd_res_0x7f090407);
    }

    public void m(boolean z, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (this.d) {
                this.s.setTextSize(1, 18.0f);
            }
            this.s.setVisibility(0);
            l.O(this.s, l.l(str));
            this.s.setTextColor(r.b(str2, this.f8870a.getResources().getColor(R.color.pdd_res_0x7f0602ae)));
        } else if (z) {
            this.s.setTextSize(1, 14.0f);
            this.s.setVisibility(0);
            this.s.setTextColor(this.f8870a.getResources().getColor(R.color.pdd_res_0x7f0602ad));
            l.O(this.s, "\ue623");
        } else {
            this.s.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.cell.a
    public int h() {
        return R.drawable.pdd_res_0x7f070fc5;
    }
}
