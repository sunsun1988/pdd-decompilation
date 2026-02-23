package com.xunmeng.pinduoduo.mall.holder.combinde;

import android.content.Context;
import android.graphics.Rect;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.k;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.z;
import com.xunmeng.pinduoduo.mall.holder.combinde.a;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.Adapter implements ITrack {
    public static final int b = ScreenUtil.dip2px(-4.0f);
    private Context e;
    private b f;
    private com.xunmeng.pinduoduo.mall.entity.combinedOrder.c k;

    /* renamed from: a  reason: collision with root package name */
    public List<z> f17714a = new ArrayList();
    private List<String> g = new ArrayList();
    private boolean h = true;
    private int i = 0;
    private boolean j = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.holder.combinde.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0725a extends RecyclerView.ViewHolder {
        private Context c;
        private TextView d;
        private int e;
        private com.xunmeng.pinduoduo.mall.entity.combinedOrder.c f;

        public void a(int i, int i2) {
            int i3;
            String str;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.d.getLayoutParams();
            boolean z = false;
            if (i != 0) {
                i3 = ScreenUtil.dip2px(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.setMargins(0, i3, 0, 0);
            this.e = i2;
            TextView textView = this.d;
            if (i2 == 0) {
                z = true;
            }
            textView.setSelected(z);
            TextView textView2 = this.d;
            if (i2 == 0) {
                str = "#58595B";
            } else {
                str = "#E0E0E0";
            }
            textView2.setTextColor(ac.b(str));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(b bVar, View view) {
            int i = this.e;
            if (i == 0 && bVar != null) {
                bVar.a(null);
                NewEventTrackerUtils.with(this.c).pageElSn(5587413).append("goods_id", this.f.getGoodsId()).click().track();
            } else if (i == 1) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_full_sku));
            } else {
                ToastUtil.showCustomToast(ImString.format(R.string.app_mall_combine_mode_max_select_num_v2, Integer.valueOf(CombinedOrderModel.c)));
            }
        }

        public C0725a(View view, final b bVar, com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar) {
            super(view);
            this.e = 0;
            this.c = view.getContext();
            this.f = cVar;
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0916b8);
            this.d = textView;
            textView.setOnClickListener(new View.OnClickListener(this, bVar) { // from class: com.xunmeng.pinduoduo.mall.holder.combinde.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0725a f17716a;
                private final a.b b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f17716a.b(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17716a = this;
                    this.b = bVar;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(z zVar);

        void b(z zVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c extends RecyclerView.ViewHolder implements View.OnClickListener {
        private Context c;
        private TextView d;
        private TextView e;
        private ImageView f;
        private ViewGroup g;
        private b h;
        private z i;

        private void j() {
            this.d = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091b8e);
            this.e = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091b7c);
            this.f = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090a51);
            this.g = (ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f091d9e);
            this.itemView.setOnClickListener(this);
            this.f.setOnClickListener(this);
        }

        public void a() {
            l.O(this.d, ImString.get(R.string.app_mall_combine_mode_please_choose_sku));
            l.U(this.f, 8);
        }

        public void b(z zVar, boolean z) {
            if (zVar != null && this.c != null) {
                this.i = zVar;
                SkuEntity b = zVar.b();
                int i = 0;
                l.O(this.e, ImString.format(R.string.app_mall_sku_count_text, Long.valueOf(zVar.c())));
                List<SpecsEntity> specs = b.getSpecs();
                if (specs != null && l.u(specs) != 0) {
                    this.d.setVisibility(0);
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.g.getLayoutParams();
                    layoutParams.width = -1;
                    this.g.setLayoutParams(layoutParams);
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator V = l.V(specs);
                    while (V.hasNext()) {
                        stringBuffer.append(((SpecsEntity) V.next()).getSpec_value());
                        stringBuffer.append(";");
                    }
                    stringBuffer.delete(stringBuffer.length() - 1, stringBuffer.length());
                    l.O(this.d, stringBuffer);
                    ImageView imageView = this.f;
                    if (!z) {
                        i = 8;
                    }
                    l.U(imageView, i);
                    return;
                }
                this.d.setVisibility(8);
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.g.getLayoutParams();
                layoutParams2.width = -2;
                this.g.setLayoutParams(layoutParams2);
                ImageView imageView2 = this.f;
                if (!z) {
                    i = 8;
                }
                l.U(imageView2, i);
                if (z) {
                    NewEventTrackerUtils.with(this.c).pageElSn(5587414).append("goods_id", zVar.h()).impr().track();
                }
            }
        }

        public c(View view, Context context, b bVar) {
            super(view);
            this.h = bVar;
            this.c = context;
            j();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z zVar;
            if (view.getId() == R.id.pdd_res_0x7f090a51) {
                if (this.h != null && (zVar = this.i) != null) {
                    k.a("mall_sku_changed", zVar.h(), this.i.e());
                    this.h.b(this.i);
                    NewEventTrackerUtils.with(view.getContext()).pageElSn(4781980).append("goods_id", this.i.b().getGoods_id()).click().track();
                    NewEventTrackerUtils.with(this.c).pageElSn(5587414).append("goods_id", this.i.h()).click().track();
                }
            } else if (this.h != null && !aa.a()) {
                this.h.a(this.i);
                if (this.i != null) {
                    NewEventTrackerUtils.with(view.getContext()).pageElSn(4781979).click().append("goods_id", this.i.b().getGoods_id()).track();
                    NewEventTrackerUtils.with(this.c).pageElSn(5587415).append("goods_id", this.i.h()).click().track();
                }
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (2 == i) {
            return new C0725a(LayoutInflater.from(this.e).inflate(R.layout.pdd_res_0x7f0c02dc, viewGroup, false), this.f, this.k);
        }
        return new c(LayoutInflater.from(this.e).inflate(R.layout.pdd_res_0x7f0c0340, viewGroup, false), this.e, this.f);
    }

    public void c(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar, List<z> list, int i, boolean z) {
        boolean z2;
        if (list != null) {
            this.g.clear();
            this.f17714a.clear();
            this.f17714a.addAll(list);
            Iterator V = l.V(list);
            while (V.hasNext()) {
                this.g.add(((z) V.next()).b().getSku_id());
            }
        }
        if (l.u(this.f17714a) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        this.i = i;
        this.h = z;
        this.k = cVar;
        notifyDataSetChanged();
    }

    public RecyclerView.ItemDecoration d() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.holder.combinde.a.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                if (recyclerView.getChildAdapterPosition(view) == l.u(a.this.f17714a) - 1) {
                    rect.set(0, 0, 0, a.b);
                }
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int itemViewType = getItemViewType(p.b((Integer) V.next()));
                if (itemViewType != 1) {
                    if (itemViewType == 2) {
                        arrayList.add(new com.xunmeng.pinduoduo.mall.r.a.a(this.k.getGoodsId()));
                    }
                } else {
                    arrayList.add(new com.xunmeng.pinduoduo.mall.r.a.c(this.k.getGoodsId()));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.j) {
            return 1;
        }
        if (this.h) {
            return l.u(this.f17714a) + 1;
        }
        return l.u(this.f17714a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.j && i == 0) {
            return 3;
        }
        if (i != getItemCount() - 1 || !this.h) {
            return 1;
        }
        return 2;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.mall.r.a.c) {
                    ((com.xunmeng.pinduoduo.mall.r.a.c) trackable).a(this.e);
                } else if (trackable instanceof com.xunmeng.pinduoduo.mall.r.a.a) {
                    ((com.xunmeng.pinduoduo.mall.r.a.a) trackable).a(this.e);
                }
            }
        }
    }

    public a(Context context, b bVar) {
        this.e = context;
        this.f = bVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        boolean z = true;
        if (itemViewType == 1) {
            if (i >= 0 && i < l.u(this.f17714a)) {
                c cVar = (c) viewHolder;
                z zVar = (z) l.y(this.f17714a, i);
                if (l.u(this.f17714a) <= 1) {
                    z = false;
                }
                cVar.b(zVar, z);
            }
        } else if (itemViewType == 2) {
            ((C0725a) viewHolder).a(i, this.i);
        } else if (itemViewType == 3) {
            ((c) viewHolder).a();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
