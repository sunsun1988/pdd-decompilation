package com.xunmeng.pinduoduo.favbase.b.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.favbase.b.a.a;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends SimpleHolder<a.b> {

    /* renamed from: a  reason: collision with root package name */
    public TextView f15006a;
    public IconSVGView b;
    private final TextView f;
    private final RecyclerView g;
    private final a h;
    private final Context i;
    private final View j;
    private a.b k;
    private final WeakReference<PDDFragment> l;
    private final View m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends com.xunmeng.pinduoduo.app_search_common.a.a<a.C0637a, b> {
        int n;

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
        /* renamed from: p */
        public void onBindViewHolder(b bVar, int i) {
            bVar.itemView.getLayoutParams().height = this.n;
            bVar.itemView.getLayoutParams().width = this.n;
            bVar.bindData(f(i));
        }

        public a(Context context) {
            super(context);
            this.n = (ScreenUtil.getDisplayWidth(context) - ScreenUtil.dip2px(66.0f)) / 4;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a
        /* renamed from: o */
        public b k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
            return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01f7, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b extends SimpleHolder<a.C0637a> {
        private final ImageView b;
        private final TextView c;

        public b(View view) {
            super(view);
            this.b = (ImageView) findById(R.id.pdd_res_0x7f09190e);
            this.c = (TextView) findById(R.id.pdd_res_0x7f091a6f);
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: a */
        public void bindData(final a.C0637a c0637a) {
            super.bindData(c0637a);
            if (c0637a == null) {
                return;
            }
            GlideUtils.with(this.itemView.getContext()).load(c0637a.c).into(this.b);
            l.O(this.c, ImString.getString(R.string.app_favorite_yuan, SourceReFormat.regularReFormatPrice(c0637a.d)));
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.favbase.b.a.c.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    RouterService.getInstance().builder(b.this.itemView.getContext(), n.r(c0637a.e)).t(ITracker.event().with(view.getContext()).pageElSn(7377776).appendSafely("goods_id", c0637a.b).appendSafely("main_goods_id", c0637a.f15003a).click().track()).r();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void e(View view) {
        if (this.k == null) {
            return;
        }
        if (this.i instanceof Activity) {
            Map<String, String> track = ITracker.event().with(view.getContext()).pageElSn(7377778).click().track();
            try {
                j.w().b("merge_pay_lego_pages.html?rp=0&lego_minversion=6.28.0&minversion=6.28.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fmerge_pay_lego_pages%2Fget_config%2Ffav_list_layer").c("pdd_merge_pay_module").o(500).e(new JSONObject().put("req_params", new JSONObject().put("scene_id", "fav_more_rec").put("last_context", this.k.b)).put("list_title", this.k.d).put("stat_track", new JSONObject().put("main_goods_id", this.k.f15004a))).h(track).A((Activity) this.i);
                return;
            } catch (Exception e) {
                Logger.e("GoodsBackRecGoodsListViewHolder", e);
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073u0", "0");
    }

    private c(View view, PDDFragment pDDFragment) {
        super(view);
        this.l = new WeakReference<>(pDDFragment);
        Context context = view.getContext();
        this.i = context;
        this.f = (TextView) findById(R.id.tv_title);
        View findById = findById(R.id.pdd_res_0x7f091cdc);
        this.j = findById;
        this.m = findById(R.id.pdd_res_0x7f0905d8);
        RecyclerView recyclerView = (RecyclerView) findById(R.id.pdd_res_0x7f091442);
        this.g = recyclerView;
        this.f15006a = (TextView) findById(R.id.pdd_res_0x7f091847);
        this.b = (IconSVGView) findById(R.id.pdd_res_0x7f0909be);
        a aVar = new a(view.getContext());
        this.h = aVar;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(aVar);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.favbase.b.a.c.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView2, RecyclerView.State state) {
                super.getItemOffsets(rect, view2, recyclerView2, state);
                RecyclerView.ViewHolder findContainingViewHolder = recyclerView2.findContainingViewHolder(view2);
                if (findContainingViewHolder != null && findContainingViewHolder.getAdapterPosition() > 0) {
                    rect.left = ScreenUtil.dip2px(4.0f);
                }
            }
        });
        findById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.b.a.d

            /* renamed from: a  reason: collision with root package name */
            private final c f15010a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15010a.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15010a = this;
            }
        });
        findById.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.favbase.b.a.c.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0 && action != 2) {
                    if (action == 3 || action == 1) {
                        c.this.f15006a.setTextColor(-6513508);
                        c.this.b.setPressed(false);
                    }
                } else {
                    c.this.f15006a.setTextColor(-10790565);
                    c.this.b.setPressed(true);
                }
                return false;
            }
        });
    }

    public static RecyclerView.ViewHolder c(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01f6, viewGroup, false), pDDFragment);
    }

    public void d(a.b bVar, boolean z, boolean z2) {
        super.bindData(bVar);
        this.k = bVar;
        int i = 8;
        if (bVar != null && !bVar.e().isEmpty() && z) {
            CollectionUtils.removeNull(bVar.e());
            this.itemView.getLayoutParams().height = -2;
            l.T(this.itemView, 0);
            l.O(this.f, bVar.d);
            this.h.h(bVar.e());
            View view = this.m;
            if (z2) {
                i = 0;
            }
            l.T(view, i);
            return;
        }
        l.T(this.itemView, 8);
        this.itemView.getLayoutParams().height = 0;
    }
}
