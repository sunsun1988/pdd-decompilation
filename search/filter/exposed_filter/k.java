package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.filter.s;
import com.xunmeng.pinduoduo.search.sort.x;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends SimpleHolder<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> {
    private final TextView c;
    private RecyclerView d;
    private x e;
    private RecyclerView.Adapter f;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> g;
    private com.xunmeng.pinduoduo.app_search_common.filter.c h;

    private com.xunmeng.pinduoduo.app_search_common.filter.entity.c i(int i) {
        com.xunmeng.pinduoduo.app_search_common.filter.entity.c cVar = null;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g); i2++) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.c cVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.c) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i2);
            if (i2 == i) {
                if (cVar2.isSelected()) {
                    return null;
                }
                cVar2.setTemporarySelected(!cVar2.isSelected());
                cVar2.commitSelected(true);
                this.f.notifyItemChanged(i2);
                cVar = cVar2;
            } else if (cVar2.isSelected()) {
                cVar2.setTemporarySelected(false);
                cVar2.commitSelected(true);
                this.f.notifyItemChanged(i2);
            }
            if (this.h != null) {
                if (cVar2.isTemporarySelected()) {
                    this.h.m().m(cVar2);
                } else {
                    this.h.m().n(cVar2);
                }
            }
        }
        return cVar;
    }

    public void a(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> list, RecyclerView recyclerView, int i, x xVar, RecyclerView.Adapter adapter, com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        com.xunmeng.pinduoduo.app_search_common.filter.entity.c cVar2;
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list) || (cVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.c) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) == null) {
            return;
        }
        this.h = cVar;
        this.g = list;
        this.itemView.setTag(Integer.valueOf(i));
        this.d = recyclerView;
        this.e = xVar;
        this.f = adapter;
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, cVar2.getDisplayText());
        if (cVar2.isSelected()) {
            this.c.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
            this.c.setBackgroundDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f0703c9));
            return;
        }
        this.c.setTextColor(this.itemView.getContext().getResources().getColorStateList(R.color.pdd_res_0x7f0601d4));
        this.c.setBackgroundDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f0703c8));
    }

    public k(final View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0915a8);
        final Context context = view.getContext();
        view.setOnClickListener(new View.OnClickListener(this, view, context) { // from class: com.xunmeng.pinduoduo.search.filter.exposed_filter.l

            /* renamed from: a  reason: collision with root package name */
            private final k f20156a;
            private final View b;
            private final Context c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20156a.b(this.b, this.c, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20156a = this;
                this.b = view;
                this.c = context;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view, Context context, View view2) {
        if (aa.a()) {
            return;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) view.getTag());
        com.xunmeng.pinduoduo.app_search_common.filter.entity.c i = i(b);
        this.d.smoothScrollBy((this.d.getChildAt(b - s.c(this.d)).getLeft() - (ScreenUtil.getDisplayWidth(context) / 2)) + (view2.getMeasuredWidth() / 2), 0);
        if (i == null) {
            return;
        }
        x xVar = this.e;
        if (xVar != null) {
            xVar.b(b);
        }
        EventTrackSafetyUtils.with(context).append("tag_idx", b).append("tag_name", i.getDisplayText()).click().pageElSn(3457163).track();
    }
}
