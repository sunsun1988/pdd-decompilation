package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallComRelatedGood;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.holder.bp;
import com.xunmeng.pinduoduo.mall.holder.br;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ai extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public static final int f17372a = ScreenUtil.dip2px(4.0f);
    public static final int b = ScreenUtil.dip2px(12.0f);
    public final List<MallComRelatedGood> c = new ArrayList();
    private LayoutInflater f;
    private br.a g;
    private MallCommentInfoEntity.CommentRelatedInfo h;
    private boolean i;
    private com.xunmeng.pinduoduo.mall.a.a j;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                return new EmptyHolder(this.f.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
            }
            return new bp(this.f.inflate(R.layout.pdd_res_0x7f0c02ef, viewGroup, false), this.j);
        }
        return new com.xunmeng.pinduoduo.mall.holder.bn(this.f.inflate(R.layout.pdd_res_0x7f0c02ed, viewGroup, false));
    }

    public void d(MallCommentInfoEntity.CommentRelatedInfo commentRelatedInfo, br.a aVar) {
        this.h = commentRelatedInfo;
        this.g = aVar;
        this.i = commentRelatedInfo.isShowMore();
        List<MallComRelatedGood> goods = this.h.getGoods();
        this.c.clear();
        if (goods != null && !goods.isEmpty()) {
            this.c.addAll(goods);
        }
        notifyDataSetChanged();
    }

    public RecyclerView.ItemDecoration e() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.ai.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    rect.set(ai.b, 0, ai.f17372a, 0);
                } else if (childAdapterPosition == com.xunmeng.pinduoduo.aop_defensor.l.u(ai.this.c)) {
                    rect.set(0, 0, ai.b, 0);
                } else {
                    rect.set(0, 0, ai.f17372a, 0);
                }
            }
        };
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) + (this.i ? 1 : 0);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!this.i || i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            return 1;
        }
        return 2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        com.xunmeng.pinduoduo.mall.a.a aVar;
        if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.bn) {
            if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                MallComRelatedGood mallComRelatedGood = (MallComRelatedGood) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
                ((com.xunmeng.pinduoduo.mall.holder.bn) viewHolder).a(mallComRelatedGood, this.g, this.j, i);
                if (mallComRelatedGood != null && !mallComRelatedGood.isImpred() && (aVar = this.j) != null) {
                    aVar.h(3495573, true, mallComRelatedGood, i);
                    mallComRelatedGood.setImpred(true);
                }
            }
        } else if (viewHolder instanceof bp) {
            ((bp) viewHolder).a(this.h, this.g);
        }
    }

    public ai(Context context, com.xunmeng.pinduoduo.mall.a.a aVar) {
        this.f = LayoutInflater.from(context);
        this.j = aVar;
    }
}
