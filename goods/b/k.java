package com.xunmeng.pinduoduo.goods.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.comment.OuterLabel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k extends BaseAdapter {
    private List<OuterLabel> c;

    public boolean a(List<OuterLabel> list) {
        if (list != null && !list.isEmpty()) {
            this.c = list;
            notifyDataSetChanged();
            return true;
        }
        return false;
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public OuterLabel getItem(int i) {
        if (this.c != null && i >= 0 && i < getCount()) {
            return (OuterLabel) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<OuterLabel> list = this.c;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        d dVar;
        if (view == null) {
            dVar = new d(viewGroup.getContext());
            view2 = dVar.f15662a;
            if (view2 != null) {
                view2.setTag(dVar);
            }
            dVar.b.getLayoutParams().height = ScreenUtil.dip2px(29.0f);
        } else {
            view2 = view;
            dVar = (d) view.getTag();
        }
        OuterLabel item = getItem(i);
        if (item != null) {
            dVar.c(item.getText());
        }
        return view2;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
