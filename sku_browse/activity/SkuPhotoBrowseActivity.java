package com.xunmeng.pinduoduo.sku_browse.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.BarUtils;
import com.android.efix.e;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.DragLayout;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.goods.helper.IPicShareHelper;
import com.xunmeng.pinduoduo.goods.helper.g;
import com.xunmeng.pinduoduo.goods.service.IShareBitmapService;
import com.xunmeng.pinduoduo.goods.share.q;
import com.xunmeng.pinduoduo.goods.share.t;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity;
import com.xunmeng.pinduoduo.sku_browse.b.a;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuIndicator;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuNavigatorView;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuTitle;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uk.co.senab.photoview.PhotoView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuPhotoBrowseActivity extends BaseActivity implements IScreenShotService.b, q, o {
    public static com.android.efix.a m;
    private int aQ;
    private SkuNavigatorView aW;
    private DragLayout aX;
    private FrameLayout aY;
    private PhotoView aZ;
    private ImageView ba;
    private String be;
    private String bf;
    private String bi;
    private String bj;
    private String bk;
    private String bl;
    private com.xunmeng.pinduoduo.api_review.entity.d bm;
    private IconSVGView bn;
    private ViewStub bo;
    private String bp;
    private IPicShareHelper br;
    private boolean bs;
    private IShareBitmapService bt;
    private IScreenShotService bu;
    private boolean bw;
    protected int r;
    protected com.xunmeng.pinduoduo.sku_browse.b.a s;
    protected ViewPager t;
    protected TextView u;
    protected List<String> n = new ArrayList();
    protected List<String> o = new ArrayList();
    private List<String> aN = new ArrayList();
    protected List<String> p = new ArrayList();
    protected List<JSONObject> q = new ArrayList();
    private List<String> aO = new ArrayList();
    private boolean aP = false;
    protected boolean v = false;
    private int aR = 0;
    protected boolean w = true;
    protected boolean x = false;
    protected boolean y = false;
    private boolean aS = false;
    private boolean aT = false;
    private boolean aU = false;
    private boolean aV = false;
    private Map<String, EasyTransitionOptions.ViewAttrs> bb = new HashMap();
    protected boolean z = false;
    private int bc = 0;
    private int bd = 0;
    private String bg = "ab_cache_suffix_4780";
    private String bh = "imageMogr2/format/webp/quality/50/thumbnail/375x";
    private g bq = new g();
    private t bv = new t();
    private boolean bx = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends com.xunmeng.pinduoduo.sku_browse.sku.a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f21008a;

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public int c() {
            e c = com.android.efix.d.c(new Object[0], this, f21008a, false, 12218);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            if (SkuPhotoBrowseActivity.this.o == null) {
                return 0;
            }
            return l.u(SkuPhotoBrowseActivity.this.o);
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public SkuTitle d(Context context, int i) {
            e c = com.android.efix.d.c(new Object[]{context, new Integer(i)}, this, f21008a, false, 12224);
            if (c.f1422a) {
                return (SkuTitle) c.b;
            }
            SkuTitle skuTitle = new SkuTitle(context);
            skuTitle.setText((CharSequence) l.y(SkuPhotoBrowseActivity.this.o, i % l.u(SkuPhotoBrowseActivity.this.o)));
            skuTitle.setOnSelectedCallback(new SkuTitle.a(this) { // from class: com.xunmeng.pinduoduo.sku_browse.activity.d
                private final SkuPhotoBrowseActivity.AnonymousClass3 b;

                @Override // com.xunmeng.pinduoduo.sku_browse.sku.SkuTitle.a
                public void a(int i2, String str) {
                    this.b.g(i2, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            if (i == 0 || i == l.u(SkuPhotoBrowseActivity.this.o) - 1) {
                skuTitle.setVisibility(4);
            }
            return skuTitle;
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public CharSequence e(int i) {
            e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21008a, false, 12226);
            if (c.f1422a) {
                return (CharSequence) c.b;
            }
            if (!SkuPhotoBrowseActivity.this.aP) {
                return "empty_price";
            }
            JSONObject jSONObject = null;
            if (com.xunmeng.pinduoduo.sku_browse.a.a.a() && SkuPhotoBrowseActivity.this.q != null && !SkuPhotoBrowseActivity.this.q.isEmpty()) {
                jSONObject = (JSONObject) l.y(SkuPhotoBrowseActivity.this.q, i % l.u(SkuPhotoBrowseActivity.this.q));
            }
            if (jSONObject != null) {
                return SkuPhotoBrowseActivity.this.bC(jSONObject);
            }
            return com.xunmeng.pinduoduo.rich.g.a("¥ " + ((String) l.y(SkuPhotoBrowseActivity.this.p, i % l.u(SkuPhotoBrowseActivity.this.p)))).h(0, 1, 15).h(1, 2, 10).r();
        }

        @Override // com.xunmeng.pinduoduo.sku_browse.sku.a
        public SkuIndicator f(Context context) {
            e c = com.android.efix.d.c(new Object[]{context}, this, f21008a, false, 12229);
            if (c.f1422a) {
                return (SkuIndicator) c.b;
            }
            return new SkuIndicator(context);
        }

        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(int i, String str) {
            SkuPhotoBrowseActivity.this.bf = str;
            int i2 = i - 1;
            SkuPhotoBrowseActivity.this.bE(i2);
            if (SkuPhotoBrowseActivity.this.aQ != 0 && SkuPhotoBrowseActivity.this.n != null && l.u(SkuPhotoBrowseActivity.this.n) > 0) {
                if (!com.xunmeng.pinduoduo.sku_browse.a.a.g() || !SkuPhotoBrowseActivity.this.bx) {
                    Message0 message0 = new Message0(BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE);
                    if (SkuPhotoBrowseActivity.this.z) {
                        SkuPhotoBrowseActivity.this.bd = i - 2;
                    } else {
                        SkuPhotoBrowseActivity skuPhotoBrowseActivity = SkuPhotoBrowseActivity.this;
                        skuPhotoBrowseActivity.bd = i2 % l.u(skuPhotoBrowseActivity.n);
                    }
                    message0.put("page", Integer.valueOf(SkuPhotoBrowseActivity.this.bd));
                    message0.put("identify", Integer.valueOf(SkuPhotoBrowseActivity.this.aQ));
                    boolean z = true;
                    message0.put("default_mode", Boolean.valueOf((!SkuPhotoBrowseActivity.this.z || i == 1) ? false : false));
                    MessageCenter.getInstance().send(message0);
                    SkuPhotoBrowseActivity skuPhotoBrowseActivity2 = SkuPhotoBrowseActivity.this;
                    skuPhotoBrowseActivity2.bD(skuPhotoBrowseActivity2.bd);
                }
            }
        }
    }

    private void bA(List<? extends Object> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, m, false, 12266).f1422a && list != null && !list.isEmpty()) {
            Object y = l.y(list, 0);
            l.C(list, 0, l.y(list, l.u(list) - 1));
            list.add(y);
        }
    }

    private void bB() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, m, false, 12267).f1422a) {
            return;
        }
        this.L = findViewById(R.id.pdd_res_0x7f090cb8);
        this.t = (ViewPager) findViewById(R.id.pdd_res_0x7f091e59);
        this.u = (TextView) findViewById(R.id.pdd_res_0x7f091911);
        this.aW = (SkuNavigatorView) findViewById(R.id.pdd_res_0x7f09155e);
        this.aX = (DragLayout) findViewById(R.id.pdd_res_0x7f0905e1);
        this.aY = (FrameLayout) findViewById(R.id.pdd_res_0x7f0905e2);
        this.bo = (ViewStub) findViewById(R.id.pdd_res_0x7f091eb8);
        if (this.aP) {
            this.aW.setTranslationY(-ScreenUtil.dip2px(42.0f));
        }
        if (this.x) {
            ((Space) findViewById(R.id.pdd_res_0x7f0900de)).getLayoutParams().height = ScreenUtil.getDisplayWidth(this);
        }
        List<String> list = this.n;
        if (list != null && l.u(list) != 0) {
            this.s = new com.xunmeng.pinduoduo.sku_browse.b.a(this, this.r, this.t, this.n, this.y);
            com.xunmeng.pinduoduo.api_review.entity.d l = com.xunmeng.pinduoduo.api_review.entity.d.l(com.pushsdk.a.d, com.xunmeng.pinduoduo.sku_browse.c.c.a(this.bk), 10014, false, this.bl);
            this.bm = l;
            this.s.w(l, this.bk);
            this.s.q = this.aP;
            this.s.u(this.aR);
            this.s.r = this.bi;
            this.s.n = new a.b() { // from class: com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21007a;

                @Override // com.xunmeng.pinduoduo.sku_browse.b.a.b
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, f21007a, false, 12205).f1422a) {
                        return;
                    }
                    SkuPhotoBrowseActivity.this.onBackPressed();
                }
            };
            this.s.o = new a.InterfaceC0861a(this) { // from class: com.xunmeng.pinduoduo.sku_browse.activity.a
                private final SkuPhotoBrowseActivity b;

                @Override // com.xunmeng.pinduoduo.sku_browse.b.a.InterfaceC0861a
                public void a(float f) {
                    this.b.H(f);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
            this.t.setAdapter(this.s);
            if (this.s != null) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Goods, "SkuPhotoBrowseActivity#initView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku_browse.activity.b

                    /* renamed from: a  reason: collision with root package name */
                    private final SkuPhotoBrowseActivity f21012a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f21012a.G();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21012a = this;
                    }
                }, 350L);
            }
            int i2 = this.r;
            if (this.y) {
                i = l.u(this.n) * 100;
            } else {
                i = 0;
            }
            int i3 = i2 + i;
            this.bc = i3;
            this.t.setCurrentItem(i3);
            if (this.r == 0 && this.z) {
                this.aV = true;
            } else {
                this.aV = false;
                bE(i3);
            }
            this.aW.setVisibility(0);
            this.aW.setDefaultMode(this.z);
            this.aW.setPadding(ScreenUtil.getDisplayWidth(this) / 2);
            int u = (i3 + 1) % l.u(this.n);
            bG(u);
            this.aW.setCurrentIndex(u);
            this.aW.setAdapter(new AnonymousClass3());
            this.t.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21009a;

                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i4) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i4)}, this, f21009a, false, 12234).f1422a || l.u(SkuPhotoBrowseActivity.this.n) == 1) {
                        return;
                    }
                    SkuPhotoBrowseActivity.this.aW.d(i4);
                }

                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i4, float f, int i5) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i4), new Float(f), new Integer(i5)}, this, f21009a, false, 12213).f1422a || l.u(SkuPhotoBrowseActivity.this.n) == 1) {
                        return;
                    }
                    SkuPhotoBrowseActivity.this.aW.b((i4 + 1) % l.u(SkuPhotoBrowseActivity.this.n), f, i5);
                }

                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i4) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i4)}, this, f21009a, false, 12219).f1422a || l.u(SkuPhotoBrowseActivity.this.n) == 1) {
                        return;
                    }
                    if (SkuPhotoBrowseActivity.this.bc != i4 && SkuPhotoBrowseActivity.this.s.m != null) {
                        PhotoView photoView = (PhotoView) SkuPhotoBrowseActivity.this.s.m.findViewById(R.id.pdd_res_0x7f091567);
                        if (photoView != null) {
                            photoView.setScale(1.0f);
                        }
                        SkuPhotoBrowseActivity.this.aW.setVisibility(0);
                        SkuPhotoBrowseActivity.this.bc = i4;
                    }
                    int u2 = (i4 + 1) % l.u(SkuPhotoBrowseActivity.this.n);
                    SkuPhotoBrowseActivity.this.bG(u2);
                    SkuPhotoBrowseActivity.this.aW.c(u2);
                }
            });
            this.aX.setDragLayoutBackground(this.aY);
            this.aX.setOnDragListener(new DragLayout.a() { // from class: com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21010a;

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public void dragDown(float f, float f2, float f3) {
                    if (com.android.efix.d.c(new Object[]{new Float(f), new Float(f2), new Float(f3)}, this, f21010a, false, 12231).f1422a) {
                        return;
                    }
                    SkuPhotoBrowseActivity.this.C(f, f2, f3, false);
                }

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public void endDrag() {
                    if (com.android.efix.d.c(new Object[0], this, f21010a, false, 12232).f1422a) {
                        return;
                    }
                    SkuPhotoBrowseActivity.this.B(false);
                    SkuPhotoBrowseActivity.this.aU = false;
                    SkuPhotoBrowseActivity.this.aZ.setZoomable(true);
                    SkuPhotoBrowseActivity.this.aT = false;
                    SkuPhotoBrowseActivity.this.aY.setAlpha(1.0f);
                }

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public void onDragging(float f, float f2) {
                    if (com.android.efix.d.c(new Object[]{new Float(f), new Float(f2)}, this, f21010a, false, 12227).f1422a) {
                        return;
                    }
                    if (!SkuPhotoBrowseActivity.this.aU) {
                        SkuPhotoBrowseActivity.this.B(true);
                        SkuPhotoBrowseActivity.this.aU = true;
                    }
                    if (!SkuPhotoBrowseActivity.this.aT) {
                        SkuPhotoBrowseActivity.this.aZ.setZoomable(false);
                        SkuPhotoBrowseActivity.this.aT = true;
                    }
                    SkuPhotoBrowseActivity.this.aY.setAlpha(f);
                }

                @Override // com.xunmeng.pinduoduo.drag.DragLayout.a
                public boolean supportDrag() {
                    e c = com.android.efix.d.c(new Object[0], this, f21010a, false, 12222);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    View view = SkuPhotoBrowseActivity.this.s.m;
                    if (view == null) {
                        return false;
                    }
                    SkuPhotoBrowseActivity.this.aZ = (PhotoView) view.findViewById(R.id.pdd_res_0x7f091567);
                    SkuPhotoBrowseActivity.this.ba = (ImageView) view.findViewById(R.id.pdd_res_0x7f09094d);
                    if (SkuPhotoBrowseActivity.this.aS || SkuPhotoBrowseActivity.this.bb == null) {
                        return false;
                    }
                    return (SkuPhotoBrowseActivity.this.ba == null || SkuPhotoBrowseActivity.this.ba.getVisibility() != 0) && SkuPhotoBrowseActivity.this.aZ != null && ((double) SkuPhotoBrowseActivity.this.aZ.getScale()) == 1.0d;
                }
            });
        }
        if (this.w) {
            this.u.setVisibility(0);
        } else {
            this.u.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bD(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 12270).f1422a) {
            return;
        }
        if (!this.bs) {
            IconSVGView iconSVGView = this.bn;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.z) {
            i++;
        }
        if (i >= 0 && i < l.u(this.n)) {
            if (this.bo.getParent() != null) {
                IconSVGView iconSVGView2 = (IconSVGView) this.bo.inflate().findViewById(R.id.pdd_res_0x7f0908f6);
                this.bn = iconSVGView2;
                iconSVGView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_browse.activity.c

                    /* renamed from: a  reason: collision with root package name */
                    private final SkuPhotoBrowseActivity f21013a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f21013a.F(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21013a = this;
                    }
                });
            }
            IconSVGView iconSVGView3 = this.bn;
            if (iconSVGView3 != null) {
                iconSVGView3.setVisibility(0);
            }
            this.bq.l((String) l.y(this.n, i));
            if (this.z && i == 0) {
                this.bq.j(this.bl);
                return;
            }
            g gVar = this.bq;
            Object[] objArr = new Object[1];
            String str = this.bf;
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            objArr[0] = str;
            gVar.q(ImString.getString(R.string.app_photo_browse_share_content, objArr));
            g gVar2 = this.bq;
            gVar2.j(this.bq.e + this.bl);
            return;
        }
        IconSVGView iconSVGView4 = this.bn;
        if (iconSVGView4 != null) {
            iconSVGView4.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bE(int i) {
        int u;
        String str;
        int i2 = 1;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 12285).f1422a) {
            return;
        }
        boolean z = this.z;
        if (z && i == 0) {
            this.aV = true;
            this.u.setVisibility(4);
            return;
        }
        this.aV = false;
        if (z) {
            u = l.u(this.n) - 1;
        } else {
            u = l.u(this.n);
        }
        if (u == 0) {
            return;
        }
        if (this.z) {
            str = i + "/" + u;
        } else {
            int i3 = (i % u) + 1;
            if (i3 > l.u(this.n)) {
                i2 = l.u(this.n);
            } else if (i3 >= 1) {
                i2 = i3;
            }
            str = i2 + "/" + u;
        }
        if (this.w) {
            this.u.setVisibility(0);
        }
        l.O(this.u, str);
    }

    private EasyTransitionOptions.ViewAttrs bF(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, m, false, 12287);
        if (c.f1422a) {
            return (EasyTransitionOptions.ViewAttrs) c.b;
        }
        Map<String, EasyTransitionOptions.ViewAttrs> map = this.bb;
        if (map == null || l.M(map) == 0) {
            return null;
        }
        if (l.M(this.bb) == 1) {
            Iterator<String> it = this.bb.keySet().iterator();
            if (it.hasNext()) {
                return (EasyTransitionOptions.ViewAttrs) l.h(this.bb, it.next());
            }
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (EasyTransitionOptions.ViewAttrs) l.h(this.bb, l.k(str, " ")[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bG(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 12289).f1422a) {
            return;
        }
        if (this.bm != null && i < l.u(this.p)) {
            this.bm.i = (String) l.y(this.p, i);
            this.bm.h = (String) l.y(this.aN, i);
            if (TextUtils.isEmpty(this.bm.h)) {
                this.bm.h = com.pushsdk.a.d;
                this.bm.i = this.bj;
            }
        }
        if (i < l.u(this.aO)) {
            this.bv.c((String) l.y(this.aO, i));
        }
    }

    private void by() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12264).f1422a) {
            return;
        }
        this.bq.j(this.bl);
        this.bq.n(4);
        this.bq.k(this.bp);
        this.bq.m(this.bk);
        boolean z = !TextUtils.isEmpty(this.bp);
        this.bs = z;
        if (z) {
            EventTrackSafetyUtils.with(this).appendSafely("page_sn", "10014").pageElSn(4693286).appendSafely("goods_id", this.bk).impr().track();
        }
        this.bv.f16187a = this.bk;
    }

    public IPicShareHelper A() {
        e c = com.android.efix.d.c(new Object[0], this, m, false, 12263);
        if (c.f1422a) {
            return (IPicShareHelper) c.b;
        }
        if (this.br == null) {
            this.br = (IPicShareHelper) Router.build("goods_pic_share_helper").getGlobalService(IPicShareHelper.class);
        }
        return this.br;
    }

    public void B(boolean z) {
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 12273).f1422a) {
            return;
        }
        TextView textView = this.u;
        if (this.w && !z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.aV) {
            this.u.setVisibility(8);
        }
        SkuNavigatorView skuNavigatorView = this.aW;
        if (z) {
            i2 = 8;
        }
        skuNavigatorView.setVisibility(i2);
    }

    public void C(float f, float f2, float f3, boolean z) {
        if (com.android.efix.d.c(new Object[]{new Float(f), new Float(f2), new Float(f3), new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 12280).f1422a) {
            return;
        }
        if (!this.aP && this.bb != null && !this.aS) {
            this.aS = true;
            B(true);
            com.xunmeng.pinduoduo.drag.b.b(this.aY, this.aX, bF(this.bf), new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21011a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (com.android.efix.d.c(new Object[]{animator}, this, f21011a, false, 12221).f1422a) {
                        return;
                    }
                    SkuPhotoBrowseActivity.this.finish();
                    SkuPhotoBrowseActivity.this.overridePendingTransition(0, 0);
                    SkuPhotoBrowseActivity.this.aS = false;
                }
            }, f, f2, f3, false, z);
        } else if (!this.aS) {
            super.onBackPressed();
            overridePendingTransition(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
        }
    }

    public IShareBitmapService D() {
        e c = com.android.efix.d.c(new Object[0], this, m, false, 12303);
        if (c.f1422a) {
            return (IShareBitmapService) c.b;
        }
        if (this.bt == null) {
            this.bt = (IShareBitmapService) Router.build("IShareBitmapService").getGlobalService(IShareBitmapService.class);
        }
        return this.bt;
    }

    public IScreenShotService E() {
        e c = com.android.efix.d.c(new Object[0], this, m, false, 12304);
        if (c.f1422a) {
            return (IScreenShotService) c.b;
        }
        if (this.bu == null) {
            IScreenShotService iScreenShotService = (IScreenShotService) Router.build("screen_service").getModuleService(IScreenShotService.class);
            this.bu = iScreenShotService;
            iScreenShotService.initService(this, IScreenShotService.a.g().b(this));
        }
        return this.bu;
    }

    @Override // com.xunmeng.pinduoduo.goods.share.q
    public void a(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, m, false, 12307).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wf", "0");
        NewEventTrackerUtils.with(this).appendSafely("page_sn", "10014").pageElSn(4780511).append("goods_id", this.bk).append("share_channel", str).click().track();
    }

    @Override // com.xunmeng.pinduoduo.goods.share.q
    public void b() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12320).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wg", "0");
        this.bw = false;
    }

    @Override // com.xunmeng.pinduoduo.goods.share.q
    public void c(Bitmap bitmap) {
        if (com.android.efix.d.c(new Object[]{bitmap}, this, m, false, 12321).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wh", "0");
        com.xunmeng.pinduoduo.sku_browse.c.c.b(this, bitmap, this.bk, true);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12284).f1422a) {
            return;
        }
        this.bx = true;
        super.finish();
        Message0 message0 = new Message0(BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE);
        message0.put("identify", Integer.valueOf(this.aQ));
        message0.put("destroy", true);
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12281).f1422a) {
            return;
        }
        C(1.0f, 0.0f, 0.0f, true);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, m, false, 12262).f1422a) {
            return;
        }
        super.onCreate(bundle);
        registerEvent("message_image_downloaded", "sensitive_message_image_downloaded");
        this.bi = com.xunmeng.pinduoduo.apollo.a.l().y(this.bg, this.bh);
        bz();
        setContentView(R.layout.pdd_res_0x7f0c03fa);
        by();
        bB();
        BarUtils.m(getWindow());
        setNavigationBarColor(-16777216);
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12283).f1422a) {
            return;
        }
        super.onDestroy();
        unRegisterEvent("message_image_downloaded", "sensitive_message_image_downloaded");
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12275).f1422a) {
            return;
        }
        this.v = false;
        super.onPause();
        E().stop();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        if (!com.android.efix.d.c(new Object[]{message0}, this, m, false, 12278).f1422a && !com.xunmeng.pinduoduo.util.a.d(this) && message0 != null) {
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
                    if (c != 1 || !this.v) {
                        return;
                    }
                    if (jSONObject.optBoolean("is_success", false)) {
                        com.xunmeng.pinduoduo.sku_browse.c.a.a(this);
                    } else {
                        com.xunmeng.pinduoduo.sku_browse.c.a.b(this);
                    }
                } else if (!this.v) {
                } else {
                    if (!TextUtils.isEmpty(jSONObject.optString("path"))) {
                        com.xunmeng.pinduoduo.sku_browse.c.a.a(this);
                    } else {
                        com.xunmeng.pinduoduo.sku_browse.c.a.b(this);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12277).f1422a) {
            return;
        }
        super.onResume();
        this.v = true;
        E().start();
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService.b
    public void onShot(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, m, false, 12305).f1422a) {
            return;
        }
        if (this.bw) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074VR", "0");
            return;
        }
        Bitmap c = com.xunmeng.pinduoduo.sku_browse.c.c.c(this.L);
        if (c == null) {
            return;
        }
        NewEventTrackerUtils.with(this).appendSafely("page_sn", "10014").pageElSn(4780511).append("goods_id", this.bk).impr().track();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074We", "0");
        this.bw = true;
        D().shareBitmap(this, c, this.bv, this);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12325).f1422a) {
            return;
        }
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 12322).f1422a) {
            return;
        }
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence bC(JSONObject jSONObject) {
        e c = com.android.efix.d.c(new Object[]{jSONObject}, this, m, false, 12268);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        try {
            String optString = jSONObject.optString("prefix", com.pushsdk.a.d);
            String optString2 = jSONObject.optString("rmb", com.pushsdk.a.d);
            String optString3 = jSONObject.optString("price", com.pushsdk.a.d);
            String optString4 = jSONObject.optString("suffix", com.pushsdk.a.d);
            g.a a2 = com.xunmeng.pinduoduo.rich.g.a(optString + " " + optString2 + " " + optString3 + optString4);
            int length = optString.length();
            int i = length + 1;
            g.a h = a2.h(0, length, 13).h(length, i, 10);
            int length2 = optString2.length() + i;
            return h.h(i, length2, 15).h(length2, length2 + 1, 10).r();
        } catch (Exception e) {
            Logger.e("SkuPhotoBrowseActivity", e);
            return com.pushsdk.a.d;
        }
    }

    private void bz() {
        Intent intent;
        boolean z;
        if (!com.android.efix.d.c(new Object[0], this, m, false, 12265).f1422a && (intent = getIntent()) != null) {
            String f = j.f(intent, "photo_browse");
            String f2 = j.f(intent, "view_attrs");
            this.be = j.f(intent, "start_label");
            this.bl = j.f(intent, "goods_name");
            this.bk = j.f(intent, "goods_id");
            this.bj = j.f(intent, "min_price");
            this.bp = j.f(intent, "share_url");
            if (!TextUtils.isEmpty(f2)) {
                try {
                    this.bb = (Map) new Gson().fromJson(f2, new TypeToken<Map<String, EasyTransitionOptions.ViewAttrs>>() { // from class: com.xunmeng.pinduoduo.sku_browse.activity.SkuPhotoBrowseActivity.1
                    }.getType());
                } catch (Exception e) {
                    PLog.e("SkuPhotoBrowseActivity", e);
                }
            }
            if (TextUtils.isEmpty(f)) {
                finish();
                return;
            }
            try {
                JSONObject a2 = k.a(f);
                JSONArray jSONArray = a2.getJSONArray("browse_items");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    this.n.add(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
                    this.o.add(jSONObject.optString("label", null));
                    this.p.add(jSONObject.optString("price", com.pushsdk.a.d));
                    if (com.xunmeng.pinduoduo.sku_browse.a.a.a()) {
                        this.q.add(jSONObject.optJSONObject("price_display"));
                    }
                    this.aN.add(jSONObject.optString("share_label", com.pushsdk.a.d));
                    this.aO.add(jSONObject.optString("sku_id", com.pushsdk.a.d));
                }
                int i2 = a2.getInt("current_index");
                this.r = i2;
                if (i2 == -1) {
                    this.z = true;
                    this.r = 0;
                }
                bA(this.o);
                bA(this.p);
                bA(this.q);
                bA(this.aN);
                bA(this.aO);
                if (!this.p.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                this.aP = z;
                this.w = a2.optBoolean("show_indicator", true);
                this.x = a2.optBoolean("show_label", false);
                this.y = a2.optBoolean("is_loop", false);
                this.aQ = a2.optInt("identify", 0);
                this.aR = a2.optInt("thumb_width", 0);
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(float f) {
        int i;
        SkuNavigatorView skuNavigatorView = this.aW;
        if (skuNavigatorView != null) {
            if (f - 1.0f > 0.1d) {
                i = 8;
            } else {
                i = 0;
            }
            skuNavigatorView.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(View view) {
        if (aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(this).appendSafely("page_sn", "10014").pageElSn(4693286).appendSafely("goods_id", this.bk).click().track();
        A().doShare(this, this.bq);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G() {
        com.xunmeng.pinduoduo.sku_browse.b.a aVar;
        if (x.a(this) && (aVar = this.s) != null) {
            aVar.v();
        }
    }
}
