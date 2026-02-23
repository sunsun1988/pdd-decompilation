package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.f.v;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.BrandMallView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.CollectBtn;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.RecBottomCommentView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.RecPinLabelView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_list_view.RecPanelGoodsView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_live_view.RecMallLiveView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class aa extends RecyclerView.ViewHolder {
    private com.xunmeng.pinduoduo.app_favorite_mall.b.d A;
    private int B;
    private TextView[] C;
    private boolean D;
    private RecBottomCommentView E;
    private RecPanelGoodsView F;
    private RecPinLabelView G;
    private LinearLayout H;
    private ImageView I;
    private TextView J;
    private TextView K;
    private View.OnClickListener L;

    /* renamed from: a  reason: collision with root package name */
    public FavoriteMallInfo f7337a;
    private int o;
    private ImageView p;
    private TextView q;
    private BrandMallView r;
    private CollectBtn s;
    private RecMallLiveView t;
    private RecyclerView u;
    private a v;
    private Context w;
    private PDDFragment x;
    private Set<String> y;
    private com.xunmeng.pinduoduo.app_favorite_mall.b.e z;

    public void d(FavoriteMallInfo favoriteMallInfo, com.xunmeng.pinduoduo.app_favorite_mall.b.e eVar, Set<String> set, JsonElement jsonElement) {
        e(favoriteMallInfo, eVar, set, jsonElement, -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends com.xunmeng.pinduoduo.app_favorite_mall.adapter.m {
        a(Context context) {
            super(context);
            c(601178);
        }

        @Override // com.xunmeng.pinduoduo.app_favorite_mall.adapter.m, android.support.v7.widget.RecyclerView.Adapter
        /* renamed from: b */
        public void onBindViewHolder(r rVar, int i) {
            rVar.a(601178);
            super.onBindViewHolder(rVar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void n(View view) {
        if (this.f7337a == null) {
            return;
        }
        if (this.B > -1) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.f7337a.getPublisherLink(), com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.w).idx(this.o).pageElSn(6755385).appendSafely("publisher_id", this.f7337a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f7337a.getPublisherType())).appendSafely("mall_type", this.f7337a.getMallShowType()).appendSafely("feeds_type", this.f7337a.getFeedsType()).appendSafely("mall_idx", (Object) Integer.valueOf(this.o)).appendSafely("rec_card_type", (Object) Integer.valueOf(this.f7337a.getRecCardType())).appendSafely("p_rec", (Object) this.f7337a.getPRec()).appendSafely("tab_type", (Object) Integer.valueOf(this.B)).appendSafely("refer_tab_type", (Object) Integer.valueOf(this.B)).appendSafely("mall_id", this.f7337a.getPublisherId()).click().track());
            return;
        }
        com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.f7337a.getPublisherLink(), com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(601175).appendSafely("publisher_id", this.f7337a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f7337a.getPublisherType())).appendSafely("mall_type", this.f7337a.getMallShowType()).appendSafely("rec_card_type", (Object) Integer.valueOf(this.f7337a.getRecCardType())).append("idx", getAdapterPosition()).append("p_rec", (Object) this.f7337a.getPRec()).click().track());
    }

    private boolean N() {
        String str;
        FavoriteMallInfo favoriteMallInfo = this.f7337a;
        if (favoriteMallInfo != null) {
            str = favoriteMallInfo.getPublisherId();
        } else {
            str = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str)) {
            Set<String> set = this.y;
            if (set == null || !set.contains(str)) {
                return false;
            }
            return true;
        }
        PLog.logE("RecMallHolder", "#updateCollectUI() the mallId is empty: mallInfo = " + this.f7337a, "0");
        return false;
    }

    private void O(com.xunmeng.pinduoduo.app_favorite_mall.entity.q qVar, int i) {
        this.H.setVisibility(0);
        GlideUtils.with(this.itemView.getContext()).load(qVar.b()).fitCenter().into(this.I);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.J, qVar.a());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.K, qVar.c());
        f(this.J, i - (ScreenUtil.dip2px(19.0f) + ak.a(this.K)));
    }

    private void P() {
        if (this.z != null) {
            final int adapterPosition = getAdapterPosition();
            this.z.b(adapterPosition, new ICommonCallBack(this, adapterPosition) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.ae

                /* renamed from: a  reason: collision with root package name */
                private final aa f7343a;
                private final int b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f7343a.k(this.b, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7343a = this;
                    this.b = adapterPosition;
                }
            });
        }
    }

    private void Q() {
        if (this.A != null) {
            final int adapterPosition = getAdapterPosition();
            this.A.b(adapterPosition, new ICommonCallBack(this, adapterPosition) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.af

                /* renamed from: a  reason: collision with root package name */
                private final aa f7344a;
                private final int b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f7344a.j(this.b, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7344a = this;
                    this.b = adapterPosition;
                }
            });
        }
    }

    private void R() {
        if (this.z != null) {
            final int adapterPosition = getAdapterPosition();
            this.z.c(adapterPosition, new ICommonCallBack(this, adapterPosition) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.ag

                /* renamed from: a  reason: collision with root package name */
                private final aa f7345a;
                private final int b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f7345a.i(this.b, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7345a = this;
                    this.b = adapterPosition;
                }
            });
        }
    }

    public void e(FavoriteMallInfo favoriteMallInfo, com.xunmeng.pinduoduo.app_favorite_mall.b.e eVar, Set<String> set, JsonElement jsonElement, int i, int i2) {
        int i3;
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (favoriteMallInfo == null) {
            i3 = 0;
        } else {
            i3 = Integer.MIN_VALUE;
        }
        layoutParams.height = i3;
        this.itemView.setLayoutParams(layoutParams);
        this.f7337a = favoriteMallInfo;
        this.y = set;
        this.z = eVar;
        if (favoriteMallInfo == null) {
            return;
        }
        this.B = i;
        this.v.e(i);
        this.o = i2;
        if (favoriteMallInfo.getRecCardType() == FavoriteMallInfo.j.b) {
            this.t.setVisibility(0);
            this.u.setVisibility(8);
            this.F.setVisibility(8);
            this.t.a(favoriteMallInfo.getLiveCard(), jsonElement);
        } else if (this.D && favoriteMallInfo.getRecCardType() == FavoriteMallInfo.j.c) {
            this.t.setVisibility(8);
            this.u.setVisibility(8);
            this.F.setVisibility(0);
            this.F.a(favoriteMallInfo);
        } else {
            this.t.setVisibility(8);
            this.F.setVisibility(8);
            this.u.setVisibility(0);
            this.v.d(favoriteMallInfo.getGoodsList(), favoriteMallInfo);
        }
        String logo = favoriteMallInfo.getLogo();
        if (logo != null) {
            GlideUtils.with(this.w).load(logo).into(this.p);
        }
        com.xunmeng.pinduoduo.app_favorite_mall.widget.a.b(this.f7337a, this.r, true);
        this.H.setVisibility(8);
        g(new ArrayList());
        this.G.setVisibility(8);
        this.q.setVisibility(8);
        FavoriteMallInfo.i publisherPriorityTag = favoriteMallInfo.getPublisherPriorityTag();
        if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.q() && this.f7337a.getMallQualification() != null) {
            O(this.f7337a.getMallQualification(), ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(139.0f));
        } else if (com.xunmeng.pinduoduo.app_favorite_mall.f.q.a() && publisherPriorityTag != null && publisherPriorityTag.a()) {
            this.q.setVisibility(8);
            g(new ArrayList());
            this.G.setVisibility(0);
            this.G.a(publisherPriorityTag);
        } else {
            this.G.setVisibility(8);
            String salesTip = favoriteMallInfo.getSalesTip();
            if (TextUtils.isEmpty(salesTip)) {
                this.q.setVisibility(8);
            } else {
                this.q.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, salesTip);
            }
            g(favoriteMallInfo.getMarkTagList());
        }
        h();
        FavoriteMallInfo.k reviewEntrance = favoriteMallInfo.getReviewEntrance();
        if (reviewEntrance != null && !reviewEntrance.b().isEmpty() && !reviewEntrance.a().isEmpty()) {
            this.E.b(reviewEntrance);
            this.E.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.ad

                /* renamed from: a  reason: collision with root package name */
                private final aa f7342a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7342a.l(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7342a = this;
                }
            });
            return;
        }
        this.E.setVisibility(8);
        this.E.setOnClickListener(null);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724C", "0");
    }

    public void f(TextView textView, float f) {
        if (textView != null && f > 0.0f) {
            TextPaint paint = textView.getPaint();
            String charSequence = textView.getText().toString();
            if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, charSequence) <= f) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, charSequence);
                return;
            }
            while (true) {
                if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, charSequence + "...") <= f || com.xunmeng.pinduoduo.aop_defensor.l.m(charSequence) <= 0) {
                    break;
                }
                charSequence = com.xunmeng.pinduoduo.aop_defensor.i.b(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(charSequence) - 1);
            }
            StringBuilder sb = new StringBuilder(charSequence + "...");
            textView.getLayoutParams().width = -2;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, sb);
        }
    }

    public void g(List<FavoriteMallInfo.g> list) {
        com.xunmeng.pinduoduo.app_favorite_mall.f.t.a(this.C, list);
    }

    public void h() {
        if (this.B == 3) {
            this.s.b();
        } else if (N()) {
            this.s.a(true, ImString.getString((int) R.string.app_favorite_mall_focus_on_text));
        } else {
            FavoriteMallInfo.a attCp = this.f7337a.getAttCp();
            if (attCp != null && attCp.b()) {
                this.s.a(false, ImString.getString((int) R.string.app_favorite_mall_like_and_receive_text));
            } else {
                this.s.a(false, ImString.getString((int) R.string.app_favorite_mall_focus_off_text));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, int i2, Object obj) {
        if (i2 == 0) {
            this.z.e(i, true);
            return;
        }
        this.z.e(i, false);
        PLog.logE(com.pushsdk.a.d, "\u0005\u000724W", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(int i, int i2, Object obj) {
        if (i2 == 0) {
            if (obj instanceof v.b) {
                v.b bVar = (v.b) obj;
                this.A.c(i, bVar.a(), bVar.b());
                return;
            }
            return;
        }
        this.A.c(i, false, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(int i, int i2, Object obj) {
        if (i2 == 0) {
            this.z.d(i, true);
            return;
        }
        this.z.d(i, false);
        PLog.logE(com.pushsdk.a.d, "\u0005\u000724X", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.w).pageElSn(3259727).click().track();
        n(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        String str;
        int i = this.B;
        int i2 = 1;
        if (i == 3) {
            if (i == 3) {
                i2 = 3;
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.f7337a.getPublisherLink(), com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.w).pageElSn(6755387).appendSafely("rec_card_type", (Object) Integer.valueOf(this.f7337a.getRecCardType())).appendSafely("btn_type", (Object) Integer.valueOf(i2)).appendSafely("is_follow", (Object) Integer.valueOf(this.f7337a.getFollowStatusInt())).appendSafely("p_rec", (Object) this.f7337a.getPRec()).appendSafely("tab_type", (Object) Integer.valueOf(this.B)).appendSafely("refer_tab_type", (Object) Integer.valueOf(this.B)).click().track());
            return;
        }
        FavoriteMallInfo favoriteMallInfo = this.f7337a;
        if (favoriteMallInfo != null) {
            str = favoriteMallInfo.getPublisherId();
        } else {
            str = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str)) {
            NewEventTrackerUtils.with(this.w).pageElSn(601174).appendSafely("publisher_id", this.f7337a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f7337a.getPublisherType())).appendSafely("rec_card_type", (Object) Integer.valueOf(this.f7337a.getRecCardType())).appendSafely("is_follow", (Object) Integer.valueOf(N() ? 1 : 0)).click().track();
            Set<String> set = this.y;
            if (set != null) {
                if (set.contains(str)) {
                    this.y.remove(str);
                    R();
                } else {
                    this.y.add(str);
                    FavoriteMallInfo.a attCp = this.f7337a.getAttCp();
                    if (attCp != null && attCp.b()) {
                        Q();
                    } else {
                        P();
                    }
                }
                h();
            }
            int i3 = this.B;
            if (i3 > -1) {
                if (i3 == 3) {
                    i2 = 3;
                }
                com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.w).pageElSn(6755387).appendSafely("rec_card_type", (Object) Integer.valueOf(this.f7337a.getRecCardType())).appendSafely("btn_type", (Object) Integer.valueOf(i2)).appendSafely("is_follow", (Object) Integer.valueOf(this.f7337a.getFollowStatusInt())).appendSafely("p_rec", (Object) this.f7337a.getPRec()).appendSafely("tab_type", (Object) Integer.valueOf(this.B)).click().track();
            }
        }
    }

    private aa(View view, RecyclerView recyclerView, PDDFragment pDDFragment, boolean z) {
        super(view);
        this.L = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.aa.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FavoriteMallInfo.e liveCard = aa.this.f7337a.getLiveCard();
                if (liveCard != null) {
                    com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view2.getContext(), liveCard.h(), com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(aa.this.itemView.getContext()).pageElSn(3200141).click().track());
                }
            }
        };
        this.w = view.getContext();
        this.D = z;
        this.x = pDDFragment;
        this.H = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ef8);
        this.K = (TextView) view.findViewById(R.id.pdd_res_0x7f0919ed);
        this.J = (TextView) view.findViewById(R.id.pdd_res_0x7f0919ee);
        this.I = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b65);
        view.findViewById(R.id.pdd_res_0x7f090b65);
        this.p = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909ff);
        this.r = (BrandMallView) view.findViewById(R.id.pdd_res_0x7f09184a);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091873);
        this.s = (CollectBtn) view.findViewById(R.id.pdd_res_0x7f09038c);
        this.C = new TextView[]{(TextView) view.findViewById(R.id.pdd_res_0x7f091062), (TextView) view.findViewById(R.id.pdd_res_0x7f091063)};
        this.u = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132f);
        this.t = (RecMallLiveView) view.findViewById(R.id.pdd_res_0x7f090d11);
        this.u.setFocusableInTouchMode(false);
        a aVar = new a(this.w);
        this.v = aVar;
        this.u.setAdapter(aVar);
        this.u.setLayoutManager(new GridLayoutManager(view.getContext(), 3));
        this.u.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.aa.2
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView2, RecyclerView.State state) {
                recyclerView2.getChildAdapterPosition(view2);
                rect.set(com.xunmeng.pinduoduo.app_favorite_mall.f.r.b, 0, com.xunmeng.pinduoduo.app_favorite_mall.f.r.b, 0);
            }
        });
        this.t.setOnClickListener(this.L);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.ab

            /* renamed from: a  reason: collision with root package name */
            private final aa f7340a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7340a.n(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7340a = this;
            }
        });
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.ac

            /* renamed from: a  reason: collision with root package name */
            private final aa f7341a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7341a.m(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7341a = this;
            }
        });
        RecyclerView recyclerView2 = this.u;
        a aVar2 = this.v;
        new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(new ChildRecyclerViewTrackableManager(recyclerView2, aVar2, aVar2)), this.u, recyclerView, pDDFragment);
        this.E = (RecBottomCommentView) view.findViewById(R.id.pdd_res_0x7f0912fe);
        this.F = (RecPanelGoodsView) view.findViewById(R.id.pdd_res_0x7f091306);
        this.G = (RecPinLabelView) view.findViewById(R.id.pdd_res_0x7f091e07);
    }

    public static aa b(LayoutInflater layoutInflater, ViewGroup viewGroup, RecyclerView recyclerView, PDDFragment pDDFragment, boolean z) {
        return new aa(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0236, viewGroup, false), recyclerView, pDDFragment, z);
    }

    public void c(com.xunmeng.pinduoduo.app_favorite_mall.b.d dVar) {
        this.A = dVar;
    }
}
