package com.xunmeng.pinduoduo.goods.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.PopupAction;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends BaseAdapter {
    private List<PopupAction> b;
    private LayoutInflater c;

    @Override // android.widget.Adapter
    /* renamed from: a */
    public PopupAction getItem(int i) {
        List<PopupAction> list = this.b;
        if (list != null && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return (PopupAction) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PopupAction> list = this.b;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        if (view == null) {
            if (this.c == null) {
                this.c = LayoutInflater.from(viewGroup.getContext());
            }
            view = this.c.inflate(R.layout.pdd_res_0x7f0c0779, viewGroup, false);
        }
        if (i == 0) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700e1);
        } else if (i == getCount() - 1) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d8);
        } else {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d9);
        }
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.icon);
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        PopupAction item = getItem(i);
        if (item != null) {
            if (item.getIconSize() >= 0) {
                i2 = item.getIconSize();
            } else {
                i2 = 18;
            }
            iconSVGView.setSVG(com.xunmeng.pinduoduo.basekit.commonutil.b.a(item.getIcon()), ScreenUtil.dip2px(i2), "#D2D2D2");
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, item.getName());
            ay.j(view, item.getName());
            view.setOnClickListener(item.getAction());
        }
        return view;
    }

    public z(List<PopupAction> list) {
        this.b = list;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
