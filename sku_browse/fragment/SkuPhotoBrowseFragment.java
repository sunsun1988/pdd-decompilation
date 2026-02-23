package com.xunmeng.pinduoduo.sku_browse.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_review.entity.d;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.drag.DragLayout;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.sku_browse.b.a;
import com.xunmeng.pinduoduo.sku_browse.fragment.SkuPhotoBrowseFragment;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuIndicator;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuNavigatorView;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuTitle;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import uk.co.senab.photoview.PhotoView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuPhotoBrowseFragment extends PDDFragment implements o {
    private SkuNavigatorView V;
    private DragLayout W;
    private FrameLayout X;
    private PhotoView Y;
    private ImageView Z;
    private String ad;
    private String ag;
    private String ah;
    private String ai;
    private String aj;
    private d ak;
    private String al;
    private boolean am;
    protected int d;
    protected com.xunmeng.pinduoduo.sku_browse.b.a e;
    protected ViewPager f;
    protected TextView g;
    protected View h;
    private final String M = "SkuPhotoBrowseFragment";

    /* renamed from: a  reason: collision with root package name */
    protected List<String> f21020a = new ArrayList();
    protected List<String> b = new ArrayList();
    private List<String> N = new ArrayList();
    private List<String> O = new ArrayList();
    protected List<String> c = new ArrayList();
    private boolean P = false;
    protected boolean i = false;
    private int Q = 0;
    protected boolean j = true;
    protected boolean k = false;
    protected boolean l = false;
    private boolean R = false;
    private boolean S = false;
    private boolean T = false;
    private boolean U = false;
    private Map<String, EasyTransitionOptions.ViewAttrs> aa = new HashMap();
    protected boolean m = false;
    private int ab = 0;
    private int ac = 0;
    private String ae = "ab_cache_suffix_4780";
    private String af = "imageMogr2/format/webp/quality/50/thumbnail/375x";
    private String an = "video_container_goods_sku_index_change_notification";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_browse.fragment.SkuPhotoBrowseFragment$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends com.xunmeng.pinduoduo.sku_browse.sku.a {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(int i, String str) {
            SkuPhotoBrowseFragment.this.ad = str;
            int i2 = i - 1;
            SkuPhotoBrowseFragment.this.at(i2);
            if (SkuPhotoBrowseFragment.this.f21020a != null && l.u(SkuPhotoBrowseFragment.this.f21020a) > 0) {
                if (SkuPhotoBrowseFragment.this.m) {
                    SkuPhotoBrowseFragment.this.ac = i - 2;
                } else {
                    SkuPhotoBrowseFragment skuPhotoBrowseFragment = SkuPhotoBrowseFragment.this;
                    skuPhotoBrowseFragment.ac = i2 % l.u(skuPhotoBrowseFragment.f21020a);
                }
                SkuPhotoBrowseFragment skuPhotoBrowseFragment2 = SkuPhotoBrowseFragment.this;
                skuPhotoBrowseFragment2.as(skuPhotoBrowseFragment2.ac);
            }
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public int c() {
            if (SkuPhotoBrowseFragment.this.b == null) {
                return 0;
            }
            return l.u(SkuPhotoBrowseFragment.this.b);
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public SkuTitle d(Context context, int i) {
            SkuTitle skuTitle = new SkuTitle(context);
            skuTitle.setText((CharSequence) l.y(SkuPhotoBrowseFragment.this.b, i % l.u(SkuPhotoBrowseFragment.this.b)));
            skuTitle.setOnSelectedCallback(new SkuTitle.a(this) { // from class: com.xunmeng.pinduoduo.sku_browse.fragment.c
                private final SkuPhotoBrowseFragment.AnonymousClass2 b;

                @Override // com.xunmeng.pinduoduo.sku_browse.sku.SkuTitle.a
                public void a(int i2, String str) {
                    this.b.b(i2, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            if (i == 0 || i == l.u(SkuPhotoBrowseFragment.this.b) - 1) {
                skuTitle.setVisibility(4);
            }
            return skuTitle;
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public CharSequence e(int i) {
            if (!SkuPhotoBrowseFragment.this.P) {
                return "empty_price";
            }
            return g.a("¥ " + ((String) l.y(SkuPhotoBrowseFragment.this.c, i % l.u(SkuPhotoBrowseFragment.this.c)))).h(0, 1, 15).r();
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public SkuIndicator f(Context context) {
            return new SkuIndicator(context);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        this.i = false;
        super.onPause();
    }

    private void ar(List<String> list) {
        if (list != null && !list.isEmpty()) {
            l.C(list, 0, (String) l.y(list, l.u(list) - 1));
            list.add((String) l.y(list, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void as(int i) {
        String str;
        if (this.m) {
            i++;
        }
        if (i >= 0 && i < l.u(this.O)) {
            str = (String) l.y(this.O, i);
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.am) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("index", i);
                jSONObject.put("scene_id", this.al);
                jSONObject.put("sku_id", str);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            AMNotification.get().broadcast(this.an, jSONObject);
            return;
        }
        Message0 message0 = new Message0(this.an);
        message0.put("index", Integer.valueOf(i));
        message0.put("scene_id", this.al);
        message0.put("sku_id", str);
        MessageCenter.getInstance().send(message0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void at(int i) {
        int u;
        String str;
        boolean z = this.m;
        int i2 = 1;
        if (z && i == 0) {
            this.U = true;
            this.g.setVisibility(4);
            return;
        }
        this.U = false;
        if (z) {
            u = l.u(this.f21020a) - 1;
        } else {
            u = l.u(this.f21020a);
        }
        if (u == 0) {
            return;
        }
        if (this.m) {
            str = i + "/" + u;
        } else {
            int i3 = (i % u) + 1;
            if (i3 > l.u(this.f21020a)) {
                i2 = l.u(this.f21020a);
            } else if (i3 >= 1) {
                i2 = i3;
            }
            str = i2 + "/" + u;
        }
        if (this.j) {
            this.g.setVisibility(0);
        }
        l.O(this.g, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void au(int i) {
        if (this.ak != null && i < l.u(this.c)) {
            this.ak.i = (String) l.y(this.c, i);
            this.ak.h = (String) l.y(this.N, i);
            if (TextUtils.isEmpty(this.ak.h)) {
                this.ak.h = com.pushsdk.a.d;
                this.ak.i = this.ah;
            }
        }
    }

    protected void n(boolean z) {
        int i;
        TextView textView = this.g;
        int i2 = 0;
        if (this.j && !z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.U) {
            this.g.setVisibility(8);
        }
        SkuNavigatorView skuNavigatorView = this.V;
        if (z) {
            i2 = 8;
        }
        skuNavigatorView.setVisibility(i2);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        o(1.0f, 0.0f, 0.0f, true);
        return super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(float f) {
        int i;
        SkuNavigatorView skuNavigatorView = this.V;
        if (skuNavigatorView != null) {
            if (f - 1.0f > 0.1d) {
                i = 8;
            } else {
                i = 0;
            }
            skuNavigatorView.setVisibility(i);
        }
    }

    private void ao() {
        this.ag = com.xunmeng.pinduoduo.apollo.a.l().y(this.ae, this.af);
    }

    private void ap() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            BarUtils.m(window);
        }
        setNavigationBarColor(-16777216);
    }

    private void aq() {
        String str;
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null) {
            str = forwardProps.getProps();
        } else {
            str = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.d = jSONObject.optInt("index");
                this.al = jSONObject.optString("scene_id");
                boolean z = false;
                this.l = jSONObject.optBoolean("loop", false);
                this.am = jSONObject.optBoolean("is_h5", true);
                String optString = jSONObject.optString("data_list", com.pushsdk.a.d);
                if (TextUtils.isEmpty(optString)) {
                    finish();
                    return;
                }
                JSONArray jSONArray = new JSONArray(optString);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    this.f21020a.add(jSONObject2.optString("image_url"));
                    this.b.add(jSONObject2.optString("sku_name", null));
                    this.c.add(jSONObject2.optString("price", com.pushsdk.a.d));
                    this.N.add(jSONObject2.optString("share_label", com.pushsdk.a.d));
                    this.O.add(jSONObject2.optString("sku_id", com.pushsdk.a.d));
                }
                if (!this.b.isEmpty() && TextUtils.isEmpty(this.b.get(0))) {
                    this.b.set(0, ImString.getString((int) R.string.app_photo_browse_default_sku_label));
                    this.m = true;
                    this.d = 0;
                }
                ar(this.b);
                ar(this.c);
                ar(this.N);
                if (!this.c.isEmpty()) {
                    z = true;
                }
                this.P = z;
                this.j = jSONObject.optBoolean("show_indicator", true);
                this.k = jSONObject.optBoolean("show_label", true);
            } catch (Exception e) {
                Logger.i("SkuPhotoBrowseFragment", e);
                finish();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c03f9, viewGroup, false);
        this.h = inflate.findViewById(R.id.pdd_res_0x7f090cb8);
        this.f = (ViewPager) inflate.findViewById(R.id.pdd_res_0x7f091e59);
        this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091911);
        this.V = (SkuNavigatorView) inflate.findViewById(R.id.pdd_res_0x7f09155e);
        this.W = (DragLayout) inflate.findViewById(R.id.pdd_res_0x7f0905e1);
        this.X = (FrameLayout) inflate.findViewById(R.id.pdd_res_0x7f0905e2);
        if (this.P) {
            this.V.setTranslationY(-ScreenUtil.dip2px(42.0f));
        }
        if (this.k) {
            ((Space) inflate.findViewById(R.id.pdd_res_0x7f0900de)).getLayoutParams().height = ScreenUtil.getDisplayWidth(getContext());
        }
        List<String> list = this.f21020a;
        if (list != null && l.u(list) != 0) {
            this.e = new com.xunmeng.pinduoduo.sku_browse.b.a(getActivity(), this.d, this.f, this.f21020a, this.l);
            d l = d.l(com.pushsdk.a.d, com.xunmeng.pinduoduo.sku_browse.c.c.a(this.ai), 10014, false, this.aj);
            this.ak = l;
            this.e.w(l, this.ai);
            this.e.q = this.P;
            this.e.u(this.Q);
            this.e.r = this.ag;
            this.e.n = new a.b() { // from class: com.xunmeng.pinduoduo.sku_browse.fragment.SkuPhotoBrowseFragment.1
                @Override // com.xunmeng.pinduoduo.sku_browse.b.a.b
                public void c() {
                    SkuPhotoBrowseFragment.this.onBackPressed();
                }
            };
            this.e.o = new a.InterfaceC0861a(this) { // from class: com.xunmeng.pinduoduo.sku_browse.fragment.a
                private final SkuPhotoBrowseFragment b;

                @Override // com.xunmeng.pinduoduo.sku_browse.b.a.InterfaceC0861a
                public void a(float f) {
                    this.b.q(f);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
            this.f.setAdapter(this.e);
            if (this.e != null) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Goods, "SkuPhotoBrowseFragment#initView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku_browse.fragment.b

                    /* renamed from: a  reason: collision with root package name */
                    private final SkuPhotoBrowseFragment f21025a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f21025a.p();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21025a = this;
                    }
                }, 350L);
            }
            int i2 = this.d;
            if (this.l) {
                i = l.u(this.f21020a) * 100;
            } else {
                i = 0;
            }
            int i3 = i2 + i;
            this.ab = i3;
            this.f.setCurrentItem(i3);
            if (this.d == 0 && this.m) {
                this.U = true;
            } else {
                this.U = false;
                at(i3);
            }
            this.V.setVisibility(0);
            this.V.setDefaultMode(this.m);
            this.V.setPadding(ScreenUtil.getDisplayWidth(getContext()) / 2);
            int u = (i3 + 1) % l.u(this.f21020a);
            au(u);
            this.V.setCurrentIndex(u);
            this.V.setAdapter(new AnonymousClass2());
            this.f.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.xunmeng.pinduoduo.sku_browse.fragment.SkuPhotoBrowseFragment.3
                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i4) {
                    if (l.u(SkuPhotoBrowseFragment.this.f21020a) == 1) {
                        return;
                    }
                    SkuPhotoBrowseFragment.this.V.d(i4);
                }

                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i4, float f, int i5) {
                    if (l.u(SkuPhotoBrowseFragment.this.f21020a) == 1) {
                        return;
                    }
                    SkuPhotoBrowseFragment.this.V.b((i4 + 1) % l.u(SkuPhotoBrowseFragment.this.f21020a), f, i5);
                }

                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i4) {
                    if (l.u(SkuPhotoBrowseFragment.this.f21020a) == 1) {
                        return;
                    }
                    if (SkuPhotoBrowseFragment.this.ab != i4 && SkuPhotoBrowseFragment.this.e.m != null) {
                        ((PhotoView) SkuPhotoBrowseFragment.this.e.m.findViewById(R.id.pdd_res_0x7f091567)).setScale(1.0f);
                        SkuPhotoBrowseFragment.this.V.setVisibility(0);
                        SkuPhotoBrowseFragment.this.ab = i4;
                    }
                    int u2 = (i4 + 1) % l.u(SkuPhotoBrowseFragment.this.f21020a);
                    SkuPhotoBrowseFragment.this.au(u2);
                    SkuPhotoBrowseFragment.this.V.c(u2);
                }
            });
            this.W.setDragLayoutBackground(this.X);
            this.W.setOnDragListener(new DragLayout.a() { // from class: com.xunmeng.pinduoduo.sku_browse.fragment.SkuPhotoBrowseFragment.4
                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public void dragDown(float f, float f2, float f3) {
                    SkuPhotoBrowseFragment.this.o(f, f2, f3, false);
                }

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public void endDrag() {
                    SkuPhotoBrowseFragment.this.n(false);
                    SkuPhotoBrowseFragment.this.T = false;
                    SkuPhotoBrowseFragment.this.Y.setZoomable(true);
                    SkuPhotoBrowseFragment.this.S = false;
                    SkuPhotoBrowseFragment.this.X.setAlpha(1.0f);
                }

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public void onDragging(float f, float f2) {
                    if (!SkuPhotoBrowseFragment.this.T) {
                        SkuPhotoBrowseFragment.this.n(true);
                        SkuPhotoBrowseFragment.this.T = true;
                    }
                    if (!SkuPhotoBrowseFragment.this.S) {
                        SkuPhotoBrowseFragment.this.Y.setZoomable(false);
                        SkuPhotoBrowseFragment.this.S = true;
                    }
                    SkuPhotoBrowseFragment.this.X.setAlpha(f);
                }

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public boolean supportDrag() {
                    View view = SkuPhotoBrowseFragment.this.e.m;
                    if (view == null) {
                        return false;
                    }
                    SkuPhotoBrowseFragment.this.Y = (PhotoView) view.findViewById(R.id.pdd_res_0x7f091567);
                    SkuPhotoBrowseFragment.this.Z = (ImageView) view.findViewById(R.id.pdd_res_0x7f09094d);
                    if (SkuPhotoBrowseFragment.this.R || SkuPhotoBrowseFragment.this.aa == null || SkuPhotoBrowseFragment.this.Z.getVisibility() == 0 || SkuPhotoBrowseFragment.this.Y == null || SkuPhotoBrowseFragment.this.Y.getScale() != 1.0d) {
                        return false;
                    }
                    return true;
                }
            });
        }
        if (this.j) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
        ap();
        return inflate;
    }

    public void o(float f, float f2, float f3, boolean z) {
        FragmentActivity activity = getActivity();
        if (!x.a(activity)) {
            return;
        }
        activity.overridePendingTransition(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        List<String> list;
        super.onCreate(bundle);
        registerEvent("message_image_downloaded", "sensitive_message_image_downloaded");
        aq();
        ao();
        if (com.xunmeng.pinduoduo.sku_browse.a.a.e() && (list = this.O) != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.sku_browse.c.b.a((String) l.y(this.O, 0));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("message_image_downloaded", "sensitive_message_image_downloaded");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (!x.c(this)) {
            return;
        }
        String str = message0.name;
        JSONObject jSONObject = message0.payload;
        if (str != null) {
            char c = 65535;
            int i = l.i(str);
            if (i != -1116343476) {
                if (i == -1073989181 && l.R(str, "message_image_downloaded")) {
                    c = 0;
                }
            } else if (l.R(str, "sensitive_message_image_downloaded")) {
                c = 1;
            }
            if (c != 0) {
                if (c != 1 || !this.i) {
                    return;
                }
                if (jSONObject.optBoolean("is_success", false)) {
                    com.xunmeng.pinduoduo.sku_browse.c.a.a(getActivity());
                } else {
                    com.xunmeng.pinduoduo.sku_browse.c.a.b(getActivity());
                }
            } else if (!this.i) {
            } else {
                if (!TextUtils.isEmpty(jSONObject.optString("path"))) {
                    com.xunmeng.pinduoduo.sku_browse.c.a.a(getActivity());
                } else {
                    com.xunmeng.pinduoduo.sku_browse.c.a.b(getActivity());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        com.xunmeng.pinduoduo.sku_browse.b.a aVar;
        if (x.c(this) && (aVar = this.e) != null) {
            aVar.v();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        super.onFinished();
    }
}
