package com.xunmeng.pinduoduo.goods.widget;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ad extends PopupWindow implements ag {

    /* renamed from: a  reason: collision with root package name */
    public Context f16254a;
    public String b;

    public static void d(TitleView titleView) {
        final WeakReference weakReference = new WeakReference(titleView);
        ThreadPool.getInstance().uiTaskWithView(titleView, ThreadBiz.Goods, "GoodsNameTips#tryToShow#ShowTitleTips", new Runnable(weakReference) { // from class: com.xunmeng.pinduoduo.goods.widget.ae

            /* renamed from: a  reason: collision with root package name */
            private final WeakReference f16256a;

            @Override // java.lang.Runnable
            public void run() {
                ad.f(this.f16256a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16256a = weakReference;
            }
        });
    }

    public void c(View view, int i, int i2) {
        boolean z;
        float f;
        View inflate = LayoutInflater.from(this.f16254a).inflate(R.layout.pdd_res_0x7f0c07c9, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_content);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.b);
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f0909be);
        if (textView.getPaint() != null) {
            float paddingLeft = textView.getPaddingLeft() + textView.getPaddingRight() + textView.getPaint().measureText(this.b);
            float dip2px = ScreenUtil.dip2px(15.0f);
            float dip2px2 = ScreenUtil.dip2px(4.0f);
            float f2 = paddingLeft / 2.0f;
            float f3 = i - f2;
            int max = (int) Math.max(0.0f, Math.min(f3, view.getWidth() - paddingLeft));
            if (max == ((int) f3)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f = f2 - (dip2px / 2.0f);
            } else {
                f = (i - max) - (dip2px / 2.0f);
            }
            findViewById.setTranslationX(Math.max(Math.min(f, paddingLeft - (2.0f * dip2px2)), dip2px2));
            i = max;
        }
        setContentView(inflate);
        h();
        showAsDropDown(view, i, i2);
        Context context = this.f16254a;
        if (context instanceof LifecycleOwner) {
            GoodsViewModel.postDelayed((LifecycleOwner) context, 5000L, new Runnable() { // from class: com.xunmeng.pinduoduo.goods.widget.ad.1
                @Override // java.lang.Runnable
                public void run() {
                    if (com.xunmeng.pinduoduo.util.a.c(ad.this.f16254a)) {
                        return;
                    }
                    ad.this.dismiss();
                }
            });
        }
    }

    public ad(Context context, String str) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.f16254a = context;
        setClippingEnabled(false);
        this.b = str;
        setBackgroundDrawable(new ColorDrawable());
        setOutsideTouchable(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(WeakReference weakReference) {
        int left;
        int right;
        TitleView titleView = (TitleView) weakReference.get();
        if (com.aimi.android.common.auth.b.K() && titleView != null) {
            View lastShownSuffixChild = titleView.getLastShownSuffixChild();
            Context context = titleView.getContext();
            if (lastShownSuffixChild != null && com.xunmeng.pinduoduo.util.x.b(context)) {
                List<View> suffixChildren = titleView.getSuffixChildren();
                int lastIndexOf = suffixChildren.lastIndexOf(lastShownSuffixChild);
                String str = null;
                while (true) {
                    if (lastIndexOf < 0) {
                        break;
                    }
                    lastShownSuffixChild = (View) com.xunmeng.pinduoduo.aop_defensor.l.y(suffixChildren, lastIndexOf);
                    Object tag = lastShownSuffixChild.getTag();
                    if (tag instanceof String) {
                        str = (String) tag;
                        break;
                    }
                    lastIndexOf--;
                }
                if (!TextUtils.isEmpty(str)) {
                    if (!com.xunmeng.pinduoduo.goods.helper.c.e().getBoolean(com.xunmeng.pinduoduo.goods.helper.c.b + str, false) && (left = lastShownSuffixChild.getLeft()) != (right = lastShownSuffixChild.getRight())) {
                        ad adVar = new ad(context, str);
                        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.goods.widget.GoodsNameTips");
                        adVar.c(titleView, (left + right) / 2, com.xunmeng.pinduoduo.goods.utils.a.f);
                        com.xunmeng.pinduoduo.goods.helper.c.e().edit().putBoolean(com.xunmeng.pinduoduo.goods.helper.c.b + str, true).apply();
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.ag
    public PopupWindow e() {
        return this;
    }

    public void h() {
        ah.b(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.ag
    public void g(com.xunmeng.pinduoduo.goods.o.a aVar, PopupWindow popupWindow) {
        ah.a(this, aVar, popupWindow);
    }
}
