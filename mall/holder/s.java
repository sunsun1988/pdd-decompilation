package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s extends RecyclerView.ViewHolder {
    private RecyclerView b;
    private com.xunmeng.pinduoduo.mall.b.bd c;

    public void a(List<MallPageGoods.MallPrioritySortInfo> list) {
        com.xunmeng.pinduoduo.mall.b.bd bdVar = this.c;
        if (bdVar != null) {
            bdVar.c(list);
        }
        MallPageGoods.MallPrioritySortInfo mallPrioritySortInfo = (MallPageGoods.MallPrioritySortInfo) com.xunmeng.pinduoduo.mall.c.r.a(list, 0);
        if (mallPrioritySortInfo != null && mallPrioritySortInfo.style == 2 && com.xunmeng.pinduoduo.mall.c.s.bh()) {
            this.itemView.setBackgroundColor(-1);
        }
    }

    public s(View view, com.xunmeng.pinduoduo.mall.a.f fVar) {
        super(view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09125a);
        this.b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        com.xunmeng.pinduoduo.mall.b.bd bdVar = new com.xunmeng.pinduoduo.mall.b.bd(view.getContext(), fVar);
        this.c = bdVar;
        this.b.addItemDecoration(bdVar.f());
        this.b.setAdapter(this.c);
    }
}
