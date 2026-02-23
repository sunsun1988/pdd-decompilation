package com.xunmeng.pinduoduo.goods.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.support.v4.util.Pair;
import android.support.v4.view.PagerAdapter;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.entity.ForwardProps;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.google.gson.JsonObject;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.b.t;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.c;
import com.xunmeng.pinduoduo.goods.service.video.IGoodsBannerVideoService;
import com.xunmeng.pinduoduo.goods.util.ad;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.util.al;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends PagerAdapter implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15679a;
    private String G;
    private ViewGroup.LayoutParams H;
    private IGoodsBannerVideoService J;
    private GoodsEntity.GalleryEntity K;
    private boolean L;
    private boolean M;
    private LinkedList<ImageView> N;
    private Integer O;
    private Integer P;
    private com.xunmeng.pinduoduo.goods.m.a Q;
    public final a f;
    public String g;
    public com.xunmeng.pinduoduo.goods.i.b h;
    public String i;
    public boolean j;
    public final com.xunmeng.pinduoduo.goods.holder.z k;
    public final com.xunmeng.pinduoduo.goods.m.b m;
    public boolean b = false;
    public final List<com.xunmeng.pinduoduo.goods.model.a.a> c = new ArrayList();
    public final SparseArray<Pair<String, ImageView>> d = new SparseArray<>();
    public final HashMap<Integer, Boolean> e = new HashMap<>();
    private final List<Integer> I = new ArrayList();
    public final Map<String, Boolean> l = new HashMap();
    public int n = -1;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(int i, boolean z, String str);

        void b(View view, int i);

        void c(ViewGroup viewGroup, int i);

        void d();
    }

    private View R(ViewGroup viewGroup, String str, String str2, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, str, str2, new Integer(i)}, this, f15679a, false, 7175);
        if (c.f1422a) {
            return (View) c.b;
        }
        q().setAudioFocusPriority(this.n);
        View video = q().setVideo(viewGroup, str2, this.k.f15966a, x());
        if (this.k.A()) {
            q().setVideoButtonGravity(17);
        }
        if (video != null) {
            if (com.xunmeng.pinduoduo.goods.util.j.aq()) {
                q().setOnVideoPlayListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.b.u

                    /* renamed from: a  reason: collision with root package name */
                    private final t f15682a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f15682a.F(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15682a = this;
                    }
                });
            }
            ImageView thumbImageView = q().getThumbImageView();
            if (thumbImageView != null) {
                a aVar = this.f;
                if (aVar != null) {
                    aVar.c(viewGroup, i);
                }
                if (!TextUtils.isEmpty(this.i)) {
                    thumbImageView.setContentDescription(this.i);
                }
                ab(viewGroup.getContext(), str, thumbImageView, i);
                video.setTag(R.id.pdd_res_0x7f09161e, Integer.valueOf(i));
                video.setOnClickListener(this);
            }
            S(viewGroup.getContext());
            viewGroup.addView(video, this.H);
            T(video, viewGroup.getContext());
        }
        return video;
    }

    private void S(Context context) {
        int i;
        if (!com.android.efix.d.c(new Object[]{context}, this, f15679a, false, 7180).f1422a && this.H == null) {
            int i2 = -1;
            if (com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
                i2 = com.xunmeng.pinduoduo.goods.util.b.a.c(context);
                i = i2;
            } else {
                i = -1;
            }
            this.H = new ViewGroup.LayoutParams(i2, i);
        }
    }

    private void T(View view, Context context) {
        if (com.android.efix.d.c(new Object[]{view, context}, this, f15679a, false, 7184).f1422a || !com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
            return;
        }
        int c = com.xunmeng.pinduoduo.goods.util.b.a.c(context);
        ay.k(view, c, c);
    }

    private com.xunmeng.pinduoduo.goods.j.a.y U(final c.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, f15679a, false, 7190);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.j.a.y) c.b;
        }
        final GoodsDynamicSection goodsDynamicSection = new GoodsDynamicSection();
        goodsDynamicSection.setSectionId(aVar.f15800a);
        goodsDynamicSection.setData((JsonObject) aVar.c);
        goodsDynamicSection.setTrackList(aVar.e());
        goodsDynamicSection.setTemplate(aVar.b);
        com.xunmeng.pinduoduo.goods.j.a.y yVar = new com.xunmeng.pinduoduo.goods.j.a.y(goodsDynamicSection, goodsDynamicSection.getLegoSection2());
        yVar.c = new com.xunmeng.pinduoduo.goods.j.a.x(aVar, goodsDynamicSection) { // from class: com.xunmeng.pinduoduo.goods.b.v
            private final c.a b;
            private final GoodsDynamicSection c;

            @Override // com.xunmeng.pinduoduo.goods.j.a.x
            public void a() {
                t.E(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
                this.c = goodsDynamicSection;
            }
        };
        return yVar;
    }

    private com.xunmeng.pinduoduo.lego.service.m V(c.a aVar, Context context) {
        String str;
        String jsonObject;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, context}, this, f15679a, false, 7191);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.service.m) c.b;
        }
        com.xunmeng.pinduoduo.goods.helper.b bVar = aVar.b;
        String str2 = com.pushsdk.a.d;
        if (bVar == null) {
            str = com.pushsdk.a.d;
        } else {
            str = bVar.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.xunmeng.pinduoduo.lego.service.m b2 = com.xunmeng.pinduoduo.goods.j.c.b(context, "GoodsDetail.ProductBannerAdapter");
        if (!(b2 instanceof View)) {
            return null;
        }
        if ((aVar.c instanceof JsonObject) && !TextUtils.isEmpty(str)) {
            b2.k(2055, U(aVar));
            com.xunmeng.pinduoduo.aop_defensor.l.T((View) b2, 0);
            JsonObject jsonObject2 = (JsonObject) aVar.c;
            try {
                b2.i(str, "lego_detail_banner_float");
                if (com.xunmeng.pinduoduo.goods.util.j.cB()) {
                    b2.m(JSONFormatUtils.jsonElementToJSONObject(jsonObject2));
                } else {
                    b2.l(jsonObject2);
                }
            } catch (Exception e) {
                Logger.logE("GoodsDetail.ProductBannerAdapter", "[lego render error]" + e, "0");
                if (jsonObject2 == null) {
                    jsonObject = "data is null";
                } else {
                    jsonObject = jsonObject2.toString();
                }
                if (bVar != null) {
                    str2 = bVar.f15883a;
                }
                com.xunmeng.pinduoduo.goods.helper.f.d(str2, "GoodsDetail.ProductBannerAdapter");
                com.xunmeng.pinduoduo.goods.m.a.c.a(50700, "error_render_lego", jsonObject);
                return null;
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T((View) b2, 8);
        }
        return b2;
    }

    private Object W(ViewGroup viewGroup, int i, com.xunmeng.pinduoduo.goods.model.a.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i), aVar}, this, f15679a, false, 7192);
        if (c.f1422a) {
            return c.b;
        }
        a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.c(viewGroup, i);
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        ImageView Y = Y(viewGroup.getContext());
        if (!TextUtils.isEmpty(this.i)) {
            Y.setContentDescription(this.i);
        }
        S(viewGroup.getContext());
        frameLayout.addView(Y, this.H);
        T(Y, viewGroup.getContext());
        String str = aVar.c;
        if (!com.xunmeng.pinduoduo.util.x.a(viewGroup.getContext())) {
            return Y;
        }
        ab(viewGroup.getContext(), str, Y, i);
        Y.setTag(R.id.pdd_res_0x7f09161e, Integer.valueOf(i));
        Y.setOnClickListener(this);
        Y.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c.a aVar3 = aVar.d;
        if (aVar3 != null) {
            Y.setScaleType(r(aVar3.d));
            Context context = frameLayout.getContext();
            if (com.xunmeng.pinduoduo.goods.util.j.cx()) {
                ProductDetailFragment productDetailFragment = this.k.n;
                if (com.xunmeng.pinduoduo.util.x.c(productDetailFragment)) {
                    context = productDetailFragment.getActivity();
                }
            }
            if (com.xunmeng.pinduoduo.util.x.a(context)) {
                com.xunmeng.pinduoduo.lego.service.m V = V(aVar3, context);
                if (V instanceof View) {
                    frameLayout.addView((View) V, -1, -1);
                }
            }
        }
        viewGroup.addView(frameLayout, this.H);
        return frameLayout;
    }

    private Object X(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f15679a, false, 7193);
        if (c.f1422a) {
            return c.b;
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.c(viewGroup, i);
        }
        ImageView Y = Y(viewGroup.getContext());
        if (!TextUtils.isEmpty(this.i)) {
            Y.setContentDescription(this.i);
        }
        S(viewGroup.getContext());
        viewGroup.addView(Y, this.H);
        T(Y, viewGroup.getContext());
        Y.setImageResource(R.drawable.pdd_res_0x7f070506);
        Y.setTag(R.id.pdd_res_0x7f09161e, Integer.valueOf(i));
        Y.setOnClickListener(this);
        return Y;
    }

    private ImageView Y(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f15679a, false, 7194);
        if (c.f1422a) {
            return (ImageView) c.b;
        }
        LinkedList<ImageView> Z = Z();
        if (Z.isEmpty()) {
            return new ImageView(context);
        }
        ImageView poll = Z.poll();
        if (poll == null) {
            return new ImageView(context);
        }
        return poll;
    }

    private LinkedList<ImageView> Z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15679a, false, 7195);
        if (c.f1422a) {
            return (LinkedList) c.b;
        }
        if (this.N == null) {
            this.N = new LinkedList<>();
        }
        return this.N;
    }

    private int aa(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f15679a, false, 7196);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.O == null) {
            this.O = Integer.valueOf(ScreenUtil.getStatusBarHeight(context));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(this.O);
    }

    public boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15679a, false, 7231);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return getCount() > 1;
    }

    public int C(int i) {
        com.xunmeng.pinduoduo.goods.model.a.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15679a, false, 7234);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) || (aVar = (com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i)) == null) {
            return 0;
        }
        return aVar.f16047a;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (com.android.efix.d.c(new Object[]{viewGroup, new Integer(i), obj}, this, f15679a, false, 7215).f1422a) {
            return;
        }
        if (obj instanceof ImageView) {
            ImageView imageView = (ImageView) obj;
            viewGroup.removeView(imageView);
            int w = w(i);
            Pair<String, ImageView> pair = this.d.get(w);
            if (pair != null && pair.second == imageView) {
                this.d.remove(w);
            }
            LinkedList<ImageView> Z = Z();
            if (com.xunmeng.pinduoduo.aop_defensor.l.w(Z) < 3) {
                imageView.setImageDrawable(null);
                Z.add(imageView);
            }
        } else if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15679a, false, 7165);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        if (u != 0 && u != 1) {
            return u * 100;
        }
        return u;
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        String str;
        View R;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f15679a, false, 7168);
        if (c.f1422a) {
            return c.b;
        }
        int w = w(i);
        if (w >= 0 && w < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            com.xunmeng.pinduoduo.goods.model.a.a aVar = (com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, w);
            if (aVar == null) {
                return X(viewGroup, w);
            }
            if (w == 0 && ag.a(this.K)) {
                GoodsEntity.GalleryEntity galleryEntity = this.K;
                if (galleryEntity != null) {
                    str = galleryEntity.getUrl();
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str) && (R = R(viewGroup, aVar.c, str, w)) != null) {
                    if (!this.L) {
                        this.L = true;
                        GoodsViewModel fromContext = GoodsViewModel.fromContext(viewGroup.getContext());
                        if (fromContext != null) {
                            fromContext.observeSceneEvent(new com.xunmeng.pinduoduo.goods.aa.b(q()));
                        }
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(viewGroup.getContext()).o().b(99046).p();
                    }
                    if (!this.M) {
                        this.M = true;
                        com.xunmeng.pinduoduo.goods.m.b bVar = this.m;
                        if (bVar != null) {
                            bVar.z("banner_video_new");
                        }
                    }
                    return R;
                }
            }
            if (w == 0 && !this.M) {
                this.M = true;
                com.xunmeng.pinduoduo.goods.m.b bVar2 = this.m;
                if (bVar2 != null) {
                    bVar2.z("banner_video_new_no_url");
                }
            }
            int i2 = aVar.f16047a;
            if (i2 != 0 && i2 != 1) {
                return X(viewGroup, w);
            }
            return W(viewGroup, w, aVar);
        }
        return X(viewGroup, w);
    }

    public void o(List<GoodsEntity.GalleryEntity> list, aq aqVar, com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.android.efix.d.c(new Object[]{list, aqVar, mVar}, this, f15679a, false, 7148).f1422a) {
            return;
        }
        if (mVar != null) {
            this.K = mVar.L.b;
        }
        this.c.clear();
        if (list != null) {
            this.c.addAll(com.xunmeng.pinduoduo.goods.model.a.c.n(list));
        }
        if (aqVar != null && aqVar.j()) {
            this.c.addAll(com.xunmeng.pinduoduo.goods.model.a.d.n(aqVar));
        }
        notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f15679a, false, 7222).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073zv", "0");
        if (aa.a()) {
            return;
        }
        Object tag = view.getTag(R.id.pdd_res_0x7f09161e);
        if (tag instanceof Integer) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
            a aVar = this.f;
            if (aVar != null) {
                aVar.b(view, b2);
                return;
            }
            return;
        }
        Context context = view.getContext();
        com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.ProductBannerAdapter#click", "o = " + tag);
    }

    public void p(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z = true;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{map}, this, f15679a, false, 7154).f1422a) {
            return;
        }
        ProductDetailFragment productDetailFragment = this.k.n;
        ForwardProps forwardProps = null;
        String str6 = com.pushsdk.a.d;
        if (productDetailFragment != null) {
            z = (productDetailFragment.X() == null || !productDetailFragment.X().isCardStyle()) ? false : false;
            String L = productDetailFragment.L();
            forwardProps = productDetailFragment.getForwardProps();
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(productDetailFragment.getReferPageContext(), "refer_page_name");
            if (h instanceof String) {
                str4 = (String) h;
            } else {
                str4 = com.pushsdk.a.d;
            }
            Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(productDetailFragment.getReferPageContext(), "refer_page_sn");
            if (h2 instanceof String) {
                str5 = (String) h2;
            } else {
                str5 = com.pushsdk.a.d;
            }
            str3 = str5;
            str2 = str4;
            z2 = z;
            str = L;
        } else {
            str = com.pushsdk.a.d;
            str2 = str;
            str3 = str2;
        }
        if (forwardProps != null) {
            str6 = forwardProps.getProps();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, BaseFragment.EXTRA_KEY_PROPS, str6);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "is_card_style", String.valueOf(z2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "card_scene", str);
        com.xunmeng.pinduoduo.goods.m.a.c.e(null, 53702, "preload_position_error", map, str2, str3);
    }

    public IGoodsBannerVideoService q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15679a, false, 7188);
        if (c.f1422a) {
            return (IGoodsBannerVideoService) c.b;
        }
        if (this.J == null) {
            this.J = (IGoodsBannerVideoService) Router.build("IGoodsBannerVideoService").getModuleService(IGoodsBannerVideoService.class);
        }
        return this.J;
    }

    public int s(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f15679a, false, 7197);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.P == null) {
            this.P = Integer.valueOf(ScreenUtil.getDisplayWidth(context));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(this.P);
    }

    public void t(Object obj, Context context) {
        String str;
        final int[][] previewRBitmap;
        final int[][] previewGBitmap;
        final int[][] previewBBitmap;
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{obj, context}, this, f15679a, false, 7198).f1422a && (obj instanceof Bitmap) && context != null) {
            final Bitmap bitmap = (Bitmap) obj;
            if (this.G == null) {
                this.G = ad.c(this.g);
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > 0) {
                str = ((com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, 0)).c;
            } else {
                str = com.pushsdk.a.d;
            }
            final String str2 = str;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.c);
            while (true) {
                if (!V.hasNext()) {
                    break;
                } else if (TextUtils.equals(this.G, ((com.xunmeng.pinduoduo.goods.model.a.a) V.next()).c)) {
                    z = true;
                    break;
                }
            }
            if (z) {
                this.b = true;
                return;
            }
            GoodsViewModel fromContext = GoodsViewModel.fromContext(context);
            if (fromContext == null) {
                previewRBitmap = null;
            } else {
                previewRBitmap = fromContext.getPreviewRBitmap();
            }
            if (fromContext == null) {
                previewGBitmap = null;
            } else {
                previewGBitmap = fromContext.getPreviewGBitmap();
            }
            if (fromContext == null) {
                previewBBitmap = null;
            } else {
                previewBBitmap = fromContext.getPreviewBBitmap();
            }
            if (previewRBitmap != null && previewGBitmap != null && previewBBitmap != null) {
                this.b = true;
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Goods).postDelayed("ProductBannerAdapter#onResourceReady", new Runnable(this, bitmap, previewRBitmap, previewGBitmap, previewBBitmap, str2) { // from class: com.xunmeng.pinduoduo.goods.b.w

                    /* renamed from: a  reason: collision with root package name */
                    private final t f15683a;
                    private final Bitmap b;
                    private final int[][] c;
                    private final int[][] d;
                    private final int[][] e;
                    private final String f;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15683a.D(this.b, this.c, this.d, this.e, this.f);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15683a = this;
                        this.b = bitmap;
                        this.c = previewRBitmap;
                        this.d = previewGBitmap;
                        this.e = previewBBitmap;
                        this.f = str2;
                    }
                }, 1500L);
            }
        }
    }

    public void u(int i, String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f15679a, false, 7204).f1422a) {
            return;
        }
        if (this.G == null) {
            this.G = ad.c(this.g);
        }
        if (i != 0 && (str2 = this.G) != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str2, str) && !this.c.isEmpty()) {
            com.xunmeng.pinduoduo.goods.model.a.a aVar = (com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, 0);
            if (aVar != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(this.G, aVar.c)) {
                HashMap hashMap = new HashMap(4);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "current_pos", com.pushsdk.a.d + i);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "banner_size", com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.l.u(this.c));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "current_image_url", str);
                p(hashMap);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073zf", "0");
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073zg", "0");
        }
    }

    public com.xunmeng.pinduoduo.goods.m.a v(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f15679a, false, 7208);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.m.a) c.b;
        }
        if (this.Q == null) {
            this.Q = new com.xunmeng.pinduoduo.goods.m.a(context, this.m);
        }
        return this.Q;
    }

    public int w(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15679a, false, 7210);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        if (u == 0) {
            return u;
        }
        return i % u;
    }

    public int x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15679a, false, 7212);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    public void z(Context context, int i) {
        if (com.android.efix.d.c(new Object[]{context, new Integer(i)}, this, f15679a, false, 7228).f1422a) {
            return;
        }
        int w = w(i);
        Pair<String, ImageView> pair = this.d.get(w);
        if (pair != null && !TextUtils.isEmpty(pair.first) && pair.second != null) {
            ab(context, pair.first, pair.second, w);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > w && w >= 0) {
            com.xunmeng.pinduoduo.goods.model.a.a aVar = (com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, w);
            if (aVar == null) {
                return;
            }
            if (!TextUtils.isEmpty(aVar.k()) && aVar.l() > 0) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(51416).o().p();
            }
        }
        if (!this.I.contains(Integer.valueOf(w))) {
            this.I.add(Integer.valueOf(w));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15681a;
        private final int d;
        private final WeakReference<Bitmap> e;
        private final WeakReference<t> f;
        private final int g;
        private final String h;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f15681a, false, 7095).f1422a) {
                return;
            }
            Bitmap bitmap = this.e.get();
            if (bitmap != null && !bitmap.isRecycled()) {
                Matrix matrix = new Matrix();
                matrix.setScale(0.1f, 0.1f);
                if (bitmap.getWidth() > 0 && this.d > 0) {
                    if (com.xunmeng.pinduoduo.goods.util.j.bK()) {
                        int width = (int) (bitmap.getWidth() * 0.1f);
                        int height = (int) (bitmap.getHeight() * 0.1f);
                        int i = (int) (this.d * 0.1f);
                        if (height < i || width <= 0 || height <= 0 || i <= 0) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00073zw", "0");
                            return;
                        }
                    }
                    try {
                        final Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.d, matrix, false);
                        final int i2 = (int) (this.d * 0.1f);
                        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Goods, "ProductBannerAdapter#InnerTask_Async", new Callable(createBitmap, i2) { // from class: com.xunmeng.pinduoduo.goods.b.x

                            /* renamed from: a  reason: collision with root package name */
                            private final Bitmap f15684a;
                            private final int b;

                            @Override // java.util.concurrent.Callable
                            public Object call() {
                                Boolean valueOf;
                                valueOf = Boolean.valueOf(al.a(r0, al.b(this.f15684a, this.b)));
                                return valueOf;
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f15684a = createBitmap;
                                this.b = i2;
                            }
                        }).g("ProductBannerAdapter#InnerTask_NextOnMain", new com.xunmeng.pinduoduo.bolts.j(this) { // from class: com.xunmeng.pinduoduo.goods.b.y
                            private final t.b b;

                            @Override // com.xunmeng.pinduoduo.bolts.j
                            public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                                return this.b.b(bVar);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = this;
                            }
                        });
                        return;
                    } catch (Exception e) {
                        Logger.logE("GoodsDetail.ProductBannerAdapter", com.pushsdk.a.d + e, "0");
                        com.xunmeng.pinduoduo.goods.m.a.c.a(54000, "slide banner optimize error", "temp.getWidth() = " + bitmap.getWidth() + ", temp.getHeight() = " + bitmap.getHeight() + ", statusBarHeight = " + this.d + "; " + e);
                        return;
                    }
                }
                Logger.logE("GoodsDetail.ProductBannerAdapter", "InnerTask, temp width = " + bitmap.getWidth() + ", statusBarHeight = " + this.d, "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073zd", "0");
        }

        public b(int i, Bitmap bitmap, t tVar, int i2, String str) {
            this.d = i;
            this.e = new WeakReference<>(bitmap);
            this.f = new WeakReference<>(tVar);
            this.g = i2;
            this.h = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ Object b(com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            boolean booleanValue = ((Boolean) bVar.l()).booleanValue();
            t tVar = this.f.get();
            if (tVar == null) {
                return null;
            }
            tVar.e.put(Integer.valueOf(this.g), Boolean.valueOf(booleanValue));
            tVar.l.put(this.h, Boolean.valueOf(booleanValue));
            if (tVar.h != null) {
                tVar.h.s(this.g, !booleanValue);
            }
            return null;
        }
    }

    private void ab(final Context context, final String str, final ImageView imageView, final int i) {
        String str2;
        int i2;
        int i3;
        com.xunmeng.pinduoduo.goods.m.b bVar;
        if (com.android.efix.d.c(new Object[]{context, str, imageView, new Integer(i)}, this, f15679a, false, 7199).f1422a) {
            return;
        }
        final boolean D = this.k.D();
        if (D && (bVar = this.m) != null) {
            bVar.x(imageView);
        }
        final int aa = aa(context);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > i) {
            str2 = ((com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i)).k();
            i2 = ((com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i)).l();
        } else {
            str2 = com.pushsdk.a.d;
            i2 = 0;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        GlideUtils.Listener listener = new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.b.t.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15680a;

            private void j(Object obj) {
                if (!com.android.efix.d.c(new Object[]{obj}, this, f15680a, false, 7101).f1422a && (obj instanceof Bitmap)) {
                    Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(t.this.l, str);
                    if (bool != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(t.this.e, Integer.valueOf(i), bool);
                        if (t.this.h != null) {
                            t.this.h.s(i, true ^ com.xunmeng.pinduoduo.aop_defensor.p.g(bool));
                            return;
                        }
                        return;
                    }
                    Bitmap bitmap = (Bitmap) obj;
                    if (bitmap.isRecycled()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ze", "0");
                    } else if (bitmap.getWidth() > 0 && aa > 0) {
                        if (t.this.k.l >= 1.3f) {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            if (width > 0 && height > 0 && ((t.this.s(context) * 4) / 3) - ((t.this.s(context) * height) / width) >= aa * 2) {
                                com.xunmeng.pinduoduo.aop_defensor.l.K(t.this.e, Integer.valueOf(i), false);
                                if (t.this.h != null) {
                                    t.this.h.s(i, true);
                                    return;
                                }
                                return;
                            }
                        }
                        ThreadPool.getInstance().uiTaskWithView(imageView, ThreadBiz.Goods, "ProductBannerAdapter#loadImage#UpdateStatusBar", new b(aa, bitmap, t.this, i, str));
                    } else {
                        Logger.logI("GoodsDetail.ProductBannerAdapter", "temp.width = " + bitmap.getWidth() + ", statusBarHeight = " + aa, "0");
                        com.xunmeng.pinduoduo.aop_defensor.l.K(t.this.e, Integer.valueOf(i), false);
                        if (t.this.h != null) {
                            t.this.h.s(i, true);
                        }
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{exc, obj, target, new Byte(z ? (byte) 1 : (byte) 0)}, this, f15680a, false, 7093);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                t.this.d.put(i, new Pair<>(str, imageView));
                if (t.this.f != null) {
                    t.this.f.a(i, false, str);
                }
                Logger.logE("GoodsDetail.ProductBannerAdapter", "banner glide exception. exception:" + exc.toString() + ",realPos = " + i + ",webpUrl = " + str, "0");
                if (com.xunmeng.pinduoduo.goods.util.j.bT()) {
                    com.xunmeng.pinduoduo.goods.m.a.c.a(67000, "msg_error_goods_detail_banner_glide_exception", "exception:" + exc.toString() + ",realPos = " + i + ",webpUrl = " + str);
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                int i4;
                com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f15680a, false, 7097);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (!com.xunmeng.pinduoduo.goods.util.n.a(context)) {
                    return false;
                }
                if (D) {
                    Logger.logD("GoodsDetail.ProductBannerAdapter", "onResourceReady, realPos = " + i, "0");
                    if (t.this.m != null) {
                        t.this.m.y(imageView);
                    }
                }
                if (i == 0 && !t.this.b && com.xunmeng.pinduoduo.goods.util.j.bI()) {
                    t.this.t(obj, context);
                }
                j(obj);
                t.this.d.remove(i);
                if (t.this.f != null) {
                    t.this.f.a(i, true, str);
                }
                if ((obj2 instanceof String) && (i4 = i) >= 0 && i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(t.this.c)) {
                    ((com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(t.this.c, i)).b = (String) obj2;
                }
                if (i == 0 && !t.this.j) {
                    com.xunmeng.pinduoduo.goods.m.a.b.c("first_banner", System.currentTimeMillis() - currentTimeMillis);
                    t.this.j = true;
                }
                if (D && com.xunmeng.pinduoduo.goods.util.j.W()) {
                    t.this.u(i, str);
                }
                return false;
            }
        };
        int s = s(context);
        int i4 = (int) (s * this.k.l);
        if (com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
            s = com.xunmeng.pinduoduo.goods.util.b.a.c(context);
            i4 = s;
        }
        GlideUtils.Builder decodeDesiredSize = GlideUtils.with(context).load(str).asBitmap().watermark(str2).wmSize(i2).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).decodeDesiredSize(s, i4);
        if (this.g != null) {
            i3 = 0;
        } else {
            i3 = 300;
        }
        GlideUtils.Builder fitCenter = decodeDesiredSize.fade(i3).error(R.drawable.pdd_res_0x7f07052c).diskCacheStrategy(DiskCacheStrategy.ALL).listener(listener).fitCenter();
        if (com.xunmeng.pinduoduo.goods.util.j.V()) {
            fitCenter.loadMonitorListener(v(context));
        }
        fitCenter.into(imageView);
    }

    public static ImageView.ScaleType r(c.b bVar) {
        if (bVar == null) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (bVar.f15801a == 1) {
            return ImageView.ScaleType.CENTER_CROP;
        }
        return ImageView.ScaleType.FIT_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(Bitmap bitmap, int[][] iArr, int[][] iArr2, int[][] iArr3, String str) {
        Bitmap a2 = com.xunmeng.pinduoduo.goods.util.a.a.a(bitmap, TDnsSourceType.kDSourceProxy, TDnsSourceType.kDSourceProxy);
        int[][] c = com.xunmeng.pinduoduo.goods.util.a.a.c(a2, 1.0f, 0.0f, 0.0f);
        int[][] c2 = com.xunmeng.pinduoduo.goods.util.a.a.c(a2, 0.0f, 1.0f, 0.0f);
        int[][] c3 = com.xunmeng.pinduoduo.goods.util.a.a.c(a2, 0.0f, 0.0f, 1.0f);
        float d = ((com.xunmeng.pinduoduo.goods.util.a.a.d(iArr, c) + com.xunmeng.pinduoduo.goods.util.a.a.d(iArr2, c2)) + com.xunmeng.pinduoduo.goods.util.a.a.d(iArr3, c3)) / 3.0f;
        if (d < 0.9f) {
            HashMap hashMap = new HashMap(4);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "current_pos", "-1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "first_banner_img", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "preview_image_url", this.g);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "similarity", String.valueOf(d));
            p(hashMap);
        }
        Logger.logI("GoodsDetail.ProductBannerAdapter", "similarity:" + d, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(View view) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public t(Context context, com.xunmeng.pinduoduo.goods.holder.z zVar, a aVar, com.xunmeng.pinduoduo.goods.m.b bVar) {
        this.k = zVar;
        this.f = aVar;
        this.m = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void E(c.a aVar, GoodsDynamicSection goodsDynamicSection) {
        aVar.f(goodsDynamicSection.getTrackList());
        aVar.c = goodsDynamicSection.getLegoSection2().getData();
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    public HashMap<Integer, Boolean> A() {
        return this.e;
    }

    public List<com.xunmeng.pinduoduo.goods.model.a.a> y() {
        return this.c;
    }
}
