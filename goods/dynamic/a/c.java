package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder a(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, Map<Object, RecyclerView.ViewHolder> map) {
        if (viewGroup != null && layoutInflater != null) {
            if (i != 16455434) {
                switch (i) {
                    case 16455424:
                        return com.xunmeng.pinduoduo.goods.holder.decoration.i.w(viewGroup, layoutInflater);
                    case 16455425:
                        return com.xunmeng.pinduoduo.goods.holder.decoration.j.v(viewGroup, layoutInflater);
                    case 16455426:
                        return com.xunmeng.pinduoduo.goods.holder.decoration.k.v(viewGroup, layoutInflater);
                    case 16455427:
                        return com.xunmeng.pinduoduo.goods.holder.decoration.l.v(viewGroup, layoutInflater);
                    case 16455428:
                        return com.xunmeng.pinduoduo.goods.holder.decoration.f.v(viewGroup, layoutInflater);
                    case 16455429:
                        return com.xunmeng.pinduoduo.goods.holder.decoration.m.v(viewGroup, layoutInflater);
                    default:
                        return new EmptyHolder(viewGroup);
                }
            }
            return com.xunmeng.pinduoduo.goods.holder.decoration.g.v(viewGroup, layoutInflater);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return com.xunmeng.pinduoduo.goods.z.f.a();
    }
}
