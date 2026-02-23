package com.xunmeng.pinduoduo.search.dislikev2;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.support.constraint.Group;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.DislikeEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.search.dislikev2.c;
import com.xunmeng.pinduoduo.search.e.b;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.s.p;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends com.xunmeng.android_ui.a {
    public static com.android.efix.a F;
    public static final int G = ScreenUtil.dip2px(340.0f);
    public static final int H = ScreenUtil.dip2px(170.0f);
    private static List<DislikeEntity> W = new ArrayList();
    private static String X;
    public boolean I;
    public boolean J;
    public boolean K;
    public b L;
    private final Group Y;
    private String Z;
    private a aa;
    private View ab;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.dislikev2.c$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends RecyclerView.ItemDecoration {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(RecyclerView recyclerView) {
            ((ViewGroup.MarginLayoutParams) recyclerView.getLayoutParams()).topMargin = Math.max(((int) ((c.this.m - recyclerView.getHeight()) / 2.0f)) - com.xunmeng.pinduoduo.search.d.b.p, com.xunmeng.pinduoduo.search.d.b.d);
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, final RecyclerView recyclerView, RecyclerView.State state) {
            int adapterPosition;
            int i;
            super.getItemOffsets(rect, view, recyclerView, state);
            RecyclerView.ViewHolder findContainingViewHolder = recyclerView.findContainingViewHolder(view);
            if (findContainingViewHolder == null || (adapterPosition = findContainingViewHolder.getAdapterPosition()) == 0) {
                return;
            }
            if (c.this.J) {
                i = com.xunmeng.pinduoduo.search.d.b.j;
            } else {
                i = com.xunmeng.pinduoduo.search.d.b.m;
            }
            rect.top = i;
            if (c.this.I && c.this.K) {
                rect.top = com.xunmeng.pinduoduo.search.d.b.g;
                if (adapterPosition == state.getItemCount() - 1) {
                    ThreadPool.getInstance().postTaskWithView(recyclerView, ThreadBiz.Search, "SDGACVH2#getItemOffsets", new Runnable(this, recyclerView) { // from class: com.xunmeng.pinduoduo.search.dislikev2.e

                        /* renamed from: a  reason: collision with root package name */
                        private final c.AnonymousClass2 f20117a;
                        private final RecyclerView b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f20117a.b(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20117a = this;
                            this.b = recyclerView;
                        }
                    });
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(Goods goods, int i, String str);
    }

    private void ac() {
        if (!com.android.efix.d.c(new Object[0], this, F, false, 22720).f1422a && TextUtils.isEmpty(X)) {
            X = p.b();
        }
    }

    private void ad() {
        if (com.android.efix.d.c(new Object[0], this, F, false, 22735).f1422a || !W.isEmpty()) {
            return;
        }
        List<DislikeEntity> a2 = p.a();
        W = a2;
        Iterator V = l.V(a2);
        while (V.hasNext()) {
            DislikeEntity dislikeEntity = (DislikeEntity) V.next();
            if (dislikeEntity != null && dislikeEntity.getType() == -1000) {
                dislikeEntity.setTips("找同款");
            }
        }
    }

    private String ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, F, false, 22740);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!(this.e instanceof SearchResultEntity)) {
            return null;
        }
        return f.b((SearchResultEntity) this.e);
    }

    private void af() {
        if (!com.android.efix.d.c(new Object[0], this, F, false, 22743).f1422a && this.d != null) {
            this.d.e(ai());
            ag();
        }
    }

    private void ag() {
        float f;
        float f2;
        float f3;
        float f4;
        if (!com.android.efix.d.c(new Object[0], this, F, false, 22745).f1422a && !this.I && this.L != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ab.getLayoutParams();
            if (this.J) {
                f = 108.0f;
            } else {
                f = 121.0f;
            }
            int dip2px = ScreenUtil.dip2px(f);
            marginLayoutParams.height = dip2px;
            marginLayoutParams.width = dip2px;
            if (this.J) {
                f2 = 6.0f;
            } else {
                f2 = 8.0f;
            }
            marginLayoutParams.leftMargin = ScreenUtil.dip2px(f2);
            this.ab.setLayoutParams(marginLayoutParams);
            TextView textView = (TextView) this.itemView.findViewById(R.id.similar_text);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            if (this.J) {
                f3 = 13.0f;
            } else {
                f3 = 16.0f;
            }
            marginLayoutParams2.topMargin = ScreenUtil.dip2px(f3);
            if (this.J) {
                f4 = 14.0f;
            } else {
                f4 = 15.0f;
            }
            textView.setTextSize(1, f4);
            l.O(textView, this.L.getTips());
            GlideUtils.with(this.itemView.getContext()).transform(new com.xunmeng.pinduoduo.glide.d(this.itemView.getContext(), ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(0.5f), 436207616)).load(this.L.a()).into((ImageView) this.itemView.findViewById(R.id.similar_good_img));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(3.0f));
            gradientDrawable.setColor(-1184275);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(ScreenUtil.dip2px(3.0f));
            gradientDrawable2.setColor(-3355444);
            this.itemView.findViewById(R.id.similar_good_img_bg1).setBackgroundDrawable(gradientDrawable);
            this.itemView.findViewById(R.id.similar_good_img_bg2).setBackgroundDrawable(gradientDrawable2);
        }
    }

    private void ah(com.xunmeng.pinduoduo.search.e.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, F, false, 22749).f1422a) {
            return;
        }
        if (this.d != null) {
            this.d.d = this.l;
        }
        if (bVar == null) {
            af();
            return;
        }
        List<b.a> a2 = bVar.a();
        if (a2 != null && !a2.isEmpty()) {
            this.k.clear();
            Iterator V = l.V(a2);
            while (V.hasNext()) {
                b.a aVar = (b.a) V.next();
                if (aVar != null) {
                    b al = al(aVar);
                    if (!this.I && al.getType() == -1000) {
                        this.L = al;
                    } else {
                        this.k.add(al);
                    }
                }
            }
            if (this.d != null) {
                this.d.e(this.k);
                ag();
                return;
            }
            return;
        }
        af();
    }

    private List<DislikeEntity> ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, F, false, 22750);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(W);
        while (V.hasNext()) {
            DislikeEntity dislikeEntity = (DislikeEntity) V.next();
            b bVar = new b();
            if (dislikeEntity != null) {
                bVar.b(this.Z);
                bVar.setTips(dislikeEntity.getTips());
                bVar.setType(dislikeEntity.getType());
                bVar.setLinkUrl(dislikeEntity.getLinkUrl());
                if (!this.I && dislikeEntity.getType() == -1000) {
                    this.L = bVar;
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    private void aj() {
        Activity d;
        if (com.android.efix.d.c(new Object[0], this, F, false, 22777).f1422a || this.e == null || (d = x.d(this.g)) == null) {
            return;
        }
        EventTrackSafetyUtils.with(d).pageElSn(7048655).appendSafely("goods_id", this.e.getGoodsId()).appendSafely("goods_ent_idx", (Object) Integer.valueOf(this.j)).click().track();
        if (this.aa != null && u.I()) {
            this.aa.a(this.e, this.j, this.Z);
        }
    }

    private b al(b.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, F, false, 22782);
        if (c.f1422a) {
            return (b) c.b;
        }
        b bVar = new b();
        bVar.setTips(aVar.b());
        bVar.setType(aVar.a());
        if (bVar.getType() == -1000) {
            bVar.setTips("找同款");
            bVar.b(this.Z);
        }
        return bVar;
    }

    @Override // com.xunmeng.android_ui.a, com.xunmeng.android_ui.c.a.a.InterfaceC0156a
    public void C(View view, DislikeEntity dislikeEntity) {
        if (com.android.efix.d.c(new Object[]{view, dislikeEntity}, this, F, false, 22758).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074K8", "0");
        if (aa.a()) {
            return;
        }
        if (dislikeEntity.getType() == -1000) {
            aj();
            y();
            return;
        }
        ak(dislikeEntity);
    }

    public void N(String str, DislikeEntity dislikeEntity, Goods goods) {
        if (!com.android.efix.d.c(new Object[]{str, dislikeEntity, goods}, this, F, false, 22783).f1422a && this.h != null) {
            y();
            if (TextUtils.isEmpty(str)) {
                str = ImString.getString((int) R.string.android_ui_dislike_success_tip);
            }
            if (this.h != null) {
                this.h.a(this.i, str, goods);
            }
        }
    }

    @Override // com.xunmeng.android_ui.a
    public com.xunmeng.android_ui.c.a.a n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, F, false, 22719);
        if (c.f1422a) {
            return (com.xunmeng.android_ui.c.a.a) c.b;
        }
        return new com.xunmeng.pinduoduo.search.dislikev2.a(this.itemView.getContext(), this.c, this);
    }

    @Override // com.xunmeng.android_ui.a
    public void o(RecyclerView recyclerView) {
        if (com.android.efix.d.c(new Object[]{recyclerView}, this, F, false, 22721).f1422a) {
            return;
        }
        recyclerView.addItemDecoration(new AnonymousClass2());
    }

    @Override // com.xunmeng.android_ui.a, android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, F, false, 22712).f1422a) {
            return;
        }
        super.onClick(view);
        EventTrackSafetyUtils.with(view.getContext()).pageElSn(7048643).click().track();
    }

    @Override // com.xunmeng.android_ui.a
    public void r() {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[0], this, F, false, 22786).f1422a || this.c == null) {
            return;
        }
        boolean z3 = true;
        if (this.l < ScreenUtil.getDisplayWidth(this.g) / 2) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        if ((z && this.l <= H) || (!this.I && this.l <= G)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.J = z2;
        if (this.m > ScreenUtil.dip2px(235.0f)) {
            z3 = false;
        }
        this.K = z3;
        if (this.d instanceof com.xunmeng.pinduoduo.search.dislikev2.a) {
            ((com.xunmeng.pinduoduo.search.dislikev2.a) this.d).h(this.I);
            ((com.xunmeng.pinduoduo.search.dislikev2.a) this.d).i(this.J);
        }
        Group group = this.Y;
        if (group != null) {
            group.setVisibility(this.I ? 8 : 0);
        }
        if (this.c.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
            if (this.I) {
                if (!this.J) {
                    marginLayoutParams.width = ScreenUtil.dip2px(146.0f);
                } else {
                    marginLayoutParams.width = ScreenUtil.dip2px(125.0f);
                }
            } else if (!this.J) {
                marginLayoutParams.width = ScreenUtil.dip2px(166.0f);
            } else {
                marginLayoutParams.width = ScreenUtil.dip2px(125.0f);
            }
        }
        this.c.setLayoutManager(s());
    }

    @Override // com.xunmeng.android_ui.a
    public void w(Goods goods, String str) {
        if (com.android.efix.d.c(new Object[]{goods, str}, this, F, false, 22737).f1422a) {
            return;
        }
        if (!(goods instanceof SearchResultEntity)) {
            if (this.d != null) {
                this.d.e(W);
                return;
            }
            return;
        }
        EventTrackSafetyUtils.with(this.g).pageElSn(6099553).appendSafely("dislike_goods_id", goods.goods_id).appendSafely("dislike_idx", (Object) Integer.valueOf(this.j)).appendSafely("is_ad", (Object) Integer.valueOf(com.xunmeng.pinduoduo.util.c.b(goods) ? 1 : 0)).appendSafely("p_search", (Object) goods.p_search).impr().track();
        this.e = goods;
        this.Z = ae();
        ah(((SearchResultEntity) goods).getSearchDisLikeFeedback());
    }

    private void ak(final DislikeEntity dislikeEntity) {
        final Goods goods;
        int i = 1;
        if (com.android.efix.d.c(new Object[]{dislikeEntity}, this, F, false, 22780).f1422a || (goods = this.e) == null) {
            return;
        }
        EventTrackSafetyUtils.with(this.g).pageElSn(6099553).appendSafely("dislike_goods_id", goods.goods_id).appendSafely("dislike_idx", (Object) Integer.valueOf(this.j)).appendSafely("is_ad", (Object) Integer.valueOf(com.xunmeng.pinduoduo.util.c.b(goods) ? 1 : 0)).appendSafely("p_search", (Object) goods.p_search).appendSafely("dislike_type", (Object) Integer.valueOf(dislikeEntity.getType())).click().track();
        if (!com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(this.itemView.getContext());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.g instanceof com.aimi.android.common.interfaces.c) {
                Map<String, String> pageContext = ((com.aimi.android.common.interfaces.c) this.g).getPageContext();
                jSONObject.put("query", l.h(pageContext, "query"));
                jSONObject.put(Consts.PAGE_SOURCE, l.h(pageContext, Consts.PAGE_SOURCE));
            }
            jSONObject.put("dislike_goods_id", goods.goods_id);
            jSONObject.put("dislike_type", dislikeEntity.getType());
            jSONObject.put("dislike_idx", this.j);
            jSONObject.put("p_search", goods.p_search);
            if (!com.xunmeng.pinduoduo.util.c.b(goods)) {
                i = 0;
            }
            jSONObject.put("is_ad", i);
        } catch (JSONException e) {
            Logger.e("SearchDislikeGoodsAndCatViewHolderV2", e);
        }
        HttpCall.get().method("POST").tag(p()).url(com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_search_result_dislike_feed_back), null)).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.search.dislikev2.c.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20115a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, JSONObject jSONObject2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), jSONObject2}, this, f20115a, false, 22694).f1422a || !x.a(c.this.g)) {
                    return;
                }
                String str = null;
                if (jSONObject2 != null) {
                    str = jSONObject2.optString(ErrorPayload.STYLE_TOAST);
                }
                c.this.N(str, dislikeEntity, goods);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError, str}, this, f20115a, false, 22701).f1422a || !x.a(c.this.g)) {
                    return;
                }
                c.this.N(com.pushsdk.a.d, dislikeEntity, goods);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f20115a, false, 22696).f1422a && x.a(c.this.g) && c.this.h != null) {
                    c.this.h.b(c.this.i, ImString.getString((int) R.string.app_base_activity_net_has_problem_check_net), goods);
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean O(View view, MotionEvent motionEvent) {
        if (view == this.c && motionEvent.getAction() == 1) {
            view.performClick();
            return true;
        }
        return false;
    }

    public c(View view, boolean z, com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        super(view, z);
        this.Y = (Group) view.findViewById(R.id.pdd_res_0x7f091546);
        this.ab = view.findViewById(R.id.similar_bg);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(4.0f));
        gradientDrawable.setColor(-1);
        this.ab.setBackgroundDrawable(gradientDrawable);
        this.ab.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.dislikev2.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (c.this.L != null) {
                    c cVar = c.this;
                    cVar.C(view2, cVar.L);
                }
            }
        });
        ad();
        ac();
        if (this.c != null) {
            this.c.setOnClickListener(this);
            this.c.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.search.dislikev2.d

                /* renamed from: a  reason: collision with root package name */
                private final c f20116a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f20116a.O(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20116a = this;
                }
            });
        }
    }

    public void M(a aVar) {
        this.aa = aVar;
    }

    @Override // com.xunmeng.android_ui.a
    public void B() {
    }
}
