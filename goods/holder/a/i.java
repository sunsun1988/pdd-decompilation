package com.xunmeng.pinduoduo.goods.holder.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.holder.y;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder a(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, Map<Object, RecyclerView.ViewHolder> map) {
        if (i == 513) {
            y a2 = y.a(viewGroup, layoutInflater);
            if (map != null && !TextUtils.isEmpty("ProductAbnormalBanner")) {
                l.I(map, "ProductAbnormalBanner", a2);
            }
            return a2;
        }
        return null;
    }
}
