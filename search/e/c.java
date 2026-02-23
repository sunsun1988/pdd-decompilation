package com.xunmeng.pinduoduo.search.e;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_search_common.g.g;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.DislikeEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.search.e.b;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.holder.s;
import com.xunmeng.pinduoduo.search.s.p;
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
    private static List<DislikeEntity> S = new ArrayList();
    private static String T;
    public boolean F;
    public final com.xunmeng.pinduoduo.search.viewmodel.a G;
    public boolean H;
    private final Context U;

    private void V() {
        if (TextUtils.isEmpty(T)) {
            T = p.b();
        }
    }

    private void W() {
        if (!S.isEmpty()) {
            return;
        }
        S = p.a();
    }

    private void X(b bVar) {
        int i;
        if (this.d != null) {
            com.xunmeng.android_ui.c.a.a aVar = this.d;
            if (this.G.aH()) {
                i = s.E(this.U) - com.xunmeng.pinduoduo.search.d.b.s;
            } else {
                i = com.xunmeng.pinduoduo.search.d.b.W;
            }
            aVar.d = i;
        }
        if (bVar == null) {
            if (this.d != null) {
                this.d.e(S);
                return;
            }
            return;
        }
        List<b.a> a2 = bVar.a();
        if (a2 != null && !a2.isEmpty()) {
            this.k.clear();
            Iterator V = l.V(a2);
            while (V.hasNext()) {
                b.a aVar2 = (b.a) V.next();
                if (aVar2 != null) {
                    this.k.add(aa(aVar2));
                }
            }
            if (this.d != null) {
                this.d.e(this.k);
            }
        } else if (this.d != null) {
            this.d.e(S);
        }
    }

    private void Y() {
        Activity d;
        if (this.e == null || (d = x.d(this.g)) == null) {
            return;
        }
        EventTrackSafetyUtils.with(d).pageElSn(7048655).appendSafely("goods_id", this.e.getGoodsId()).appendSafely("goods_ent_idx", (Object) Integer.valueOf(this.j)).click().track();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074K7", "0");
        Uri.Builder buildUpon = r.a(T).buildUpon();
        buildUpon.appendQueryParameter("goods_id", this.e.goods_id);
        j.w().b(buildUpon.toString()).c("SearchDislikeGoodsAndCatViewHolder").o(500).A(d);
    }

    private void Z(final DislikeEntity dislikeEntity) {
        int i;
        final Goods goods = this.e;
        if (goods == null) {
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
            if (com.xunmeng.pinduoduo.util.c.b(goods)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_ad", i);
        } catch (JSONException e) {
            Logger.e("SearchDislikeGoodsAndCatViewHolder", e);
        }
        HttpCall.get().method("POST").tag(p()).url(com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_search_result_dislike_feed_back), null)).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.search.e.c.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, JSONObject jSONObject2) {
                if (!x.a(c.this.g)) {
                    return;
                }
                String str = null;
                if (jSONObject2 != null) {
                    str = jSONObject2.optString(ErrorPayload.STYLE_TOAST);
                }
                c.this.I(str, dislikeEntity, goods);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str) {
                if (!x.a(c.this.g)) {
                    return;
                }
                c.this.I(com.pushsdk.a.d, dislikeEntity, goods);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (x.a(c.this.g) && c.this.h != null) {
                    c.this.h.b(c.this.i, ImString.getString((int) R.string.app_base_activity_net_has_problem_check_net), goods);
                }
            }
        }).build().execute();
    }

    private DislikeEntity aa(b.a aVar) {
        DislikeEntity dislikeEntity = new DislikeEntity();
        dislikeEntity.setTips(aVar.b());
        dislikeEntity.setType(aVar.a());
        return dislikeEntity;
    }

    @Override // com.xunmeng.android_ui.a, com.xunmeng.android_ui.c.a.a.InterfaceC0156a
    public void C(View view, DislikeEntity dislikeEntity) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074JC", "0");
        if (aa.a()) {
            return;
        }
        if (dislikeEntity.getType() == -1000) {
            Y();
            y();
            return;
        }
        Z(dislikeEntity);
    }

    public void I(String str, DislikeEntity dislikeEntity, Goods goods) {
        if (this.h != null) {
            y();
            if (TextUtils.isEmpty(str)) {
                str = ImString.getString((int) R.string.android_ui_dislike_success_tip);
            }
            if (this.h != null) {
                this.h.a(this.i, str, goods);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean J(View view, MotionEvent motionEvent) {
        if (view == this.c && motionEvent.getAction() == 1) {
            view.performClick();
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.android_ui.a
    protected com.xunmeng.android_ui.c.a.a n() {
        return new a(this.itemView.getContext(), this.c, this);
    }

    @Override // com.xunmeng.android_ui.a
    protected void o(RecyclerView recyclerView) {
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.search.e.c.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int adapterPosition;
                int i;
                int i2;
                int i3;
                int i4;
                super.getItemOffsets(rect, view, recyclerView2, state);
                RecyclerView.ViewHolder findContainingViewHolder = recyclerView2.findContainingViewHolder(view);
                if (findContainingViewHolder == null || (adapterPosition = findContainingViewHolder.getAdapterPosition()) == 0) {
                    return;
                }
                if (c.this.d != null) {
                    i = c.this.d.getItemViewType(adapterPosition);
                } else {
                    i = 0;
                }
                if (c.this.F) {
                    if (c.this.G.aH()) {
                        if (i == 0) {
                            i4 = com.xunmeng.pinduoduo.search.d.b.r;
                        } else {
                            i4 = com.xunmeng.pinduoduo.search.d.b.p;
                        }
                        rect.top = i4;
                    } else {
                        if (i == 0) {
                            i3 = com.xunmeng.pinduoduo.search.d.b.x;
                        } else {
                            i3 = com.xunmeng.pinduoduo.search.d.b.ai;
                        }
                        rect.top = i3;
                    }
                    if (c.this.H) {
                        double d = rect.top;
                        Double.isNaN(d);
                        rect.top = (int) (d * 0.66d);
                    }
                } else if (adapterPosition >= 2) {
                    if (c.this.G.aH()) {
                        i2 = com.xunmeng.pinduoduo.search.d.b.p;
                    } else {
                        i2 = com.xunmeng.pinduoduo.search.d.b.al;
                    }
                    rect.top = i2;
                }
            }
        });
    }

    @Override // com.xunmeng.android_ui.a
    protected void r() {
        boolean z;
        int i;
        RecyclerView.LayoutManager t;
        int i2;
        int i3;
        int i4;
        if (this.c == null) {
            return;
        }
        boolean z2 = true;
        int i5 = 0;
        if (this.l < ScreenUtil.getDisplayWidth(this.g) / 2) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        if (this.m >= ScreenUtil.dip2px(235.0f)) {
            z2 = false;
        }
        this.H = z2;
        if (this.d instanceof a) {
            ((a) this.d).h(this.F);
        }
        if (this.G.aH()) {
            i = s.E(this.U) - com.xunmeng.pinduoduo.search.d.b.s;
        } else {
            i = com.xunmeng.pinduoduo.search.d.b.W;
        }
        if (this.c.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
            if (this.F) {
                layoutParams.width = -2;
                layoutParams.leftMargin = 0;
                if (this.G.aH()) {
                    i4 = com.xunmeng.pinduoduo.search.d.b.e;
                } else {
                    i4 = com.xunmeng.pinduoduo.search.d.b.ag;
                }
                layoutParams.topMargin = i4;
            } else {
                int i6 = i * 2;
                if (this.G.aH()) {
                    i2 = g.u;
                } else {
                    i2 = com.xunmeng.pinduoduo.search.d.b.ao;
                }
                layoutParams.width = i6 + i2;
                if (this.G.aH()) {
                    i3 = g.i;
                } else {
                    i3 = com.xunmeng.pinduoduo.search.d.b.p;
                }
                layoutParams.leftMargin = i3;
                if (this.G.aH()) {
                    i5 = com.xunmeng.pinduoduo.search.d.b.g;
                }
                layoutParams.topMargin = i5;
            }
        }
        RecyclerView recyclerView = this.c;
        if (this.F) {
            t = s();
        } else {
            t = t();
        }
        recyclerView.setLayoutManager(t);
    }

    @Override // com.xunmeng.android_ui.a
    public void w(Goods goods, String str) {
        if (!(goods instanceof SearchResultEntity)) {
            if (this.d != null) {
                this.d.e(S);
                return;
            }
            return;
        }
        EventTrackSafetyUtils.with(this.g).pageElSn(6099553).appendSafely("dislike_goods_id", goods.goods_id).appendSafely("dislike_idx", (Object) Integer.valueOf(this.j)).appendSafely("is_ad", (Object) Integer.valueOf(com.xunmeng.pinduoduo.util.c.b(goods) ? 1 : 0)).appendSafely("p_search", (Object) goods.p_search).impr().track();
        this.e = goods;
        X(((SearchResultEntity) goods).getSearchDisLikeFeedback());
    }

    public c(View view, boolean z, com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        super(view, z);
        this.U = view.getContext();
        this.G = aVar;
        W();
        V();
        if (this.c != null) {
            this.c.setOnClickListener(this);
            this.c.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.search.e.d

                /* renamed from: a  reason: collision with root package name */
                private final c f20121a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f20121a.J(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20121a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.android_ui.a, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        EventTrackSafetyUtils.with(view.getContext()).pageElSn(7048643).click().track();
    }

    @Override // com.xunmeng.android_ui.a
    public void B() {
    }
}
