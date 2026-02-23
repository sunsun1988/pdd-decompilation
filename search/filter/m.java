package com.xunmeng.pinduoduo.search.filter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.search.filter.e;
import com.xunmeng.pinduoduo.search.filter.m;
import com.xunmeng.pinduoduo.search.r.u;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m extends e implements ITrack {
    public MainSearchViewModel r;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> t;
    private SearchFilterProperty u;
    private int v;
    private int w;
    private String x;
    private com.xunmeng.pinduoduo.app_search_common.filter.c y;
    private b z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public TextView f20167a;
        private ImageView e;
        private b f;

        a(View view, b bVar) {
            super(view);
            this.f20167a = (TextView) view.findViewById(R.id.pdd_res_0x7f091b1d);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090afe);
            this.f = bVar;
        }

        private void g(final com.xunmeng.pinduoduo.app_search_common.entity.b bVar) {
            final String str = bVar.c;
            Drawable a2 = m.this.k.a(str);
            if (a2 == null) {
                GlideUtils.with(m.this.f20140a).load(bVar.c).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.search.filter.m.a.1
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                        if (obj instanceof Drawable) {
                            Drawable drawable = (Drawable) obj;
                            m.this.k.b(str, drawable);
                            drawable.setBounds(0, 0, ScreenUtil.dip2px(Math.min(12, bVar.f7786a)), ScreenUtil.dip2px(Math.min(12, bVar.b)));
                            a.this.f20167a.setCompoundDrawables(drawable, null, null, null);
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                        return false;
                    }
                }).into(new EmptyTarget());
            } else {
                this.f20167a.setCompoundDrawables(a2, null, null, null);
            }
        }

        private void h(boolean z, float f) {
            int i;
            int i2;
            int i3;
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null && !z) {
                if (f >= (m.this.e * 3) + (m.this.d * 2)) {
                    i2 = m.this.e * 4;
                    i3 = m.this.d * 3;
                } else if (f >= (m.this.e * 2) + m.this.d) {
                    i2 = m.this.e * 3;
                    i3 = m.this.d * 2;
                } else if (f >= m.this.e) {
                    i2 = m.this.e * 2;
                    i3 = m.this.d;
                } else {
                    i = m.this.e;
                    layoutParams.width = i;
                    this.itemView.setLayoutParams(layoutParams);
                }
                i = i2 + i3;
                layoutParams.width = i;
                this.itemView.setLayoutParams(layoutParams);
            }
        }

        public void c(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
            if (!(dVar instanceof SearchFilterProperty.PropertyItem)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
                return;
            }
            final SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) dVar;
            int i = 0;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.itemView.setTag(dVar);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f20167a, dVar.getDisplayText());
            this.itemView.setOnClickListener(new View.OnClickListener(this, propertyItem) { // from class: com.xunmeng.pinduoduo.search.filter.n

                /* renamed from: a  reason: collision with root package name */
                private final m.a f20170a;
                private final SearchFilterProperty.PropertyItem b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20170a.d(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20170a = this;
                    this.b = propertyItem;
                }
            });
            TextPaint paint = this.f20167a.getPaint();
            com.xunmeng.pinduoduo.app_search_common.entity.b iconImage = dVar.getIconImage();
            if (iconImage != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
                ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
                layoutParams.width = ScreenUtil.dip2px(iconImage.f7786a);
                layoutParams.height = ScreenUtil.dip2px(iconImage.b);
                this.e.setLayoutParams(layoutParams);
                g(iconImage);
                i = layoutParams.width + com.xunmeng.pinduoduo.app_search_common.b.a.e;
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
            }
            h(m.this.f, paint.measureText(dVar.getDisplayText() + i));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(SearchFilterProperty.PropertyItem propertyItem, View view) {
            if (this.f != null) {
                EventTrackSafetyUtils.with(m.this.f20140a).pageElSn(4421373).click().track();
                this.f.a(view, propertyItem.getDropDownDataList());
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(View view, List<SearchFilterProperty.b> list);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class c extends RecyclerView.ViewHolder {
        private TextView c;
        private ImageView d;

        c(View view, View.OnClickListener onClickListener) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091bdc);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c0);
            view.setOnClickListener(onClickListener);
            if (this.c != null) {
                if (m.this.r.a()) {
                    this.c.setTextSize(1, 16.0f);
                } else {
                    this.c.setTextSize(1, 14.0f);
                }
            }
        }

        public void b(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
            com.xunmeng.pinduoduo.search.entity.o oVar;
            if (dVar instanceof com.xunmeng.pinduoduo.search.entity.o) {
                oVar = (com.xunmeng.pinduoduo.search.entity.o) dVar;
            } else {
                oVar = null;
            }
            if (oVar == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.itemView.setTag(oVar);
            TextView textView = this.c;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, oVar.getDisplayText());
            }
            Drawable a2 = m.this.k.a("functional_icon_arrow_right");
            if (a2 == null) {
                a2 = com.xunmeng.pinduoduo.app_search_common.g.b.a(this.itemView.getResources().getDrawable(R.drawable.pdd_res_0x7f0703a3), -6513508);
                m.this.k.b("functional_icon_arrow_right", a2);
            }
            this.d.setImageDrawable(a2);
        }
    }

    public m(Context context, SearchFilterProperty searchFilterProperty, int i, int i2, int i3, View.OnClickListener onClickListener, boolean z) {
        super(context, new LinkedList(searchFilterProperty.getItems()), i2, i3, onClickListener, z);
        this.t = new ArrayList();
        this.w = -1;
        this.x = com.pushsdk.a.d;
        this.v = i;
        this.u = searchFilterProperty;
        A(!searchFilterProperty.isFolded());
    }

    private void A(boolean z) {
        if (this.f && com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) > this.v && !z) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) - 1;
            while (true) {
                if (u >= 0) {
                    if (((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, u)).isTemporarySelected()) {
                        break;
                    }
                    u--;
                } else {
                    u = -1;
                    break;
                }
            }
            if (u >= this.v - 1) {
                this.t.addAll(this.b);
                notifyDataSetChanged();
                return;
            }
            this.t.addAll(this.b.subList(0, this.v - 1));
            this.t.add(new com.xunmeng.pinduoduo.search.entity.o());
            notifyDataSetChanged();
            return;
        }
        com.xunmeng.pinduoduo.app_search_common.filter.c cVar = this.y;
        if (cVar instanceof g) {
            ((g) cVar).J(this.u.getId());
        }
        this.t.clear();
        this.t.addAll(this.b);
        this.u.setFolded(false);
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        SearchFilterProperty.PropertyItem propertyItem;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if ((com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, b2) instanceof SearchFilterProperty.PropertyItem) && (propertyItem = (SearchFilterProperty.PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, b2)) != null) {
                    arrayList.add(new u(propertyItem, b2, this.w, this.x));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.t);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.u.isFolded() && (com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, i) instanceof com.xunmeng.pinduoduo.search.entity.o)) {
            return 1;
        }
        if ((com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i) instanceof SearchFilterProperty.PropertyItem) && ((SearchFilterProperty.PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i)).getType() == 1) {
            return 2;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof e.b) {
            ((e.b) viewHolder).d((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i));
        } else if (viewHolder instanceof c) {
            ((c) viewHolder).b((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, i));
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).c((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i));
        }
    }

    public m(Context context, SearchFilterProperty searchFilterProperty, int i, int i2, int i3, View.OnClickListener onClickListener, boolean z, int i4, String str, com.xunmeng.pinduoduo.app_search_common.filter.c cVar, MainSearchViewModel mainSearchViewModel) {
        this(context, searchFilterProperty, i, i2, i3, onClickListener, z);
        this.w = i4;
        this.x = str;
        this.y = cVar;
        this.r = mainSearchViewModel;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.search.filter.e
    public boolean m(View view) {
        if (view.getTag() instanceof com.xunmeng.pinduoduo.search.entity.o) {
            A(true);
            return true;
        }
        return super.m(view);
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e, android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        View inflate2;
        if (i == 0) {
            if (this.r.a()) {
                inflate2 = this.h.inflate(R.layout.pdd_res_0x7f0c04e7, viewGroup, false);
            } else {
                inflate2 = this.h.inflate(R.layout.pdd_res_0x7f0c04e6, viewGroup, false);
            }
            e.b bVar = new e.b(this, inflate2, this.l, this.w);
            bVar.b = this.d;
            return bVar;
        } else if (i == 2) {
            if (this.r.a()) {
                inflate = this.h.inflate(R.layout.pdd_res_0x7f0c04e7, viewGroup, false);
            } else {
                inflate = this.h.inflate(R.layout.pdd_res_0x7f0c04e6, viewGroup, false);
            }
            return new a(inflate, this.z);
        } else {
            return new c(this.h.inflate(R.layout.pdd_res_0x7f0c04e8, viewGroup, false), this.l);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof u) {
                ((u) trackable).a(this.f20140a);
            }
        }
    }

    public void s(b bVar) {
        this.z = bVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
