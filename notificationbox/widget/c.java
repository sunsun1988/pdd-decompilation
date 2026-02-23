package com.xunmeng.pinduoduo.notificationbox.widget;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends PopupWindow {
    private final LinearLayout i;
    private final TextView j;
    private double k;
    private double l;

    public void a(final String str, com.google.gson.g gVar) {
        int i;
        this.l = ScreenUtil.dip2px(29.0f);
        TextPaint paint = this.j.getPaint();
        if (gVar != null && gVar.f() > 0) {
            this.i.removeAllViews();
            double d = 0.0d;
            for (int i2 = 0; i2 < gVar.f(); i2++) {
                JsonElement g = gVar.g(i2);
                if (g instanceof JsonObject) {
                    JsonObject jsonObject = (JsonObject) g;
                    final String str2 = (String) m.a.a(jsonObject).g(d.f18573a).g(e.f18574a).b();
                    final String str3 = (String) m.a.a(jsonObject).g(f.f18575a).g(g.f18576a).b();
                    final String str4 = (String) m.a.a(jsonObject).g(h.f18577a).g(i.f18578a).b();
                    if (!TextUtils.isEmpty(str4)) {
                        i = ScreenUtil.dip2px(19.0f);
                    } else {
                        i = 0;
                    }
                    double max = Math.max(com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str2) + i + ScreenUtil.dip2px(42.0f), d);
                    this.k = max;
                    this.i.setLayoutParams(new LinearLayout.LayoutParams((int) max, -2));
                    final View N = com.xunmeng.pinduoduo.aop_defensor.l.N(getContentView().getContext(), R.layout.pdd_res_0x7f0c0391, null);
                    N.setLayoutParams(new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(44.0f)));
                    m.a((TextView) N.findViewById(R.id.pdd_res_0x7f091bdc), new com.xunmeng.pinduoduo.chat.api.foundation.c(str2) { // from class: com.xunmeng.pinduoduo.notificationbox.widget.j

                        /* renamed from: a  reason: collision with root package name */
                        private final String f18579a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) obj, this.f18579a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18579a = str2;
                        }
                    });
                    m.a((ImageView) N.findViewById(R.id.pdd_res_0x7f09268c), new com.xunmeng.pinduoduo.chat.api.foundation.c(str4) { // from class: com.xunmeng.pinduoduo.notificationbox.widget.k

                        /* renamed from: a  reason: collision with root package name */
                        private final String f18580a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            c.d(this.f18580a, (ImageView) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18580a = str4;
                        }
                    });
                    if (i2 == 0) {
                        N.setBackgroundResource(R.drawable.pdd_res_0x7f07031f);
                    } else if (i2 == gVar.f() - 1) {
                        N.setBackgroundResource(R.drawable.pdd_res_0x7f07031e);
                    } else {
                        N.setBackgroundResource(R.drawable.pdd_res_0x7f07031d);
                    }
                    N.setTag(str2);
                    N.setOnClickListener(new View.OnClickListener(this, str3, str, N) { // from class: com.xunmeng.pinduoduo.notificationbox.widget.l

                        /* renamed from: a  reason: collision with root package name */
                        private final c f18581a;
                        private final String b;
                        private final String c;
                        private final View d;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f18581a.c(this.b, this.c, this.d, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18581a = this;
                            this.b = str3;
                            this.c = str;
                            this.d = N;
                        }
                    });
                    double d2 = this.l;
                    double dip2px = ScreenUtil.dip2px(44.0f);
                    Double.isNaN(dip2px);
                    this.l = d2 + dip2px;
                    if (i2 == 0) {
                        NewEventTrackerUtils.with(N.getContext()).pageElSn(4390502).append("msg_group", str).append("sub_menu_type", str2).impr().track();
                    }
                    this.i.addView(N);
                    if (i2 < gVar.f() - 1) {
                        View view = new View(getContentView().getContext());
                        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
                        com.xunmeng.pinduoduo.notificationbox.utils.b.a(view, ScreenUtil.dip2px(12.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                        view.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#19000000"));
                        this.l += 1.0d;
                        this.i.addView(view);
                    }
                    d = max;
                }
            }
        }
    }

    public c(View view) {
        super(view.getContext());
        com.xunmeng.pinduoduo.amui.popupwindow.c cVar;
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        View inflate = LayoutInflater.from(view.getContext()).inflate(R.layout.pdd_res_0x7f0c0390, (ViewGroup) view, false);
        setBackgroundDrawable(new ColorDrawable());
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091838);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f73);
        this.i = linearLayout;
        Drawable background = linearLayout.getBackground();
        if (background instanceof com.xunmeng.pinduoduo.amui.popupwindow.c) {
            cVar = (com.xunmeng.pinduoduo.amui.popupwindow.c) background;
        } else {
            cVar = new com.xunmeng.pinduoduo.amui.popupwindow.c(linearLayout);
        }
        cVar.f6415a = ScreenUtil.dip2px(4.0f);
        cVar.g = ScreenUtil.dip2px(5.0f);
        cVar.b = 0;
        cVar.i = -1;
        cVar.h = 419430400;
        setContentView(inflate);
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setAnimationStyle(R.style.pdd_res_0x7f110284);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(String str, ImageView imageView) {
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            GlideUtils.with(imageView.getContext()).load(str).into(imageView);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
    }

    public void b(View view) {
        double right = (view.getRight() + view.getLeft()) >> 1;
        Double.isNaN(right);
        int i = (int) (right - (this.k / 2.0d));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        showAtLocation(view, 0, i, (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) - ((int) this.l)) - ScreenUtil.dip2px(7.0f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, String str2, View view, View view2) {
        RouterService.getInstance().go(getContentView().getContext(), str, null);
        dismiss();
        NewEventTrackerUtils.with(view2.getContext()).pageElSn(4390502).append("msg_group", str2).append("sub_menu_type", view.getTag()).click().track();
    }
}
