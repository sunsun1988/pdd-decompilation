package com.xunmeng.pinduoduo.sku_checkout.checkout.components.i;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.promotion.display.CanHiddenDisplayItem;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.sku.view.label.YellowLabelListView;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.g;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.g;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21309a;
    private ViewStub N;
    private ViewStub O;
    private View P;
    private View Q;
    private ImageView R;
    private String S;
    private int T;
    private Map<String, String> U;
    private String V;
    private YellowLabelListView W;
    private ViewGroup X;
    private TextView Y;
    private TextView Z;
    private TextView aa;
    private TextView ab;
    private TextView ac;
    private TextView ad;
    private ConstraintLayout ae;
    private TextView af;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b ag;
    private g ah;
    private List<com.xunmeng.pinduoduo.sku_service.entity.h> ai;
    private final boolean aj;
    private final boolean ak;
    private final boolean al;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.a am;
    private boolean an;
    public com.xunmeng.pinduoduo.sku_checkout.g.a b;
    public TextView c;
    public TextView e;
    public GoodsNumberLayoutN j;
    public EditText k;
    public a l;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.f m;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.f n;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void bR(String str, String str2, String str3);

        void bS();

        void bT(List<g.a> list, int i);
    }

    private com.xunmeng.pinduoduo.sku_service.entity.h aA(String str, List<com.xunmeng.pinduoduo.sku_service.entity.h> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, f21309a, false, 12893);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_service.entity.h) c.b;
        }
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_service.entity.h hVar = (com.xunmeng.pinduoduo.sku_service.entity.h) V.next();
                if (TextUtils.equals(str, hVar.b)) {
                    return hVar;
                }
            }
            return null;
        }
        return null;
    }

    private List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> aB(String str, List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, f21309a, false, 12894);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b bVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b) V.next();
            if (bVar != null && TextUtils.equals(bVar.c(), str)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aC */
    public int M() {
        float f;
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 12859);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        boolean p = p();
        if (!this.f) {
            if (!p) {
                i = ScreenUtil.dip2px(142.0f);
            } else {
                i = ScreenUtil.dip2px(167.0f);
            }
        } else {
            int measuredWidth = this.j.getMeasuredWidth();
            if (measuredWidth == 0) {
                this.j.measure(0, 0);
                measuredWidth = this.j.getMeasuredWidth();
            }
            if (p) {
                f = 55.0f;
            } else {
                f = 33.0f;
            }
            int dip2px = ScreenUtil.dip2px(f);
            int i2 = measuredWidth + dip2px;
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.bz()) {
                List<CanHiddenDisplayItem> aO = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aO(this.b.aZ().m);
                ArrayList arrayList = new ArrayList();
                if (aO != null && com.xunmeng.pinduoduo.aop_defensor.l.u(aO) > 0) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aO);
                    while (V.hasNext()) {
                        CanHiddenDisplayItem canHiddenDisplayItem = (CanHiddenDisplayItem) V.next();
                        if (canHiddenDisplayItem.getSpecialLocation() != 1) {
                            arrayList.add(canHiddenDisplayItem);
                        }
                    }
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
                    if (this.ak) {
                        CharSequence f2 = v.f(arrayList, -65536, this.ab, true, false);
                        if (!this.al) {
                            f2 = this.ab.getText();
                        }
                        int g = (int) com.xunmeng.pinduoduo.sku_checkout.i.e.g(f2, this.ab.getPaint());
                        if (g < ScreenUtil.dip2px(136.0f)) {
                            return ScreenUtil.getDisplayWidth(i().getContext()) - Math.max(i2, g + dip2px);
                        }
                    }
                    i = Math.max(i2, ScreenUtil.dip2px(136.0f) + dip2px);
                }
            }
            i = i2;
        }
        return ScreenUtil.getDisplayWidth(i().getContext()) - i;
    }

    private void ao(View view) {
        ImageView imageView;
        if (com.android.efix.d.c(new Object[]{view}, this, f21309a, false, 12843).f1422a) {
            return;
        }
        this.R = (ImageView) view.findViewById(R.id.iv_goods_img);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091b89);
        this.Z = (TextView) view.findViewById(R.id.pdd_res_0x7f0917f6);
        this.W = (YellowLabelListView) view.findViewById(R.id.pdd_res_0x7f090550);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f09185b);
        this.aa = (TextView) view.findViewById(R.id.pdd_res_0x7f09185c);
        this.X = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f09054b);
        this.e = (TextView) view.findViewById(R.id.tv_select_sku);
        this.ad = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6c);
        this.ae = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090ee6);
        this.af = (TextView) view.findViewById(R.id.pdd_res_0x7f0919b9);
        com.xunmeng.pinduoduo.sku.n.b.a(this.ae, this);
        GoodsNumberLayoutN goodsNumberLayoutN = (GoodsNumberLayoutN) view.findViewById(R.id.gnl);
        this.j = goodsNumberLayoutN;
        this.k = (EditText) goodsNumberLayoutN.findViewById(R.id.pdd_res_0x7f09061d);
        this.ab = (TextView) view.findViewById(R.id.pdd_res_0x7f091943);
        this.ac = (TextView) view.findViewById(R.id.pdd_res_0x7f091944);
        this.m = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.f((ViewGroup) view.findViewById(R.id.pdd_res_0x7f091265), 0);
        this.n = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.f((ViewGroup) view.findViewById(R.id.pdd_res_0x7f091266), 2);
        this.am = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.a(view, this.f);
        View findViewById = this.j.findViewById(R.id.pdd_res_0x7f090b43);
        if (findViewById != null) {
            findViewById.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_minus_goods_number));
        }
        View findViewById2 = this.j.findViewById(R.id.pdd_res_0x7f090b96);
        if (findViewById2 != null) {
            findViewById2.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_plus_goods_number));
        }
        this.k.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21310a;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (com.android.efix.d.c(new Object[]{editable}, this, f21310a, false, 12832).f1422a) {
                    return;
                }
                if (editable != null && editable.length() > 0 && editable.charAt(0) == '0') {
                    b.this.k.setText(editable.toString().replaceAll("^(0+)", com.pushsdk.a.d));
                }
                b.this.b.bb(b.this.K());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        if (!this.f && (imageView = this.R) != null) {
            imageView.setOnClickListener(this);
        }
        view.setFocusable(true);
        ImageView imageView2 = this.R;
        if (imageView2 != null) {
            imageView2.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_main_goods_img));
        }
        g gVar = new g(this.c, this.Y, this.aa, this.Z, this.X);
        this.ah = gVar;
        gVar.d = new g.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.c
            private final b b;

            @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.g.a
            public int a() {
                return this.b.M();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        this.ah.c = this.b;
        w();
    }

    private void ap(TextView textView, SkuIcon skuIcon, String str) {
        String text;
        if (com.android.efix.d.c(new Object[]{textView, skuIcon, str}, this, f21309a, false, 12851).f1422a) {
            return;
        }
        int measuredWidth = this.e.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = ar();
        }
        com.xunmeng.pinduoduo.sku.view.b bVar = new com.xunmeng.pinduoduo.sku.view.b(textView, skuIcon);
        int b = bVar.b();
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.ellipsize(str, this.e.getPaint(), measuredWidth - b, TextUtils.TruncateAt.END, false, new TextUtils.EllipsizeCallback() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.2
            @Override // android.text.TextUtils.EllipsizeCallback
            public void ellipsized(int i, int i2) {
            }
        }));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb);
        String text2 = skuIcon.getText();
        String str2 = com.pushsdk.a.d;
        if (text2 == null) {
            text = com.pushsdk.a.d;
        } else {
            text = skuIcon.getText();
        }
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) text);
        if (skuIcon.getTextSuffix() != null) {
            str2 = skuIcon.getTextSuffix();
        }
        append.append((CharSequence) str2);
        spannableStringBuilder.setSpan(bVar, sb.length(), spannableStringBuilder.length(), 33);
        this.e.setPadding(0, 0, 0, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
    }

    private void aq(TextView textView, final SkuIcon skuIcon, String str) {
        GlideCenterImageSpan glideCenterImageSpan;
        if (com.android.efix.d.c(new Object[]{textView, skuIcon, str}, this, f21309a, false, 12854).f1422a) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(skuIcon.getWidth());
        int dip2px2 = ScreenUtil.dip2px(skuIcon.getHeight());
        int measuredWidth = this.e.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = ar();
        }
        StringBuilder sb = new StringBuilder();
        int dip2px3 = ScreenUtil.dip2px(4.0f);
        sb.append(TextUtils.ellipsize(str, this.e.getPaint(), ((measuredWidth - dip2px) - 0) - dip2px3, TextUtils.TruncateAt.END, false, new TextUtils.EllipsizeCallback() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.3
            @Override // android.text.TextUtils.EllipsizeCallback
            public void ellipsized(int i, int i2) {
            }
        }));
        if (!TextUtils.isEmpty(skuIcon.getClickNotice())) {
            glideCenterImageSpan = new GlideCenterImageSpan(this.e, new GlideCenterImageSpan.a().n(skuIcon.getPictureUrl()).o(skuIcon.getClickUrl()).k(dip2px).l(dip2px2).q(dip2px3).r(0).p(0), new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21313a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f21313a, false, 12833).f1422a) {
                        return;
                    }
                    AlertDialogHelper.build(b.this.e.getContext()).content(skuIcon.getClickNotice()).showCloseBtn(true).confirm(ImString.getString((int) R.string.app_sku_common_known)).show();
                }
            });
        } else {
            glideCenterImageSpan = new GlideCenterImageSpan(this.e, new GlideCenterImageSpan.a().n(skuIcon.getPictureUrl()).k(dip2px).l(dip2px2).r(0).q(dip2px3).p(0), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.setSpan(glideCenterImageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.e.setPadding(0, 0, 0, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
    }

    private int ar() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 23162);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.f) {
            int px2dip = ScreenUtil.px2dip(this.j.getMeasuredWidth());
            if (px2dip == 0) {
                px2dip = 113;
            }
            i = px2dip + 21 + 12;
        } else {
            i = 142;
        }
        return ScreenUtil.getDisplayWidth(i().getContext()) - ScreenUtil.dip2px(i);
    }

    private int as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 23163);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int M = M() - ScreenUtil.dip2px(6.0f);
        int measuredWidth = this.j.getMeasuredWidth();
        if (measuredWidth == 0) {
            this.j.measure(0, 0);
            measuredWidth = this.j.getMeasuredWidth();
        }
        return M - measuredWidth;
    }

    private void at(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21309a, false, 12897).f1422a || TextUtils.equals(str, this.S)) {
            return;
        }
        this.S = str;
        au(str, this.R);
    }

    private void au(String str, Object obj) {
        String preload;
        if (com.android.efix.d.c(new Object[]{str, obj}, this, f21309a, false, 12865).f1422a) {
            return;
        }
        Context context = i().getContext();
        if (!x.a(context)) {
            return;
        }
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.U, str);
        if (TextUtils.isEmpty(str2)) {
            GlideUtils.Builder imageCDNParams = GlideUtils.with(context).load(str).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            int i = this.T;
            GlideUtils.Builder diskCache = imageCDNParams.override(i, i).transform(new com.bumptech.glide.load.resource.bitmap.h(context)).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21314a;

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj2, Object obj3, Target target, boolean z, boolean z2) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{obj2, obj3, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f21314a, false, 12834);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (b.this.l != null) {
                        b.this.l.bS();
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj2, Target target, boolean z) {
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
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.U, str, preload);
            return;
        }
        GlideUtils.Builder imageCDNParams2 = GlideUtils.with(context).load(str2).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
        int i2 = this.T;
        GlideUtils.Builder diskCache2 = imageCDNParams2.override(i2, i2).transform(new com.bumptech.glide.load.resource.bitmap.h(context)).memoryCache(true).fade().diskCache(DiskCacheStrategy.ALL);
        if (obj instanceof ImageView) {
            diskCache2.build().into((ImageView) obj);
        } else if (obj instanceof Target) {
            diskCache2.build().into((Target) obj);
        }
    }

    private void av(Iterator<String> it) {
        if (com.android.efix.d.c(new Object[]{it}, this, f21309a, false, 12872).f1422a) {
            return;
        }
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                au(next, null);
            }
        }
    }

    private List<com.xunmeng.pinduoduo.sku_service.entity.h> ax(List<com.xunmeng.pinduoduo.sku_service.entity.h> list) {
        List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> ab;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21309a, false, 12890);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.b.cn()) {
            list = new ArrayList<>();
        }
        if (this.b.bJ() != null) {
            ab = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ag).h(f.f21318a).j(null);
        } else {
            ab = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ab(this.b.aZ().m);
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ba() && com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aF(this.b.aZ().m)) {
            return ay(ab);
        }
        return az(list, ab);
    }

    private List<com.xunmeng.pinduoduo.sku_service.entity.h> ay(List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21309a, false, 12891);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return new ArrayList();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b bVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b) V.next();
            if (bVar != null) {
                arrayList.add(com.xunmeng.pinduoduo.sku.view.label.a.d(bVar.d(), bVar.e(), bVar.c(), bVar.f(), bVar.h(), bVar.i(), bVar.g()));
            }
        }
        return arrayList;
    }

    public void A(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21309a, false, 12880).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.i() && str != null && !TextUtils.isEmpty(str) && !this.b.bG() && !com.xunmeng.pinduoduo.aop_defensor.l.R("1", this.b.cg("forbiddenMultiChoose"))) {
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(6663725).impr().track();
            if (this.aj) {
                this.ae.setVisibility(8);
                return;
            }
            this.ae.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, str);
            return;
        }
        this.ae.setVisibility(8);
    }

    public void B(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f21309a, false, 12884).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(d.f21316a).h(e.f21317a).j(null);
        this.ag = bVar2;
        this.ah.h(bVar, bVar2);
        if (!this.b.bG()) {
            this.W.a(ax(this.ai), M());
        }
        aw(bVar);
    }

    public void C() {
        TextView textView;
        if (!com.android.efix.d.c(new Object[0], this, f21309a, false, 12874).f1422a && (textView = this.ab) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.pushsdk.a.d);
        }
    }

    public void E(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21309a, false, 12895).f1422a) {
            return;
        }
        this.ah.f(z);
    }

    public void F(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21309a, false, 12896).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.ad.setVisibility(8);
            return;
        }
        this.ad.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ad, str);
    }

    public void G(final boolean z, final String str) {
        long j;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, f21309a, false, 23168).f1422a && str != null) {
            boolean bC = com.xunmeng.pinduoduo.sku_checkout.i.a.bC();
            PddHandler mainHandler = HandlerBuilder.getMainHandler(ThreadBiz.Checkout);
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21315a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f21315a, false, 23149).f1422a) {
                        return;
                    }
                    if (z) {
                        b.this.n.j(str, b.this.J());
                    } else {
                        b.this.m.i(str);
                    }
                }
            };
            if (bC) {
                j = 100;
            } else {
                j = 0;
            }
            mainHandler.postDelayed("CheckoutProductView#showTopLegoView", runnable, j);
        }
    }

    public void H(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21309a, false, 23169).f1422a) {
            return;
        }
        if (z) {
            this.n.k();
        } else {
            this.m.k();
        }
    }

    public boolean I(List<com.xunmeng.pinduoduo.sku_service.entity.h> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21309a, false, 12899);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        this.ai = list;
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ba() || this.an) {
            this.W.a(ax(list), M());
        }
        this.an = false;
        return true;
    }

    public int J() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 12857);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        boolean p = p();
        if (!this.f) {
            if (!p) {
                i = 142;
            } else {
                i = 167;
            }
            return ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(i().getContext())) - i;
        }
        return ScreenUtil.px2dip(M());
    }

    public int K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 12900);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.k.getText() == null) {
            return 1;
        }
        try {
            String obj = this.k.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                return Integer.parseInt(obj);
            }
        } catch (Exception e) {
            Logger.e("CheckoutProductView", e);
        }
        return 1;
    }

    public void L() {
        if (com.android.efix.d.c(new Object[0], this, f21309a, false, 12889).f1422a) {
            return;
        }
        this.ah.i();
        this.m.l();
        this.n.l();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21309a, false, 12837).f1422a) {
            return;
        }
        this.T = ScreenUtil.getDisplayWidth(view.getContext()) / 3;
        this.N = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e22);
        this.O = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e23);
        q(this.f);
    }

    public void o(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21309a, false, 12841).f1422a) {
            return;
        }
        this.am.h(z, this.b.aZ());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21309a, false, 12881).f1422a || aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.iv_goods_img && this.l != null) {
            HashMap hashMap = new HashMap(2);
            ArrayList<EasyTransitionOptions.ViewAttrs> a2 = EasyTransitionOptions.a(this.R);
            if (a2 != null && com.xunmeng.pinduoduo.aop_defensor.l.v(a2) > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, com.pushsdk.a.d, (EasyTransitionOptions.ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.z(a2, 0));
                this.l.bR(this.S, this.V, JSONFormatUtils.toJson(hashMap));
            }
        }
        if (id == R.id.pdd_res_0x7f090ee6 && this.l != null && view.getVisibility() == 0) {
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(6663725).click().track();
            this.l.bT(null, 1);
        }
    }

    public boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 23160);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !TextUtils.isEmpty(this.b.aZ().Y);
    }

    public void q(boolean z) {
        View view;
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21309a, false, 23161).f1422a) {
            return;
        }
        this.f = z;
        if (this.f) {
            if (this.O.getParent() != null) {
                this.O.inflate();
                this.Q = i().findViewById(R.id.pdd_res_0x7f09054e);
            }
        } else if (this.N.getParent() != null) {
            this.N.inflate();
            this.P = i().findViewById(R.id.pdd_res_0x7f09054d);
        }
        View view2 = this.P;
        if (view2 != null) {
            if (this.f) {
                i = 8;
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i);
        }
        View view3 = this.Q;
        if (view3 != null) {
            if (!this.f) {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, i2);
        }
        if (this.f) {
            view = this.Q;
        } else {
            view = this.P;
        }
        ao(view);
        this.S = null;
    }

    public String r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21309a, false, 12846);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ah.j();
    }

    public void s(CharSequence charSequence, CharSequence charSequence2) {
        if (com.android.efix.d.c(new Object[]{charSequence, charSequence2}, this, f21309a, false, 12847).f1422a) {
            return;
        }
        this.ah.g(charSequence, charSequence2);
    }

    public void t(String str, SkuIcon skuIcon) {
        String str2;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{str, skuIcon}, this, f21309a, false, 12848).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.setVisibility(8);
            return;
        }
        if ((this.b.h == null || !this.b.h.E()) ? false : false) {
            str2 = ImString.get(R.string.app_sku_checkout_selection_text_selected);
        } else {
            str2 = ImString.get(R.string.app_sku_checkout_selection_text_selecting);
        }
        this.e.setVisibility(0);
        if (skuIcon != null) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.K() && !TextUtils.isEmpty(skuIcon.getText())) {
                TextView textView = this.e;
                ap(textView, skuIcon, str2 + str);
                return;
            }
            TextView textView2 = this.e;
            aq(textView2, skuIcon, str2 + str);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str2);
        spannableStringBuilder.append((CharSequence) str);
        this.e.setPadding(0, ScreenUtil.dip2px(3.0f), 0, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
        this.e.setMovementMethod(null);
    }

    public void u(int i, CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), charSequence}, this, f21309a, false, 12860).f1422a) {
            return;
        }
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            this.W.a(null, M());
        } else {
            this.W.a(Collections.singletonList(com.xunmeng.pinduoduo.sku.view.label.a.c(0L, String.valueOf(charSequence), null)), M());
        }
    }

    public void v(Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{set}, this, f21309a, false, 12869).f1422a && set != null && !set.isEmpty()) {
            av(set.iterator());
        }
    }

    public void w() {
        ImageView imageView;
        if (!com.android.efix.d.c(new Object[0], this, f21309a, false, 23164).f1422a && !this.f && (imageView = this.R) != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = ScreenUtil.dip2px(109.0f);
            layoutParams.height = ScreenUtil.dip2px(109.0f);
        }
    }

    public void x() {
        if (com.android.efix.d.c(new Object[0], this, f21309a, false, 12873).f1422a) {
            return;
        }
        this.k.clearFocus();
        this.k.setCursorVisible(false);
    }

    public boolean y(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, f21309a, false, 12877);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return false;
        }
        int[] iArr = {0, 0};
        this.k.getLocationOnScreen(iArr);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        return motionEvent.getRawX() <= ((float) b) || motionEvent.getRawX() >= ((float) (this.k.getWidth() + b)) || motionEvent.getRawY() <= ((float) b2) || motionEvent.getRawY() >= ((float) (this.k.getHeight() + b2));
    }

    public void z(SkuItem skuItem, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{skuItem, str, str2}, this, f21309a, false, 12879).f1422a) {
            return;
        }
        this.V = str2;
        at(str);
    }

    private void aw(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        TextView textView;
        int as;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f21309a, false, 12886).f1422a || (textView = this.ab) == null || bVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.pushsdk.a.d);
        TextView textView2 = this.ac;
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, com.pushsdk.a.d);
            this.ac.setVisibility(8);
        }
        List<CanHiddenDisplayItem> aO = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aO(bVar.m);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (aO != null && com.xunmeng.pinduoduo.aop_defensor.l.u(aO) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aO);
            while (V.hasNext()) {
                CanHiddenDisplayItem canHiddenDisplayItem = (CanHiddenDisplayItem) V.next();
                canHiddenDisplayItem.setFontSize(13);
                if (canHiddenDisplayItem.getSpecialLocation() == 1) {
                    arrayList2.add(canHiddenDisplayItem);
                } else {
                    if (!TextUtils.isEmpty(canHiddenDisplayItem.getUrl())) {
                        canHiddenDisplayItem.setMargins(Arrays.asList(0, 0, 2, 1));
                    }
                    arrayList.add(canHiddenDisplayItem);
                }
            }
            if (this.f) {
                as = ScreenUtil.dip2px(136.0f);
            } else {
                as = as();
            }
            SpannableStringBuilder f = v.f(arrayList, -65536, this.ab, true, false);
            if (TextUtils.isEmpty(f)) {
                return;
            }
            if (((int) com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.ab.getPaint(), f, Integer.MAX_VALUE).getLineWidth(0)) > as) {
                i = 12;
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V2.hasNext()) {
                    ((CanHiddenDisplayItem) V2.next()).setFontSize(12);
                }
                SpannableStringBuilder f2 = v.f(arrayList, -65536, this.ab, true, false);
                if (((int) com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.ab.getPaint(), f2, Integer.MAX_VALUE).getLineWidth(0)) > as) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                    while (V3.hasNext()) {
                        CanHiddenDisplayItem canHiddenDisplayItem2 = (CanHiddenDisplayItem) V3.next();
                        if (!canHiddenDisplayItem2.isCanHidden()) {
                            arrayList3.add(canHiddenDisplayItem2);
                        }
                    }
                    spannableStringBuilder = v.f(arrayList3, -65536, this.ab, true, false);
                } else {
                    spannableStringBuilder = f2;
                }
                if (((int) com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.ab.getPaint(), spannableStringBuilder, Integer.MAX_VALUE).getLineWidth(0)) > as) {
                    return;
                }
            } else {
                spannableStringBuilder = f;
                i = 13;
            }
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                if (this.f) {
                    int measuredWidth = this.j.getMeasuredWidth();
                    int lineWidth = (int) com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.ab.getPaint(), spannableStringBuilder, Integer.MAX_VALUE).getLineWidth(0);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    if (measuredWidth > lineWidth) {
                        i2 = 17;
                    } else {
                        i2 = 8388613;
                    }
                    layoutParams.gravity = i2;
                    layoutParams.topMargin = ScreenUtil.dip2px(6.0f);
                    this.ab.setLayoutParams(layoutParams);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, spannableStringBuilder);
                this.ab.setTextSize(i);
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.ch() && this.ac != null) {
                    if (!arrayList2.isEmpty()) {
                        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList2);
                        while (V4.hasNext()) {
                            DisplayItem displayItem = (DisplayItem) V4.next();
                            if (!TextUtils.isEmpty(displayItem.getUrl()) && displayItem.getRichType() == 1) {
                                displayItem.setMargins(Arrays.asList(0, 0, 0, 1));
                            }
                        }
                        this.ac.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ac, v.f(arrayList2, -65536, this.ac, true, false));
                    } else {
                        this.ac.setVisibility(8);
                    }
                }
                EventTrackSafetyUtils.with(this.ab.getContext()).pageElSn(7884689).impr().track();
            }
        }
    }

    private List<com.xunmeng.pinduoduo.sku_service.entity.h> az(List<com.xunmeng.pinduoduo.sku_service.entity.h> list, List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> list2) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2}, this, f21309a, false, 12892);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (this.b.bJ() == null) {
            z = true;
        } else {
            z = false;
        }
        List<String> aE = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aE(z, this.b.aZ().m);
        if (aE != null && !aE.isEmpty()) {
            for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(aE) - 1; u >= 0; u--) {
                String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(aE, u);
                List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> aB = aB(str, list2);
                com.xunmeng.pinduoduo.sku_service.entity.h aA = aA(str, arrayList);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(aB) > 0) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aB);
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b bVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b) V.next();
                        if (aA != null) {
                            aA.f21750a = bVar.e();
                        } else {
                            com.xunmeng.pinduoduo.aop_defensor.l.C(arrayList, 0, com.xunmeng.pinduoduo.sku.view.label.a.d(bVar.d(), bVar.e(), str, bVar.f(), bVar.h(), bVar.i(), bVar.g()));
                        }
                    }
                } else if (aA != null) {
                    arrayList.remove(aA);
                }
            }
        }
        return arrayList;
    }

    public void D(com.xunmeng.pinduoduo.sku_checkout.g.a aVar) {
        this.b = aVar;
        this.ah.c = aVar;
        this.m.f = aVar;
        this.n.f = aVar;
    }

    public b(View view, a.InterfaceC0863a interfaceC0863a, boolean z) {
        super(view, interfaceC0863a, z);
        this.U = new HashMap(16);
        this.aj = com.xunmeng.pinduoduo.sku_checkout.i.a.bq();
        this.ak = com.xunmeng.pinduoduo.sku_checkout.i.a.bY();
        this.al = com.xunmeng.pinduoduo.sku_checkout.i.a.cg();
        this.an = true;
    }
}
