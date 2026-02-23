package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.router.Router;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return com.xunmeng.pinduoduo.goods.z.s.c((ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    protected RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new com.xunmeng.pinduoduo.goods.dynamic.section.o(m(), layoutInflater.inflate(R.layout.pdd_res_0x7f0c0772, viewGroup, false));
    }
}
