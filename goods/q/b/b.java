package com.xunmeng.pinduoduo.goods.q.b;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends a {
    public TextView d;
    private ImageView h;

    @Override // com.xunmeng.pinduoduo.goods.q.b.a
    protected boolean b(int i) {
        return 14 == i || 6 == i || 1 == i || 11 == i || 3 == i || 4 == i || 12 == i;
    }

    public void e(final View view, final View view2, final int i) {
        if (view != null && view2 != null) {
            ThreadPool.getInstance().uiTaskWithView(view, ThreadBiz.Goods, "DarkHintPop#try2Show", new Runnable() { // from class: com.xunmeng.pinduoduo.goods.q.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    int left;
                    int right;
                    if (x.b(view.getContext()) && (left = view2.getLeft()) != (right = view2.getRight())) {
                        b.this.g(view, (left + right) / 2, i);
                    }
                }
            });
        }
    }

    public void f(String str) {
        com.xunmeng.pinduoduo.goods.utils.b.r(this.d, str);
    }

    public void g(View view, int i, int i2) {
        int i3;
        int i4 = com.xunmeng.pinduoduo.goods.utils.a.g;
        int i5 = com.xunmeng.pinduoduo.goods.utils.a.q;
        int width = view.getWidth();
        int g = ay.g(this.d);
        int i6 = i - (g / 2);
        int max = Math.max(0, Math.min(i6, width - g));
        if (max == i6) {
            i3 = (g - i5) / 2;
        } else {
            i3 = (i - max) - (i5 / 2);
        }
        com.xunmeng.pinduoduo.goods.utils.b.d(this.h, Math.max(i3, i4));
        if (j.f()) {
            if (c()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073E0", "0");
                return;
            } else {
                showAsDropDown(view, max, i2);
                return;
            }
        }
        showAsDropDown(view, max, i2);
    }

    public b(Context context) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.goods.popup.nofocus.BaseGoodsPop");
        setTouchable(false);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable());
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07c8, (ViewGroup) null);
        this.h = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f0909be);
        this.d = (TextView) inflate.findViewById(R.id.tv_content);
        setContentView(inflate);
    }
}
