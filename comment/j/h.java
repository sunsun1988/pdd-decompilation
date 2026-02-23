package com.xunmeng.pinduoduo.comment.j;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.ui.widget.CommentIconSVGView;
import com.xunmeng.pinduoduo.comment_base.d.b.a;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h implements BaseLoadingListAdapter.OnLoadMoreListener {

    /* renamed from: a  reason: collision with root package name */
    public static final int f13600a = ScreenUtil.dip2px(8.0f);
    public static final int b = ScreenUtil.dip2px(58.0f);
    public final View c;
    public Context d;
    public final LayoutInflater e;
    public c f;
    public a.C0594a g;
    public com.xunmeng.pinduoduo.comment_base.d.a.b h;
    private final ProductListView q;
    private ImpressionTracker r;
    private final com.xunmeng.pinduoduo.comment.manager.n s;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public View f13602a;
        public ProgressBar b;
        public TextView c;
        public ConstraintLayout d;
        private View f;
        private final ImageView g;
        private CommentIconSVGView h;

        public void e(com.xunmeng.pinduoduo.comment_base.d.b.b bVar, boolean z) {
            int i;
            int i2;
            if (bVar == null) {
                return;
            }
            TextView textView = this.c;
            int i3 = 0;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, bVar.j());
                this.c.setVisibility(0);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
            Object l = bVar.l();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
            if (l != null && bVar != com.xunmeng.pinduoduo.comment_base.d.b.b.b) {
                GlideUtils.with(this.itemView.getContext()).placeholder(R.drawable.pdd_res_0x7f0701ab).load(l).into(this.g);
            }
            ConstraintLayout constraintLayout = this.d;
            if (constraintLayout != null) {
                if (z) {
                    i = R.drawable.pdd_res_0x7f0701aa;
                } else {
                    i = 0;
                }
                constraintLayout.setBackgroundResource(i);
                this.c.setTypeface(Typeface.defaultFromStyle(z ? 1 : 0));
                TextView textView2 = this.c;
                if (z) {
                    i2 = -1;
                } else {
                    i2 = -855638017;
                }
                textView2.setTextColor(i2);
            }
            if (bVar == com.xunmeng.pinduoduo.comment_base.d.b.b.b) {
                CommentIconSVGView commentIconSVGView = this.h;
                if (commentIconSVGView != null) {
                    commentIconSVGView.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 4);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, ImString.getString((int) R.string.app_comment_camera_no_effect_title));
                this.b.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f13602a, 8);
                return;
            }
            CommentIconSVGView commentIconSVGView2 = this.h;
            if (commentIconSVGView2 != null) {
                commentIconSVGView2.setVisibility(8);
            }
            if (bVar.e) {
                this.b.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f13602a, 8);
            } else if (bVar.c.a()) {
                this.b.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f13602a, 8);
            } else {
                this.b.setVisibility(8);
                View view = this.f13602a;
                if (bVar.e) {
                    i3 = 8;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, i3);
            }
        }

        public a(View view) {
            super(view);
            this.f = view.findViewById(R.id.pdd_res_0x7f0906cb);
            this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f09138c);
            this.h = (CommentIconSVGView) view.findViewById(R.id.pdd_res_0x7f09138b);
            this.f13602a = view.findViewById(R.id.pdd_res_0x7f0908b3);
            this.b = (ProgressBar) view.findViewById(R.id.pdd_res_0x7f0908c1);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0908b5);
            this.d = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090577);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class c extends BaseLoadingListAdapter implements View.OnClickListener, com.xunmeng.pinduoduo.comment_base.d.a.a, ITrack {
        private final List<com.xunmeng.pinduoduo.comment_base.d.b.b> j;
        private int k;

        @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
        public void stopLoadingMore(boolean z) {
            this.loadingMore = false;
            if (this.loadingFooterHolder != null) {
                ImageView imageView = this.loadingFooterHolder.loadingImage;
                if (imageView != null && imageView.getVisibility() == 0 && imageView.getAnimation() != null) {
                    imageView.getAnimation().cancel();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.loadingFooterHolder.itemView, 4);
            }
        }

        private c() {
            this.j = new ArrayList();
            this.k = 0;
        }

        private void l(com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
            int indexOf = this.j.indexOf(bVar);
            if (indexOf >= 0 && indexOf < getItemCount()) {
                notifyItemChanged(indexOf);
            }
        }

        public void b(List<com.xunmeng.pinduoduo.comment_base.d.b.b> list, boolean z) {
            if (list == null) {
                return;
            }
            Logger.logI("DynamicEffectTabViewHolder", "ListAdapter.setData materials size:" + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + ", isAdd:" + z, "0");
            stopLoadingMore(true);
            if (!z) {
                this.j.clear();
                this.j.add(com.xunmeng.pinduoduo.comment_base.d.b.b.b);
                this.j.addAll(list);
                notifyDataSetChanged();
                if (this.onLoadMoreListener != null) {
                    this.onLoadMoreListener.onLoadMore();
                    return;
                }
                return;
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
            this.j.addAll(list);
            notifyItemRangeInserted(u, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        }

        public void c() {
            if (this.loadingFooterHolder != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.loadingFooterHolder.itemView, 0);
            }
        }

        public com.xunmeng.pinduoduo.comment_base.d.b.b d(int i) {
            if (i >= 0 && i < e()) {
                return (com.xunmeng.pinduoduo.comment_base.d.b.b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
            }
            return null;
        }

        public int e() {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
        }

        @Override // com.xunmeng.pinduoduo.comment_base.d.a.a
        public void f(com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
            bVar.c.b(true);
            l(bVar);
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public List<Trackable> findTrackables(List<Integer> list) {
            if (list != null && !list.isEmpty() && h.this.g != null) {
                ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                    if (b >= 0 && b < e()) {
                        arrayList.add(new com.xunmeng.pinduoduo.comment.m.b(h.this.g.e(), ((com.xunmeng.pinduoduo.comment_base.d.b.b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, b)).i()));
                    }
                }
                return arrayList;
            }
            return null;
        }

        @Override // com.xunmeng.pinduoduo.comment_base.d.a.a
        public void g(com.xunmeng.pinduoduo.comment_base.d.b.b bVar, boolean z) {
            bVar.c.b(false);
            l(bVar);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
        }

        public void h(int i, a.C0594a c0594a, com.xunmeng.pinduoduo.comment_base.d.b.b bVar, boolean z) {
            if (bVar != null && c0594a != null) {
                if (z) {
                    h.this.h.E(true, c0594a, bVar);
                }
                notifyItemChanged(this.k);
                notifyItemChanged(i);
                this.k = i;
            }
        }

        public void i() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739J", "0");
            notifyItemChanged(this.k);
            notifyItemChanged(0);
            this.k = 0;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
        public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
            boolean z;
            if (viewHolder instanceof a) {
                a aVar = (a) viewHolder;
                com.xunmeng.pinduoduo.comment_base.d.b.b d = d(i);
                if (i == this.k) {
                    z = true;
                } else {
                    z = false;
                }
                aVar.e(d, z);
                aVar.itemView.setTag(R.id.pdd_res_0x7f090a59, Integer.valueOf(i));
            }
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
        public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
            a aVar = new a(h.this.e.inflate(R.layout.pdd_res_0x7f0c0197, viewGroup, false));
            aVar.itemView.setOnClickListener(this);
            return aVar;
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void track(List<Trackable> list) {
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    Trackable trackable = (Trackable) V.next();
                    if (trackable instanceof com.xunmeng.pinduoduo.comment.m.a) {
                        EventTrackSafetyUtils.with(h.this.d).pageElSn(3260031).append("motion_id", ((com.xunmeng.pinduoduo.comment.m.a) trackable).a()).append("motion_type", trackable.t).impr().track();
                    } else if (trackable instanceof com.xunmeng.pinduoduo.comment.m.b) {
                        com.xunmeng.pinduoduo.comment.m.b bVar = (com.xunmeng.pinduoduo.comment.m.b) trackable;
                        EventTrackSafetyUtils.with(h.this.d).pageElSn(3260031).append("motion_id", bVar.a()).append("motion_type", bVar.b()).impr().track();
                    }
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            Object tag = view.getTag(R.id.pdd_res_0x7f090a59);
            if ((tag instanceof Integer) && h.this.h != null) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
                Logger.logI("DynamicEffectTabViewHolder", "onClick.comment effect position:" + b, "0");
                com.xunmeng.pinduoduo.comment_base.d.b.b d = d(b);
                h(b, h.this.g, d, true);
                if (d != null && h.this.g != null) {
                    EventTrackSafetyUtils.with(h.this.d).pageElSn(3260031).append("motion_id", d.i()).append("motion_type", h.this.g.e()).click().track();
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void trackEnd(List list) {
            com.xunmeng.pinduoduo.util.impr.b.a(this, list);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class b extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public final int f13603a;
        public final int b;
        private int c;

        public b(Context context, int i) {
            int displayWidth = ((ScreenUtil.getDisplayWidth(context) - (h.f13600a * 2)) - (h.b * 5)) / 4;
            int i2 = displayWidth / 2;
            this.f13603a = i2;
            this.b = displayWidth - i2;
            this.c = i;
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (recyclerView.getChildAdapterPosition(view) == this.c - 1) {
                rect.set(this.f13603a, ScreenUtil.dip2px(13.0f), this.b, ScreenUtil.dip2px(10.0f));
            } else {
                rect.set(this.f13603a, ScreenUtil.dip2px(13.0f), this.b, 0);
            }
        }
    }

    private void t() {
        this.f = new c();
        ProductListView productListView = this.q;
        if (productListView != null) {
            productListView.setLayoutManager(new GridLayoutManager(this.d, 5));
            this.q.setAdapter(this.f);
            this.q.setItemAnimator(null);
            this.f.setOnLoadMoreListener(this);
            this.f.setRecyclerView(this.q);
        }
        ProductListView productListView2 = this.q;
        c cVar = this.f;
        this.r = new ImpressionTracker(new RecyclerViewTrackableManager(productListView2, cVar, cVar));
    }

    public void i() {
        if (this.g != null) {
            EventTrackSafetyUtils.with(this.d).click().pageElSn(3259996).append("motion_type", this.g.e()).track();
        }
    }

    public void j(boolean z) {
        if (z && this.g != null) {
            EventTrackSafetyUtils.with(this.d).impr().pageElSn(3259996).append("motion_type", this.g.e()).track();
            if (!this.r.isStarted()) {
                this.r.startTracking(true);
                return;
            }
            return;
        }
        this.r.stopTracking();
    }

    public void m(a.C0594a c0594a) {
        c cVar;
        if (c0594a != null && (cVar = this.f) != null) {
            this.g = c0594a;
            cVar.setHasMorePage(true);
            List<com.xunmeng.pinduoduo.comment_base.d.b.b> g = c0594a.g();
            this.f.b(g, false);
            if (this.q != null) {
                b bVar = new b(this.d, com.xunmeng.pinduoduo.aop_defensor.l.u(g) + 1);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
                int i = f13600a;
                marginLayoutParams.leftMargin = i - bVar.f13603a;
                marginLayoutParams.rightMargin = i - bVar.b;
                this.q.setLayoutParams(marginLayoutParams);
                this.q.addItemDecoration(bVar);
            }
            Logger.logI("DynamicEffectTabViewHolder", "bindData.tab:" + c0594a.c + ",item size:" + com.xunmeng.pinduoduo.aop_defensor.l.u(g), "0");
        }
    }

    public void n(int i, a.C0594a c0594a, com.xunmeng.pinduoduo.comment_base.d.b.b bVar, boolean z) {
        c cVar = this.f;
        if (cVar != null && cVar.getItemCount() > i) {
            this.f.h(i, c0594a, bVar, z);
        }
    }

    public void o() {
        c cVar = this.f;
        if (cVar != null) {
            cVar.setOnLoadMoreListener(null);
        }
        this.h = null;
        this.d = null;
        this.r.finish();
    }

    public void p() {
        c cVar = this.f;
        if (cVar != null) {
            cVar.i();
        }
    }

    public h(Context context, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.comment.manager.n nVar) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c018d, (ViewGroup) null, false);
        this.c = inflate;
        this.q = (ProductListView) inflate.findViewById(R.id.pdd_res_0x7f09148c);
        this.d = context;
        this.e = layoutInflater;
        this.s = nVar;
        t();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        c cVar;
        if (!com.xunmeng.pinduoduo.comment.utils.a.u() && this.g != null && (cVar = this.f) != null) {
            cVar.c();
            final int e = this.f.e();
            this.s.b(this.g.e(), e, new CMTCallback<com.xunmeng.pinduoduo.comment.model.e>() { // from class: com.xunmeng.pinduoduo.comment.j.h.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public com.xunmeng.pinduoduo.comment.model.e parseResponseString(String str) throws Throwable {
                    Logger.logI("DynamicEffectTabViewHolder", "onLoadMore.parseResponseString:" + str, "0");
                    return (com.xunmeng.pinduoduo.comment.model.e) super.parseResponseString(str);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.comment.model.e eVar) {
                    boolean z;
                    if (x.a(h.this.d) && eVar != null && h.this.f != null) {
                        h.this.f.setHasMorePage(eVar.a());
                        c cVar2 = h.this.f;
                        List<com.xunmeng.pinduoduo.comment_base.d.b.b> b2 = eVar.b();
                        if (e != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cVar2.b(b2, z);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    if (h.this.f != null) {
                        h.this.f.stopLoadingMore(false);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                    if (h.this.f != null) {
                        h.this.f.stopLoadingMore(false);
                    }
                }
            });
        }
    }

    public void k(com.xunmeng.pinduoduo.comment_base.d.a.b bVar) {
        this.h = bVar;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    public com.xunmeng.pinduoduo.comment_base.d.a.a l() {
        return this.f;
    }
}
