package com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupWindow;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.e;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements e {
    private PopupWindow f;
    private RecyclerView g;
    private final b h = new b();

    public void b(ViewGroup viewGroup, EditText editText) {
        int i = -2;
        if (this.f == null) {
            View inflate = LayoutInflater.from(editText.getContext()).inflate(R.layout.pdd_res_0x7f0c0535, viewGroup, false);
            PopupWindow popupWindow = new PopupWindow(inflate, -2, -2);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            this.f = popupWindow;
            popupWindow.setOutsideTouchable(true);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f0912ef);
            this.g = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
            this.g.setAdapter(this.h);
        }
        int itemCount = this.h.getItemCount();
        if (itemCount > 0) {
            if (itemCount > 3) {
                i = ScreenUtil.dip2px(160.0f);
            }
            this.f.setHeight(i);
        }
        if (this.f.isShowing()) {
            this.f.dismiss();
        }
        this.f.showAsDropDown(editText, ScreenUtil.dip2px(-7.0f), ScreenUtil.dip2px(-8.0f));
    }

    public void c() {
        PopupWindow popupWindow = this.f;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f.dismiss();
        }
    }

    public void d(e.a aVar) {
        this.h.f21463a = aVar;
    }

    public void e(List<String> list) {
        this.h.d(list);
    }

    public void a(ViewGroup viewGroup, List<String> list, EditText editText) {
        e(list);
        b(viewGroup, editText);
    }
}
