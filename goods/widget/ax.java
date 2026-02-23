package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class ax implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    private static final int f16274a;
    private static final int b;
    private static final int c;
    private static final int d;
    private static final int e;
    private static final int i;
    private static final int j;
    protected PopupWindow h;
    private TextView k;
    private View l;
    private TextView m;
    private ImageView n;

    protected abstract void f(PopupWindow popupWindow, View view);

    protected abstract void g(PopupWindow popupWindow, View view);

    static {
        int i2 = com.xunmeng.android_ui.a.a.f;
        f16274a = i2;
        int i3 = com.xunmeng.android_ui.a.a.d + com.xunmeng.android_ui.a.a.j;
        b = i3;
        int i4 = com.xunmeng.android_ui.a.a.n;
        c = i4;
        d = i4 + com.xunmeng.android_ui.a.a.v;
        int i5 = com.xunmeng.android_ui.a.a.r + com.xunmeng.android_ui.a.a.v;
        e = i5;
        int i6 = i2 + i3 + i5;
        i = i6;
        j = i5 + i6;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.m) {
            g(this.h, view);
        } else {
            f(this.h, view);
        }
    }

    private void o(View view) {
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f0917e4);
        this.l = view.findViewById(R.id.pdd_res_0x7f091dda);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f0917e8);
        this.n = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c5a);
        this.k.setOnClickListener(this);
        this.m.setOnClickListener(this);
        if (com.xunmeng.pinduoduo.goods.util.j.bW()) {
            String string = ImString.getString((int) R.string.goods_detail_new_script_search);
            if (!TextUtils.isEmpty(string)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, string);
            }
        }
        if (this.n.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
            layoutParams.leftToLeft = this.l.getId();
            layoutParams.rightToRight = this.l.getId();
        }
        this.m.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 0);
        TextView textView = this.k;
        int i2 = b;
        textView.setPadding(i2, 0, i2, 0);
        this.k.getLayoutParams().width = -2;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        boolean z;
        int i2;
        Context context = view.getContext();
        if (!com.xunmeng.pinduoduo.util.x.b(context)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) < ScreenUtil.getDisplayHeight(context) / 4) {
            z = true;
        } else {
            z = false;
        }
        PopupWindow popupWindow = new PopupWindow(context);
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        int i3 = j;
        popupWindow.setWidth(i3);
        popupWindow.setClippingEnabled(false);
        popupWindow.setHeight(-2);
        if (z) {
            i2 = R.layout.pdd_res_0x7f0c07b3;
        } else {
            i2 = R.layout.pdd_res_0x7f0c07b2;
        }
        View inflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) null);
        o(inflate);
        popupWindow.setContentView(inflate);
        popupWindow.setBackgroundDrawable(new ColorDrawable());
        popupWindow.setOutsideTouchable(true);
        try {
            if (z) {
                popupWindow.showAsDropDown(view, (view.getWidth() / 2) - (i3 / 2), f16274a);
            } else {
                popupWindow.showAsDropDown(view, (view.getWidth() / 2) - (i3 / 2), (-view.getHeight()) - d);
            }
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(context, "GoodsDetail.ShowTextSelectWindow#longClick", e2);
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(5263224).o().p();
        this.h = popupWindow;
        return true;
    }
}
