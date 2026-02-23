package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.util.aa;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21392a;
    public GoodsNumberLayoutN b;
    public EditText c;
    private ViewStub l;
    private View m;
    private a n;
    private GoodsNumberLayoutN.a o;
    private q p;
    private boolean q;
    private ImageView r;
    private String s;
    private int t;
    private TextView v;
    private TextView w;
    private TextView x;
    private boolean y;
    private boolean z;
    private final Map<String, String> u = new HashMap(16);
    private final boolean A = com.xunmeng.pinduoduo.sku_checkout.i.a.cm();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(String str, String str2, String str3);
    }

    private void B(View view) {
        int i;
        if (com.android.efix.d.c(new Object[]{view}, this, f21392a, false, 12928).f1422a) {
            return;
        }
        if (this.l == null) {
            if (this.q) {
                i = R.id.pdd_res_0x7f091e23;
            } else {
                i = R.id.pdd_res_0x7f091e22;
            }
            ViewStub viewStub = (ViewStub) view.findViewById(i);
            this.l = viewStub;
            if (viewStub != null) {
                viewStub.inflate();
            }
        }
        C(view);
    }

    private void C(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21392a, false, 12929).f1422a) {
            return;
        }
        this.t = ScreenUtil.getDisplayWidth(view.getContext()) / 3;
        k(this.p.K());
        if (!this.q) {
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_goods_img);
            this.r = imageView;
            com.xunmeng.pinduoduo.sku.n.b.a(imageView, this);
        }
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091b89);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f09185b);
        this.x = (TextView) view.findViewById(R.id.tv_select_sku);
        GoodsNumberLayoutN goodsNumberLayoutN = (GoodsNumberLayoutN) view.findViewById(R.id.gnl);
        this.b = goodsNumberLayoutN;
        if (goodsNumberLayoutN != null) {
            this.c = (EditText) goodsNumberLayoutN.findViewById(R.id.pdd_res_0x7f09061d);
            D();
        }
    }

    private void D() {
        GoodsNumberLayoutN goodsNumberLayoutN;
        if (!com.android.efix.d.c(new Object[0], this, f21392a, false, 12930).f1422a && (goodsNumberLayoutN = this.b) != null && this.c != null) {
            goodsNumberLayoutN.setOnChangedListener(this.o);
            this.b.e(2, true);
            this.c.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.r.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21393a;

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (!com.android.efix.d.c(new Object[]{editable}, this, f21393a, false, 12914).f1422a && r.this.c != null && editable != null && editable.length() > 0 && editable.charAt(0) == '0') {
                        r.this.c.setText(editable.toString().replaceAll("^(0+)", com.pushsdk.a.d));
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            });
        }
    }

    private void E(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21392a, false, 12944).f1422a || TextUtils.equals(str, this.s)) {
            return;
        }
        this.s = str;
        F(str, this.r);
    }

    private void F(String str, Object obj) {
        Context context;
        String preload;
        if (com.android.efix.d.c(new Object[]{str, obj}, this, f21392a, false, 12946).f1422a) {
            return;
        }
        View view = this.m;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            return;
        }
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.u, str);
        if (TextUtils.isEmpty(str2)) {
            GlideUtils.Builder imageCDNParams = GlideUtils.with(context).load(str).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            int i = this.t;
            GlideUtils.Builder diskCache = imageCDNParams.override(i, i).transform(new com.bumptech.glide.load.resource.bitmap.h(context)).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.r.2
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj2, Target target, boolean z) {
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj2, Object obj3, Target target, boolean z, boolean z2) {
                    return false;
                }
            }).memoryCache(true).diskCache(DiskCacheStrategy.ALL);
            if (obj instanceof ImageView) {
                preload = diskCache.build().into((ImageView) obj);
            } else if (obj instanceof Target) {
                preload = diskCache.build().into((Target) obj);
            } else {
                preload = diskCache.build().preload();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.u, str, preload);
            return;
        }
        GlideUtils.Builder imageCDNParams2 = GlideUtils.with(context).load(str2).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
        int i2 = this.t;
        GlideUtils.Builder diskCache2 = imageCDNParams2.override(i2, i2).transform(new com.bumptech.glide.load.resource.bitmap.h(context)).memoryCache(true).fade().diskCache(DiskCacheStrategy.ALL);
        if (obj instanceof ImageView) {
            diskCache2.build().into((ImageView) obj);
        } else if (obj instanceof Target) {
            diskCache2.build().into((Target) obj);
        }
    }

    public void d() {
        EditText editText;
        if (com.android.efix.d.c(new Object[0], this, f21392a, false, 12931).f1422a || (editText = this.c) == null) {
            return;
        }
        editText.clearFocus();
        this.c.setCursorVisible(false);
    }

    public boolean e(MotionEvent motionEvent) {
        int i;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, f21392a, false, 12932);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return false;
        }
        int[] iArr = {0, 0};
        EditText editText = this.c;
        if (editText != null) {
            editText.getLocationOnScreen(iArr);
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        EditText editText2 = this.c;
        if (editText2 != null) {
            i = editText2.getHeight();
        } else {
            i = 0;
        }
        int i3 = i + b2;
        EditText editText3 = this.c;
        if (editText3 != null) {
            i2 = editText3.getWidth();
        } else {
            i2 = 0;
        }
        return motionEvent.getRawX() <= ((float) b) || motionEvent.getRawX() >= ((float) (i2 + b)) || motionEvent.getRawY() <= ((float) b2) || motionEvent.getRawY() >= ((float) i3);
    }

    public void f() {
        View findViewById;
        ImageView imageView;
        if (com.android.efix.d.c(new Object[0], this, f21392a, false, 12933).f1422a) {
            return;
        }
        g(this.p.J());
        h(this.p.L(), this.p.M());
        i(this.p.N());
        j(this.p.I(), this.p.l());
        this.p.g();
        this.p.e(true);
        if (!this.q && (imageView = this.r) != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                if (this.y && this.A && (this.z || com.xunmeng.pinduoduo.aop_defensor.l.u(this.p.C()) == 0)) {
                    ((ConstraintLayout.LayoutParams) layoutParams).topMargin = 0;
                } else {
                    ((ConstraintLayout.LayoutParams) layoutParams).topMargin = ScreenUtil.dip2px(12.0f);
                }
                this.r.setLayoutParams(layoutParams);
            }
        }
        View view = this.m;
        if (view != null && (findViewById = view.findViewById(R.id.pdd_res_0x7f09054b)) != null) {
            ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                if (this.y && this.A && (this.z || com.xunmeng.pinduoduo.aop_defensor.l.u(this.p.C()) == 0)) {
                    ((ConstraintLayout.LayoutParams) layoutParams2).topMargin = 0;
                } else {
                    ((ConstraintLayout.LayoutParams) layoutParams2).topMargin = ScreenUtil.dip2px(12.0f);
                }
                findViewById.setLayoutParams(layoutParams2);
            }
        }
    }

    public void g(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f21392a, false, 12935).f1422a && !this.q && this.r != null) {
            E(str);
        }
    }

    public void h(CharSequence charSequence, CharSequence charSequence2) {
        if (com.android.efix.d.c(new Object[]{charSequence, charSequence2}, this, f21392a, false, 12936).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.v, charSequence);
        if (!TextUtils.isEmpty(charSequence2)) {
            this.w.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.w, charSequence2);
            return;
        }
        this.w.setVisibility(8);
    }

    public void i(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21392a, false, 12939).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.x.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, str);
            return;
        }
        this.x.setVisibility(8);
    }

    public void j(long j, long j2) {
        GoodsNumberLayoutN goodsNumberLayoutN;
        long j3;
        if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f21392a, false, 12941).f1422a || (goodsNumberLayoutN = this.b) == null) {
            return;
        }
        if (j <= 0) {
            j3 = 1;
        } else {
            j3 = j;
        }
        goodsNumberLayoutN.d(1L, j2, j3, false, false, false);
        this.p.d(j);
    }

    public void k(Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{set}, this, f21392a, false, 12950).f1422a && set != null && !set.isEmpty()) {
            for (String str : set) {
                if (!TextUtils.isEmpty(str)) {
                    F(str, null);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f21392a, false, 12954).f1422a && !aa.a() && view.getId() == R.id.iv_goods_img) {
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, com.pushsdk.a.d, (EasyTransitionOptions.ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.z(EasyTransitionOptions.a(this.r), 0));
            this.n.a(this.s, com.pushsdk.a.d, JSONFormatUtils.toJson(hashMap));
        }
    }

    public r(View view, a aVar, GoodsNumberLayoutN.a aVar2, q qVar, boolean z, boolean z2, boolean z3) {
        this.m = view;
        this.n = aVar;
        this.o = aVar2;
        this.p = qVar;
        this.q = z;
        this.y = z2;
        this.z = z3;
        if (view != null) {
            B(view);
        }
    }
}
