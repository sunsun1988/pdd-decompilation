package com.xunmeng.pinduoduo.app_default_home.icon;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.icon.QuickEntrance;
import com.xunmeng.pinduoduo.app_default_home.icon.collapse.QuickEntranceCollapse;
import com.xunmeng.pinduoduo.app_default_home.icon.f;
import com.xunmeng.pinduoduo.app_default_home.util.i;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.widget.ScrollingWrapperView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends RecyclerView.Adapter implements ITrack {
    static final /* synthetic */ boolean i = true;
    private Drawable B;
    private int E;
    private ScrollingWrapperView F;
    private boolean G;
    private String I;
    public Context b;
    public BaseFragment c;
    public com.xunmeng.pinduoduo.app_default_home.g d;
    public FrameLayout e;
    public QuickEntranceViewModel f;
    public boolean g;
    private RecyclerView t;
    private int z;
    private int r = 0;
    private int s = 1;

    /* renamed from: a  reason: collision with root package name */
    public List<QuickEntrance> f7233a = new ArrayList();
    private int u = com.xunmeng.pinduoduo.aop_defensor.h.a("#666666");
    private int v = R.drawable.pdd_res_0x7f0701e6;
    private int w = ScreenUtil.dip2px(1.0f);
    private int x = ScreenUtil.dip2px(9.0f);
    private int y = ScreenUtil.dip2px(70.0f);
    private int A = ScreenUtil.dip2px(39.0f);
    private int C = -1;
    private int D = -1;
    private SparseArray<RecyclerView.ViewHolder> H = new SparseArray<>(10);
    private View.OnClickListener J = new AnonymousClass1();
    private RecyclerView.OnScrollListener K = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.f.2
        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            f.this.e.scrollBy(i2, i3);
        }
    };
    private View.OnLayoutChangeListener L = new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.f.3
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            f.this.m();
        }
    };
    int h = 0;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.icon.f$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(int i) {
            int itemCount = f.this.getItemCount();
            if (i >= 0 && i < itemCount) {
                PLog.logI("PddHome.QuickEntranceAdapter", "mOnClickListener, notifyItemChanged. position = " + i + ", itemCount = " + itemCount, "0");
                f.this.notifyItemChanged(i);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object obj;
            JSONObject jSONObject;
            String str;
            if (view.getTag() instanceof QuickEntranceCollapse) {
                f.this.j((QuickEntranceCollapse) view.getTag());
            } else if (view.getTag() instanceof QuickEntrance) {
                QuickEntrance quickEntrance = (QuickEntrance) view.getTag();
                final int indexOf = f.this.f7233a.indexOf(quickEntrance);
                HashMap hashMap = new HashMap();
                l.I(hashMap, "page_sn", "10002");
                l.I(hashMap, "page_el_sn", quickEntrance.page_el_sn);
                l.I(hashMap, "page_section", "icon_list");
                l.I(hashMap, "page_element", quickEntrance.stat_id);
                l.I(hashMap, "idx", String.valueOf(f.this.n(indexOf)));
                l.I(hashMap, "icon_idx", String.valueOf(indexOf));
                l.I(hashMap, "style", quickEntrance.tip_style + com.pushsdk.a.d);
                l.I(hashMap, "style_status", f.o(quickEntrance) + com.pushsdk.a.d);
                String str2 = "1";
                if (e.v(f.this.p(quickEntrance))) {
                    obj = "1";
                } else {
                    obj = "0";
                }
                l.I(hashMap, "is_gif", obj);
                if (!f.this.g) {
                    str2 = "0";
                }
                l.I(hashMap, "fromCache", str2);
                if (quickEntrance.trackInfo != null) {
                    i.g(hashMap, quickEntrance.trackInfo);
                }
                EventTrackSafetyUtils.trackEvent(f.this.c, EventStat.Event.HOMEPAGE_QUICKENTRANCE, hashMap);
                int i = quickEntrance.icon_id;
                if (quickEntrance.mode == 3) {
                    f.this.d.h(f.i);
                } else if (quickEntrance.shouldShowTip) {
                    quickEntrance.shouldShowTip = false;
                    f.this.notifyDataSetChanged();
                }
                String str3 = quickEntrance.url;
                if (TextUtils.isEmpty(str3)) {
                    PLog.logE("PddHome.QuickEntranceAdapter", "url=" + str3, "0");
                    return;
                }
                if (str3.startsWith("sjs_electric.html") && com.aimi.android.common.build.a.q) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str3);
                    if (str3.contains("?")) {
                        str = "&force_show_tab=1";
                    } else {
                        str = "?force_show_tab=1";
                    }
                    sb.append(str);
                    str3 = sb.toString();
                }
                ForwardProps C = com.xunmeng.pinduoduo.router.e.C(str3);
                JsonElement jsonElement = quickEntrance.channel_top_info;
                if (jsonElement != null) {
                    String props = C.getProps();
                    if (!TextUtils.isEmpty(props)) {
                        try {
                            jSONObject = k.a(props);
                        } catch (JSONException unused) {
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    try {
                        jSONObject.put("channel_top_info", jsonElement.toString());
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                    C.setProps(jSONObject.toString());
                }
                com.xunmeng.pinduoduo.router.e.a(f.this.b, C, hashMap);
                com.aimi.android.common.e.d.a().l().putLong("long_home_icon_tip_show_time_" + i, System.currentTimeMillis() / 1000).apply();
                if (!quickEntrance.isShouldShowClickedIcon() && !TextUtils.isEmpty(quickEntrance.getClickedIcon())) {
                    quickEntrance.setShouldShowClickedIcon(f.i);
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "QuickEntranceAdapter#clickPicChangedRunnable", new Runnable(this, indexOf) { // from class: com.xunmeng.pinduoduo.app_default_home.icon.g

                        /* renamed from: a  reason: collision with root package name */
                        private final f.AnonymousClass1 f7242a;
                        private final int b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f7242a.b(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f7242a = this;
                            this.b = indexOf;
                        }
                    }, 500L);
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public TextView f7240a;
        private List<ImageView> c;

        public void b(QuickEntranceCollapse quickEntranceCollapse) {
            l.O(this.f7240a, quickEntranceCollapse.name);
            if (quickEntranceCollapse.collapsedImageUrlList == null) {
                return;
            }
            int min = Math.min(l.u(quickEntranceCollapse.collapsedImageUrlList), 4);
            for (int i = 0; i < min; i++) {
                GlideUtils.with(this.itemView.getContext()).load(((QuickEntrance) l.y(quickEntranceCollapse.collapsedImageUrlList, i)).icon).into((ImageView) l.y(this.c, i));
            }
        }

        public a(View view) {
            super(view);
            ArrayList arrayList = new ArrayList(4);
            this.c = arrayList;
            arrayList.add((ImageView) view.findViewById(R.id.pdd_res_0x7f090c26));
            this.c.add((ImageView) view.findViewById(R.id.pdd_res_0x7f090c27));
            this.c.add((ImageView) view.findViewById(R.id.pdd_res_0x7f090c28));
            this.c.add((ImageView) view.findViewById(R.id.pdd_res_0x7f090c29));
            this.f7240a = (TextView) view.findViewById(R.id.name);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        ImageView f7241a;
        ImageView b;
        TextView c;
        TextView d;

        public b(View view) {
            super(view);
            this.f7241a = (ImageView) view.findViewById(R.id.image);
            this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f09079b);
            this.c = (TextView) view.findViewById(R.id.name);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0905bd);
            if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
                setIsRecyclable(false);
            }
        }
    }

    private Drawable M() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.E);
        gradientDrawable.setStroke(this.w, this.D);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.x);
        return gradientDrawable;
    }

    private void O() {
        Iterator V = l.V(this.f7233a);
        while (V.hasNext()) {
            QuickEntrance quickEntrance = (QuickEntrance) V.next();
            quickEntrance.setShouldShowClickedIcon(e.b(quickEntrance));
        }
    }

    private void P() {
        Iterator V = l.V(this.f7233a);
        while (V.hasNext()) {
            QuickEntrance quickEntrance = (QuickEntrance) V.next();
            if (!quickEntrance.shouldShowTip) {
                quickEntrance.shouldShowTip = e.a(quickEntrance);
            }
        }
    }

    private void Q(b bVar, final QuickEntrance quickEntrance) {
        final String str = quickEntrance.icon;
        if (quickEntrance.isShouldShowClickedIcon()) {
            str = quickEntrance.getClickedIcon();
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("amcomponent://")) {
            str = com.aimi.android.a.a.e(str);
        }
        if (!x.a(this.b)) {
            return;
        }
        int id = bVar.f7241a.getId();
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.home.base.g.a.a(222, "empty image", "icon id " + quickEntrance.id);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.equals((String) bVar.f7241a.getTag(id), str)) {
            GlideUtils.Builder cacheConfig = GlideUtils.with(NewBaseApplication.getContext()).load(str).placeHolder(this.v).error(this.v).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.f.f());
            int i2 = this.A;
            GlideUtils.Builder loadMonitorListener = cacheConfig.override(i2, i2).priority(Priority.IMMEDIATE).atFrontOfQueue().ignoreComponentPackage().pageSn(10002L).loadMonitorListener(new GlideUtils.b() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.f.6
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
                public void d(com.xunmeng.pinduoduo.glide.monitor.c cVar, Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    if (f.this.c instanceof com.xunmeng.pinduoduo.app_default_home.h) {
                        f.this.f.b((com.xunmeng.pinduoduo.app_default_home.h) f.this.c, f.i, z, cVar);
                    }
                    if (!quickEntrance.fromCache && (f.this.c instanceof com.xunmeng.pinduoduo.app_default_home.h)) {
                        f.this.f.c((com.xunmeng.pinduoduo.app_default_home.h) f.this.c, f.i);
                    }
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
                public void e(com.xunmeng.pinduoduo.glide.monitor.c cVar, Exception exc, Object obj, Target target, boolean z) {
                    if (f.this.c instanceof com.xunmeng.pinduoduo.app_default_home.h) {
                        f.this.f.b((com.xunmeng.pinduoduo.app_default_home.h) f.this.c, false, false, cVar);
                    }
                    if (!quickEntrance.fromCache && (f.this.c instanceof com.xunmeng.pinduoduo.app_default_home.h)) {
                        f.this.f.c((com.xunmeng.pinduoduo.app_default_home.h) f.this.c, false);
                    }
                    com.xunmeng.pinduoduo.home.base.util.b.a("10icon image exception", "icon " + str, 102);
                }
            });
            if (!this.f.g()) {
                loadMonitorListener = loadMonitorListener.imageBusinessType("home_launch_render_icon_real_load");
            }
            loadMonitorListener.into(bVar.f7241a);
            bVar.f7241a.setTag(id, str);
        } else if (this.f.f()) {
            if (!quickEntrance.fromCache) {
                BaseFragment baseFragment = this.c;
                if (baseFragment instanceof com.xunmeng.pinduoduo.app_default_home.h) {
                    this.f.c((com.xunmeng.pinduoduo.app_default_home.h) baseFragment, i);
                }
            }
        } else {
            this.f.e(i);
        }
    }

    private void R(b bVar, QuickEntrance quickEntrance, int i2) {
        if (quickEntrance.shouldShowTip) {
            int i3 = quickEntrance.tip_style;
            int tipTopMargin = quickEntrance.getTipTopMargin();
            int tipLeftMargin = (bVar.itemView.getLayoutParams().width / 2) + quickEntrance.getTipLeftMargin();
            int tipWidth = quickEntrance.getTipWidth();
            int tipHeight = quickEntrance.getTipHeight();
            if (i3 != -1) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            l.U(bVar.b, 8);
                            bVar.d.setVisibility(8);
                            return;
                        } else if (this.G) {
                            l.U(bVar.b, 8);
                            bVar.d.setVisibility(8);
                            S(bVar, quickEntrance, i2);
                            return;
                        } else {
                            return;
                        }
                    }
                    l.U(bVar.b, 0);
                    bVar.d.setVisibility(8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bVar.b.getLayoutParams();
                    marginLayoutParams.topMargin = tipTopMargin;
                    marginLayoutParams.leftMargin = tipLeftMargin;
                    marginLayoutParams.width = tipWidth;
                    marginLayoutParams.height = tipHeight;
                    if (!TextUtils.isEmpty(quickEntrance.tip)) {
                        GlideUtils.with(this.b).load(quickEntrance.tip).reportEmptyUrlStack(false).build().into(bVar.b);
                        return;
                    }
                    return;
                }
                l.U(bVar.b, 0);
                bVar.d.setVisibility(8);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) bVar.b.getLayoutParams();
                marginLayoutParams2.topMargin = tipTopMargin;
                marginLayoutParams2.leftMargin = tipLeftMargin;
                marginLayoutParams2.width = tipWidth;
                marginLayoutParams2.height = tipHeight;
                if (com.xunmeng.pinduoduo.app_default_home.util.b.j() && this.B == null) {
                    this.B = this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f07057a);
                }
                bVar.b.setImageDrawable(this.B);
                return;
            }
            l.U(bVar.b, 8);
            bVar.d.setVisibility(0);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) bVar.d.getLayoutParams();
            marginLayoutParams3.leftMargin = tipLeftMargin;
            marginLayoutParams3.topMargin = tipTopMargin;
            marginLayoutParams3.height = tipHeight;
            bVar.d.setBackgroundDrawable(M());
            bVar.d.setTextColor(this.C);
            l.O(bVar.d, quickEntrance.badge_content);
            return;
        }
        l.U(bVar.b, 8);
        bVar.d.setVisibility(8);
        if (quickEntrance.tip_style == 3) {
            T(quickEntrance);
        }
    }

    private void U() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        marginLayoutParams2.leftMargin = marginLayoutParams.leftMargin;
        marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
        marginLayoutParams2.rightMargin = marginLayoutParams.rightMargin;
        marginLayoutParams2.bottomMargin = marginLayoutParams.bottomMargin;
        this.e.setPadding(this.t.getPaddingLeft(), this.t.getPaddingTop(), this.t.getPaddingRight(), this.t.getPaddingBottom());
        this.e.setLayoutParams(marginLayoutParams2);
    }

    private ImageView V(QuickEntrance quickEntrance) {
        int i2 = quickEntrance.icon_id;
        int childCount = this.e.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ImageView imageView = (ImageView) this.e.getChildAt(i3);
            Object tag = imageView.getTag(this.e.getId());
            if (tag != null && p.b((Integer) tag) == i2) {
                return imageView;
            }
        }
        return null;
    }

    private ImageView W(b bVar, QuickEntrance quickEntrance, int i2) {
        ImageView imageView = new ImageView(this.b);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setTag(this.e.getId(), Integer.valueOf(quickEntrance.icon_id));
        FrameLayout.LayoutParams X = X(bVar, quickEntrance, i2);
        if (X != null) {
            this.e.addView(imageView, X);
        }
        return imageView;
    }

    private FrameLayout.LayoutParams X(b bVar, QuickEntrance quickEntrance, int i2) {
        int i3;
        int i4;
        QuickEntrance.HomeIconFlagAttribute homeIconFlagAttribute = quickEntrance.style_attribute;
        if (homeIconFlagAttribute == null) {
            return null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ScreenUtil.dip2px(homeIconFlagAttribute.width), ScreenUtil.dip2px(homeIconFlagAttribute.height));
        layoutParams.gravity = 51;
        int i5 = ((ViewGroup.MarginLayoutParams) bVar.f7241a.getLayoutParams()).topMargin;
        if (com.xunmeng.pinduoduo.app_default_home.util.c.p()) {
            i3 = Y(i2);
        } else {
            i3 = i2 % 2;
        }
        int i6 = i3 * this.y;
        if (com.xunmeng.pinduoduo.app_default_home.util.c.p()) {
            i4 = Z(i2);
        } else {
            i4 = i2 / 2;
        }
        int dip2px = (i6 + i5) - ScreenUtil.dip2px(homeIconFlagAttribute.padding_top);
        layoutParams.leftMargin = ((ScreenUtil.dip2px(homeIconFlagAttribute.padding_left) + (i4 * this.z)) + (this.z / 2)) - (this.A / 2);
        layoutParams.topMargin = dip2px;
        return layoutParams;
    }

    private int Y(int i2) {
        RecyclerView.LayoutManager layoutManager = this.t.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return i2 % ((GridLayoutManager) layoutManager).getSpanCount();
        }
        return 0;
    }

    private int Z(int i2) {
        RecyclerView.LayoutManager layoutManager = this.t.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return i2 / ((GridLayoutManager) layoutManager).getSpanCount();
        }
        return 0;
    }

    public static int o(QuickEntrance quickEntrance) {
        if (quickEntrance.tip_style == 0) {
            return 0;
        }
        if (e.a(quickEntrance)) {
            return 1;
        }
        return 2;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b2 = p.b((Integer) V.next());
                arrayList.add(new h((QuickEntrance) l.y(this.f7233a, b2), n(b2), b2, this.I));
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.f7233a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        if (l.y(this.f7233a, i2) instanceof QuickEntranceCollapse) {
            return this.s;
        }
        return this.r;
    }

    public void j(QuickEntranceCollapse quickEntranceCollapse) {
        List<QuickEntrance> list;
        try {
            BaseFragment baseFragment = this.c;
            if (baseFragment != null && baseFragment.getActivity() != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("title", quickEntranceCollapse.name);
                com.google.gson.g gVar = new com.google.gson.g();
                if (quickEntranceCollapse.containHomeIcons) {
                    list = quickEntranceCollapse.allQuickEntranceList;
                } else {
                    list = quickEntranceCollapse.collapsedImageUrlList;
                }
                if (list != null) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        gVar.d((JsonElement) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(list.get(i2)), JsonObject.class));
                    }
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000722V", "0");
                }
                jsonObject.add("icons", gVar);
                jsonObject.addProperty("contain_home_icons", Boolean.valueOf(quickEntranceCollapse.containHomeIcons));
                jsonObject.addProperty("editable", Boolean.valueOf(quickEntranceCollapse.enableEdit));
                jsonObject.addProperty("expect_icon_num", Integer.valueOf(quickEntranceCollapse.expectIconNum));
                j.w().b(quickEntranceCollapse.legoUrl).f(jsonObject).c("pdd_home_quick_entrance_pop").j().i().o(500).k(i).A(this.c.getActivity());
                int indexOf = this.f7233a.indexOf(quickEntranceCollapse);
                HashMap hashMap = new HashMap();
                hashMap.put("page_el_sn", "7866805");
                hashMap.put("icon_idx", indexOf + com.pushsdk.a.d);
                hashMap.put("idx", n(indexOf) + com.pushsdk.a.d);
                hashMap.put("page_section", "icon_list");
                EventTrackSafetyUtils.trackEvent(this.c, EventStat.Event.HOMEPAGE_QUICKENTRANCE, hashMap);
            }
        } catch (Exception e) {
            PLog.e("PddHome.QuickEntranceAdapter", "popCollapse error, ", e);
            com.xunmeng.pinduoduo.home.base.g.a.a(223, "pop highlayer fail", "e: " + e);
        }
    }

    public void k(int i2) {
        this.u = i2;
        notifyDataSetChanged();
    }

    public void l(HomePageData homePageData, boolean z, String str) {
        String str2;
        List<QuickEntrance> list = homePageData.icon_set;
        if (list == null) {
            return;
        }
        if (l.u(list) == 0) {
            PLog.logE("PddHome.QuickEntranceAdapter", "items is empty items=" + list, "0");
            ITracker.error().e(30016).d(102).f("no icons").b(i).l();
            return;
        }
        if (e.c(this.f7233a, list)) {
            this.e.removeAllViews();
        }
        this.g = z;
        HomeIconSkin homeIconSkin = homePageData.icon_set_skin;
        this.I = str;
        this.f7233a.clear();
        N(list);
        if (e.g(homePageData) && l.u(list) > 5) {
            this.f7233a.addAll(list.subList(0, 4));
            QuickEntranceCollapse quickEntranceCollapse = new QuickEntranceCollapse();
            if (!i && homePageData.iconCollapseZone == null) {
                throw new AssertionError();
            }
            quickEntranceCollapse.legoUrl = homePageData.iconCollapseZone.link_url;
            quickEntranceCollapse.enableEdit = homePageData.iconCollapseZone.enableEditIcon;
            if (TextUtils.isEmpty(homePageData.iconCollapseZone.title)) {
                str2 = "其他";
            } else {
                str2 = homePageData.iconCollapseZone.title;
            }
            quickEntranceCollapse.name = str2;
            quickEntranceCollapse.collapsedImageUrlList = list.subList(4, l.u(list));
            quickEntranceCollapse.allQuickEntranceList = list;
            quickEntranceCollapse.expectIconNum = l.u(list);
            quickEntranceCollapse.containHomeIcons = quickEntranceCollapse.enableEdit;
            this.f7233a.add(quickEntranceCollapse);
        } else {
            this.f7233a.addAll(list);
        }
        Drawable n = e.n(homeIconSkin);
        if (n != null) {
            this.B = n;
        }
        int o = e.o(homeIconSkin);
        if (o != 0) {
            this.D = o;
        }
        int p = e.p(homeIconSkin);
        if (p != 0) {
            this.E = p;
        }
        int q = e.q(homeIconSkin);
        if (q != 0) {
            this.C = q;
        }
        P();
        O();
        notifyDataSetChanged();
    }

    public void m() {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition;
        int i2;
        int e = i.e(this.t);
        if (e < 0 || (findViewHolderForAdapterPosition = this.t.findViewHolderForAdapterPosition(e)) == null) {
            return;
        }
        U();
        if (com.xunmeng.pinduoduo.app_default_home.util.c.p()) {
            i2 = Z(e);
        } else {
            i2 = e / 2;
        }
        this.e.scrollTo((i2 * this.z) + Math.abs(findViewHolderForAdapterPosition.itemView.getLeft() - this.t.getPaddingLeft()), 0);
    }

    public int n(int i2) {
        if (this.t.getLayoutManager() != null && (this.t.getLayoutManager() instanceof GridLayoutManager)) {
            int spanCount = ((GridLayoutManager) this.t.getLayoutManager()).getSpanCount();
            return ((i2 % spanCount) * (getItemCount() / spanCount)) + (i2 / spanCount);
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        this.z = ((ScreenUtil.getDisplayWidth(this.b) - this.F.getPaddingLeft()) - this.F.getPaddingRight()) / 5;
        viewHolder.itemView.getLayoutParams().width = this.z;
        viewHolder.itemView.getLayoutParams().height = this.y;
        if (viewHolder instanceof b) {
            final b bVar = (b) viewHolder;
            if (com.xunmeng.pinduoduo.home.base.util.a.a() && i2 < 10) {
                this.H.put(i2, bVar);
            }
            QuickEntrance quickEntrance = (QuickEntrance) l.y(this.f7233a, i2);
            if (quickEntrance == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000723f", "0");
                return;
            }
            bVar.f7241a.setContentDescription(quickEntrance.name);
            if (TextUtils.isEmpty(quickEntrance.name)) {
                com.xunmeng.pinduoduo.home.base.g.a.a(222, "empty text", "icon id " + quickEntrance.id);
            }
            l.O(bVar.c, quickEntrance.name);
            bVar.c.setTextColor(this.u);
            Q(bVar, quickEntrance);
            R(bVar, quickEntrance, i2);
            bVar.itemView.setTag(quickEntrance);
            bVar.itemView.setOnClickListener(this.J);
            bVar.itemView.setTag(R.id.pdd_res_0x7f091126, quickEntrance.page_el_sn);
            bVar.itemView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.f.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 0) {
                        bVar.f7241a.setAlpha(0.6f);
                        bVar.c.setAlpha(0.6f);
                        return false;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        bVar.f7241a.setAlpha(1.0f);
                        bVar.c.setAlpha(1.0f);
                        return false;
                    } else {
                        return false;
                    }
                }
            });
        } else if (viewHolder instanceof a) {
            QuickEntrance quickEntrance2 = (QuickEntrance) l.y(this.f7233a, i2);
            if (quickEntrance2 instanceof QuickEntranceCollapse) {
                QuickEntranceCollapse quickEntranceCollapse = (QuickEntranceCollapse) quickEntrance2;
                a aVar = (a) viewHolder;
                aVar.b(quickEntranceCollapse);
                aVar.f7240a.setTextColor(this.u);
                viewHolder.itemView.setTag(quickEntranceCollapse);
                viewHolder.itemView.setOnClickListener(this.J);
                if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
                    this.H.put(i2, aVar);
                }
            }
            viewHolder.itemView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.f.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 0) {
                        view.setAlpha(0.6f);
                        return false;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        view.setAlpha(1.0f);
                        return false;
                    } else {
                        return false;
                    }
                }
            });
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        View view = null;
        if (i2 == this.r) {
            if (com.xunmeng.pinduoduo.app_default_home.util.b.j() && this.h < 4) {
                view = com.xunmeng.pinduoduo.home.base.d.e.f(this.b, "quick_entrance_item" + this.h, 0, 0);
            }
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c080a, viewGroup, false);
            }
            this.h++;
            return new b(view);
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.b.j()) {
            view = com.xunmeng.pinduoduo.home.base.d.e.f(this.b, "quick_entrance_collapse_item", 0, 0);
        }
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c080b, viewGroup, false);
        }
        return new a(view);
    }

    public String p(QuickEntrance quickEntrance) {
        if (quickEntrance != null) {
            if (quickEntrance.isShouldShowClickedIcon()) {
                return quickEntrance.clickedIcon;
            }
            return quickEntrance.icon;
        }
        return null;
    }

    public SparseArray<RecyclerView.ViewHolder> q() {
        return this.H.clone();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Object obj;
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof h) {
                    h hVar = (h) trackable;
                    HashMap hashMap = new HashMap();
                    if (trackable.t instanceof QuickEntranceCollapse) {
                        l.I(hashMap, "page_el_sn", "7866805");
                        l.I(hashMap, "icon_idx", hVar.b + com.pushsdk.a.d);
                        l.I(hashMap, "idx", hVar.f7243a + com.pushsdk.a.d);
                    } else {
                        l.I(hashMap, "name", ((QuickEntrance) hVar.t).name);
                        l.I(hashMap, "idx", hVar.f7243a + com.pushsdk.a.d);
                        l.I(hashMap, "icon_idx", hVar.b + com.pushsdk.a.d);
                        l.I(hashMap, "page_element", ((QuickEntrance) hVar.t).stat_id);
                        l.I(hashMap, "page_sn", "10002");
                        l.I(hashMap, "page_el_sn", ((QuickEntrance) hVar.t).page_el_sn);
                        l.I(hashMap, "style", ((QuickEntrance) hVar.t).tip_style + com.pushsdk.a.d);
                        l.I(hashMap, "style_status", o((QuickEntrance) hVar.t) + com.pushsdk.a.d);
                        String str = "1";
                        if (e.v(p((QuickEntrance) hVar.t))) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        l.I(hashMap, "is_gif", obj);
                        if (!this.g) {
                            str = "0";
                        }
                        l.I(hashMap, "fromCache", str);
                    }
                    if (((QuickEntrance) hVar.t).trackInfo != null) {
                        i.g(hashMap, ((QuickEntrance) hVar.t).trackInfo);
                    }
                    l.I(hashMap, "page_section", "icon_list");
                    EventTrackSafetyUtils.trackEvent(this.c, EventStat.Event.HOMEPAGE_QUICKENTRANCE_IMPR, hashMap);
                }
            }
        }
    }

    public f(Context context, RecyclerView recyclerView, ScrollingWrapperView scrollingWrapperView, BaseFragment baseFragment, FrameLayout frameLayout, com.xunmeng.pinduoduo.app_default_home.g gVar) {
        this.z = 0;
        this.G = false;
        this.b = context;
        this.t = recyclerView;
        this.c = baseFragment;
        this.d = gVar;
        this.e = frameLayout;
        this.F = scrollingWrapperView;
        this.z = ((ScreenUtil.getDisplayWidth(context) - scrollingWrapperView.getPaddingLeft()) - scrollingWrapperView.getPaddingRight()) / 5;
        recyclerView.addOnScrollListener(this.K);
        recyclerView.addOnLayoutChangeListener(this.L);
        if (!com.xunmeng.pinduoduo.app_default_home.util.b.j()) {
            this.B = context.getResources().getDrawable(R.drawable.pdd_res_0x7f07057a);
        }
        this.E = context.getResources().getColor(R.color.pdd_res_0x7f060351);
        this.G = TextUtils.equals(com.xunmeng.pinduoduo.apollo.a.l().y("home.show_custom_flag_4320", "1"), "1");
        this.f = (QuickEntranceViewModel) ViewModelProviders.of(this.c).get(QuickEntranceViewModel.class);
    }

    private void N(List<QuickEntrance> list) {
        if (l.u(list) < 10) {
            com.xunmeng.pinduoduo.home.base.g.a.a(221, "icon number error", "size " + l.u(list));
        }
    }

    private void S(b bVar, QuickEntrance quickEntrance, int i2) {
        ImageView V = V(quickEntrance);
        if (V == null) {
            V = W(bVar, quickEntrance, i2);
        }
        bVar.itemView.setTag(bVar.itemView.getId(), V);
        l.U(V, 0);
        if (!TextUtils.isEmpty(quickEntrance.tip)) {
            GlideUtils.with(this.b).load(quickEntrance.tip).reportEmptyUrlStack(false).build().into(V);
        }
    }

    private void T(QuickEntrance quickEntrance) {
        ImageView V = V(quickEntrance);
        if (V != null) {
            l.U(V, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
