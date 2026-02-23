package com.xunmeng.pinduoduo.search.o;

import android.arch.lifecycle.Lifecycle;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.o.a;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static PopupWindow a(View view, Context context, List<String> list, boolean z, final a.InterfaceC0830a interfaceC0830a) {
        FragmentActivity fragmentActivity;
        float f;
        String str;
        int i;
        float f2;
        int dip2px;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && fragmentActivity.getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED) && !fragmentActivity.isFinishing()) {
            final PopupWindow popupWindow = new PopupWindow(context);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            LayoutInflater from = LayoutInflater.from(context);
            popupWindow.setWidth(-1);
            popupWindow.setHeight(-2);
            if (z) {
                f = 77.0f;
            } else {
                f = 96.0f;
            }
            int dip2px2 = ScreenUtil.dip2px(f);
            popupWindow.setWidth(dip2px2);
            popupWindow.setClippingEnabled(false);
            View inflate = from.inflate(R.layout.pdd_res_0x7f0c04e3, (ViewGroup) null);
            inflate.setOnClickListener(new View.OnClickListener(popupWindow) { // from class: com.xunmeng.pinduoduo.search.o.d

                /* renamed from: a  reason: collision with root package name */
                private final PopupWindow f20362a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f20362a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20362a = popupWindow;
                }
            });
            BubbleShadowView bubbleShadowView = (BubbleShadowView) inflate.findViewById(R.id.pdd_res_0x7f091698);
            if (bubbleShadowView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bubbleShadowView.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (z) {
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(41.0f);
                    }
                    marginLayoutParams.topMargin = dip2px;
                    bubbleShadowView.setLayoutParams(marginLayoutParams);
                }
                if (z) {
                    f2 = 9.0f;
                } else {
                    f2 = 8.0f;
                }
                bubbleShadowView.setTriangleLength(ScreenUtil.dip2px(f2));
                bubbleShadowView.setTriangleShowRatio(0.5f);
            }
            ListView listView = (ListView) inflate.findViewById(R.id.pdd_res_0x7f091116);
            if (view instanceof TextView) {
                str = ((TextView) view).getText().toString();
            } else {
                str = com.pushsdk.a.d;
            }
            a aVar = new a(list, str, z);
            aVar.a(new a.InterfaceC0830a(interfaceC0830a, popupWindow) { // from class: com.xunmeng.pinduoduo.search.o.e
                private final a.InterfaceC0830a b;
                private final PopupWindow c;

                @Override // com.xunmeng.pinduoduo.search.o.a.InterfaceC0830a
                public void a(String str2) {
                    c.c(this.b, this.c, str2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = interfaceC0830a;
                    this.c = popupWindow;
                }
            });
            if (listView != null) {
                listView.setAdapter((ListAdapter) aVar);
            }
            popupWindow.setContentView(inflate);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(false);
            try {
                int measuredWidth = (view.getMeasuredWidth() - dip2px2) / 2;
                if (z) {
                    i = ScreenUtil.dip2px(1.0f);
                } else {
                    i = -ScreenUtil.dip2px(41.0f);
                }
                popupWindow.showAsDropDown(view, measuredWidth, i);
                return popupWindow;
            } catch (Exception e) {
                Logger.e("search#SearchTypeSwitchHelper", e);
                com.xunmeng.pinduoduo.app_search_common.g.c.a(5773, "SearchTypeSwitchHelper#showListDown" + e.toString());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(a.InterfaceC0830a interfaceC0830a, PopupWindow popupWindow, String str) {
        if (interfaceC0830a != null) {
            interfaceC0830a.a(str);
        }
        popupWindow.dismiss();
    }

    public static String b(String str) {
        char c;
        if (l.i(str) == 3343892 && l.R(str, "mall")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c != 0) {
            return ImString.get(R.string.app_search_type_goods);
        }
        return ImString.get(R.string.app_search_type_mall);
    }
}
