package com.xunmeng.pinduoduo.search.switch_address;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.switch_address.f;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends RecyclerView.Adapter {
    private List<SearchFilterProperty.b> b;
    private a c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(SearchFilterProperty.b bVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b extends SimpleHolder {
        private TextView c;

        public void a(final SearchFilterProperty.b bVar, final a aVar) {
            if (bVar == null) {
                return;
            }
            l.O(this.c, bVar.f7794a);
            this.itemView.setOnClickListener(new View.OnClickListener(this, aVar, bVar) { // from class: com.xunmeng.pinduoduo.search.switch_address.g

                /* renamed from: a  reason: collision with root package name */
                private final f.b f20465a;
                private final f.a b;
                private final SearchFilterProperty.b c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20465a.b(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20465a = this;
                    this.b = aVar;
                    this.c = bVar;
                }
            });
        }

        public b(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091a9b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(a aVar, SearchFilterProperty.b bVar, View view) {
            if (!aa.a() && aVar != null) {
                EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(4421375).append("prov_id", bVar.b).click().track();
                aVar.a(bVar);
            }
        }
    }

    public void a(List<SearchFilterProperty.b> list, a aVar) {
        this.b = list;
        this.c = aVar;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SearchFilterProperty.b> list = this.b;
        if (list == null) {
            return 0;
        }
        return l.u(list);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SearchFilterProperty.b bVar;
        List<SearchFilterProperty.b> list = this.b;
        if (list == null || !(viewHolder instanceof SimpleHolder) || (bVar = (SearchFilterProperty.b) l.y(list, i)) == null) {
            return;
        }
        ((b) viewHolder).a(bVar, this.c);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c04d6, viewGroup, false));
    }
}
