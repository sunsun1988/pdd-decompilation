package com.xunmeng.pinduoduo.search.search_mall.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.d.g;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends SimpleHolder<List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e>> {
    private com.xunmeng.pinduoduo.app_search_common.c.b e;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> f;
    private f g;

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: c */
    public void bindData(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> list) {
        this.f = list;
        this.e.c(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view, int i) {
        List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> list = this.f;
        if (list != null && l.u(list) > i) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.e) l.y(this.f, i);
            NewEventTrackerUtils.with(view.getContext()).pageElSn(3251453).appendSafely("is_selected", (Object) Integer.valueOf(eVar.isSelected() ? 1 : 0)).click().track();
            eVar.setTemporarySelected(!eVar.isSelected());
            eVar.commitSelected(true);
            f fVar = this.g;
            if (fVar != null) {
                fVar.a(eVar.getSearchFilterParam());
            }
        }
    }

    public c(final View view) {
        super(view);
        com.xunmeng.pinduoduo.app_search_common.c.b bVar = new com.xunmeng.pinduoduo.app_search_common.c.b((ViewStub) view.findViewById(R.id.pdd_res_0x7f091ea8));
        this.e = bVar;
        bVar.f7776a = new a();
        this.e.b = new g(this, view) { // from class: com.xunmeng.pinduoduo.search.search_mall.b.d
            private final c b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.app_search_common.d.g
            public void a(int i) {
                this.b.d(this.c, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = view;
            }
        };
    }

    public static c a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04b5, viewGroup, false));
    }

    public void b(f fVar) {
        this.g = fVar;
    }
}
