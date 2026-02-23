package com.xunmeng.pinduoduo.search.i;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends SimpleHolder<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20328a;
    private View g;
    private TextView h;
    private TagCloudLayout i;
    private TextView j;
    private ImageView k;
    private b l;
    private a m;
    private final Observer n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, final List<HotQueryEntity> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, f20328a, false, 11445).f1422a || this.itemView.getContext() == null) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                str = ImString.get(R.string.app_search_hot_query_search_title);
            }
            l.O(this.h, str);
            l.T(this.g, 0);
            this.i.setVisibility(0);
            this.i.setItemClickListener(new TagCloudLayout.TagItemClickListener(this, list) { // from class: com.xunmeng.pinduoduo.search.i.g

                /* renamed from: a  reason: collision with root package name */
                private final d f20331a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
                public void onItemClick(int i) {
                    this.f20331a.d(this.b, i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20331a = this;
                    this.b = list;
                }
            });
            com.xunmeng.pinduoduo.search.d.a.a().c(com.xunmeng.pinduoduo.search.d.a.a().b());
            this.m.b(list, 0, null);
            return;
        }
        l.T(this.g, 8);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f20328a, false, 11458).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.d.a.a().deleteObserver(this.n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(List list, int i) {
        if (i >= 0 && i < l.u(list)) {
            HotQueryEntity hotQueryEntity = (HotQueryEntity) l.y(list, i);
            b bVar = this.l;
            if (bVar != null && hotQueryEntity != null) {
                bVar.a(i, hotQueryEntity, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Observable observable, Object obj) {
        if (obj instanceof Boolean) {
            if (p.g((Boolean) obj)) {
                this.j.setVisibility(8);
                this.i.setVisibility(0);
                this.k.setImageResource(R.drawable.pdd_res_0x7f0703c3);
                this.k.setContentDescription(ImString.get(R.string.app_search_read_hide_find));
                return;
            }
            this.j.setVisibility(0);
            this.i.setVisibility(8);
            this.k.setImageResource(R.drawable.pdd_res_0x7f0703c2);
            this.k.setContentDescription(ImString.get(R.string.app_search_read_show_find));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(View view, b bVar, final PDDFragment pDDFragment) {
        super(view);
        this.g = findById(R.id.pdd_res_0x7f090f4f);
        this.h = (TextView) findById(R.id.pdd_res_0x7f09089a);
        this.i = (TagCloudLayout) findById(R.id.pdd_res_0x7f091631);
        this.j = (TextView) findById(R.id.pdd_res_0x7f0918f0);
        this.k = (ImageView) findById(R.id.pdd_res_0x7f090c68);
        this.i.setMaxLines(3);
        this.l = bVar;
        a aVar = new a(view.getContext());
        this.m = aVar;
        this.i.setAdapter(aVar);
        Observer observer = new Observer(this) { // from class: com.xunmeng.pinduoduo.search.i.e

            /* renamed from: a  reason: collision with root package name */
            private final d f20329a;

            @Override // java.util.Observer
            public void update(Observable observable, Object obj) {
                this.f20329a.f(observable, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20329a = this;
            }
        };
        this.n = observer;
        com.xunmeng.pinduoduo.search.d.a.a().addObserver(observer);
        this.k.setOnClickListener(new View.OnClickListener(pDDFragment) { // from class: com.xunmeng.pinduoduo.search.i.f

            /* renamed from: a  reason: collision with root package name */
            private final PDDFragment f20330a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                d.e(this.f20330a, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20330a = pDDFragment;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(PDDFragment pDDFragment, View view) {
        if (aa.a()) {
            return;
        }
        af.f(pDDFragment).click().pageElSn(3255864).append("hidden_button", !com.xunmeng.pinduoduo.search.d.a.a().b()).track();
        com.xunmeng.pinduoduo.search.d.a.a().c(!com.xunmeng.pinduoduo.search.d.a.a().b());
    }
}
