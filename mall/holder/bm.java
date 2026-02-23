package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.mall.entity.e;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bm extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView d;
    private RecyclerView e;
    private TextView f;
    private IconSVGView g;
    private com.xunmeng.pinduoduo.mall.b.ah h;
    private Context i;
    private String j;
    private final WeakReference<PDDFragment> k;

    private void l(String str) {
        PDDFragment pDDFragment;
        WeakReference<PDDFragment> weakReference = this.k;
        if (weakReference != null && (pDDFragment = weakReference.get()) != null) {
            NewEventTrackerUtils.with(pDDFragment).pageElSn(4253689).click().track();
        }
        RouterService.getInstance().go(this.i, str, null);
    }

    public HashSet<String> b() {
        return this.h.g();
    }

    public void c(Map<String, PriceInfo> map) {
        this.h.h(map);
    }

    public bm(View view, Context context, WeakReference<PDDFragment> weakReference) {
        super(view);
        this.i = context;
        this.k = weakReference;
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0903c6);
        this.e = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f0903c4);
        com.xunmeng.pinduoduo.mall.b.ah ahVar = new com.xunmeng.pinduoduo.mall.b.ah(context);
        this.h = ahVar;
        this.e.setAdapter(ahVar);
        this.e.addItemDecoration(this.h.f());
        this.e.setLayoutManager(new LinearLayoutManager(context, 0, false));
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0903c5);
        this.g = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0903bf);
    }

    public void a(com.xunmeng.pinduoduo.mall.entity.e eVar, String str) {
        this.j = eVar.e(str);
        List<e.a> b = eVar.b();
        if (b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(b) > 3) {
            this.f.setVisibility(0);
            this.g.setVisibility(0);
        } else {
            this.f.setVisibility(8);
            this.g.setVisibility(8);
        }
        this.g.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.h.e(b);
        this.h.c = eVar.f17597a;
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, eVar.c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0903c5 || id == R.id.pdd_res_0x7f0903bf) {
            l(this.j);
        }
    }
}
