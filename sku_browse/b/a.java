package com.xunmeng.pinduoduo.sku_browse.b;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.android.efix.e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_review.entity.d;
import com.xunmeng.pinduoduo.b.c;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.dialog.c;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.image.ImageConfig;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.util.x;
import java.util.List;
import uk.co.senab.photoview.PhotoView;
import uk.co.senab.photoview.d;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.b.a implements c {
    public static com.android.efix.a j;
    private c.b A;
    private int B;
    private d C;
    public FragmentActivity k;
    protected List<String> l;
    public View m;
    public b n;
    public InterfaceC0861a o;
    public com.xunmeng.pinduoduo.av.b p;
    public boolean q;
    public String r;
    public com.xunmeng.pinduoduo.api_review.a.c s;
    public String t;
    private boolean z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_browse.b.a$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f21017a;
        final /* synthetic */ com.xunmeng.pinduoduo.dialog.c b;

        AnonymousClass5(String str, com.xunmeng.pinduoduo.dialog.c cVar) {
            this.f21017a = str;
            this.b = cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0078, code lost:
            if (r1.x(r1.k) == false) goto L27;
         */
        @Override // com.xunmeng.pinduoduo.dialog.c.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void c() {
            /*
                Method dump skipped, instructions count: 257
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_browse.b.a.AnonymousClass5.c():void");
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_browse.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0861a {
        void a(float f);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void c();
    }

    private int D(int i) {
        int u;
        e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, j, false, 12246);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        List<String> list = this.l;
        if (list == null || (u = l.u(list)) == 0) {
            return -1;
        }
        return i % u;
    }

    private void E(String str, final View view, PhotoView photoView) {
        if (com.android.efix.d.c(new Object[]{str, view, photoView}, this, j, false, 12257).f1422a) {
            return;
        }
        GlideUtils.with(this.k).load(str).diskCacheStrategy(DiskCacheStrategy.SOURCE).transform(new com.xunmeng.android_ui.transforms.a(this.k)).priority(Priority.IMMEDIATE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.sku_browse.b.a.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                View view2 = view;
                if (view2 != null) {
                    view2.setTag(R.id.pdd_res_0x7f090276, true);
                    Animation animation = view.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        view.clearAnimation();
                    }
                    l.T(view, 8);
                    return false;
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                View view2 = view;
                if (view2 != null) {
                    view2.setTag(R.id.pdd_res_0x7f090276, true);
                    Animation animation = view.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        view.clearAnimation();
                    }
                    l.T(view, 8);
                    return false;
                }
                return false;
            }
        }).into(photoView);
    }

    private void F(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, j, false, 12260).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.dialog.c cVar = new com.xunmeng.pinduoduo.dialog.c(this.k, R.style.pdd_res_0x7f110214, R.layout.pdd_res_0x7f0c03fe);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.dialog.PictureDialog");
        final View findViewById = cVar.findViewById(R.id.pdd_res_0x7f091e1b);
        final View findViewById2 = cVar.findViewById(R.id.pdd_res_0x7f091b4f);
        l.T(findViewById, 0);
        l.T(findViewById2, 0);
        d dVar = this.C;
        if (dVar != null) {
            dVar.f6466a = str;
            com.xunmeng.pinduoduo.api_review.a.c cVar2 = new com.xunmeng.pinduoduo.api_review.a.c(false);
            this.s = cVar2;
            cVar2.o(this.k, new com.xunmeng.pinduoduo.api_review.a.b() { // from class: com.xunmeng.pinduoduo.sku_browse.b.a.2
                @Override // com.xunmeng.pinduoduo.api_review.a.b
                public void a(boolean z) {
                    if (!x.a(a.this.k)) {
                        return;
                    }
                    if (z) {
                        EventTrackSafetyUtils.with(a.this.k).appendSafely("page_sn", "10014").pageElSn(4019860).appendSafely("goods_id", a.this.t).impr().track();
                        l.T(findViewById, 0);
                        l.T(findViewById2, 0);
                        return;
                    }
                    l.T(findViewById, 8);
                    l.T(findViewById2, 8);
                }
            }, this.C);
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_browse.b.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (a.this.s != null) {
                        a.this.s.p();
                    }
                    EventTrackSafetyUtils.with(a.this.k).appendSafely("page_sn", "10014").pageElSn(4019860).appendSafely("goods_id", a.this.t).click().track();
                }
            });
            cVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.sku_browse.b.a.4
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (a.this.s != null) {
                        a.this.s.u();
                    }
                }
            });
        } else {
            l.T(findViewById, 8);
            l.T(findViewById2, 8);
        }
        Window window = cVar.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.pdd_res_0x7f110252);
        }
        cVar.f14327a = new AnonymousClass5(str, cVar);
        cVar.show();
    }

    @Override // com.xunmeng.pinduoduo.b.a
    public View d(ViewGroup viewGroup, int i) {
        e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, j, false, 12250);
        if (c.f1422a) {
            return (View) c.b;
        }
        return LayoutInflater.from(this.k).inflate(R.layout.pdd_res_0x7f0c03fc, (ViewGroup) null);
    }

    @Override // com.xunmeng.pinduoduo.b.a
    public String f(int i) {
        e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, j, false, 12248);
        if (c.f1422a) {
            return (String) c.b;
        }
        int D = D(i);
        List<String> list = this.l;
        if (list != null && D >= 0 && D < l.u(list)) {
            return (String) l.y(this.l, D);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.b.a
    public void g(View view, int i) {
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, this, j, false, 12255).f1422a || !x.a(this.k)) {
            return;
        }
        if (this.q) {
            view.setTranslationY(-ScreenUtil.dip2px(42.0f));
        }
        final PhotoView photoView = (PhotoView) view.findViewById(R.id.pdd_res_0x7f091567);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09094d);
        if (photoView != null && findViewById != null) {
            photoView.setOnViewTapListener(this);
            photoView.setOnLongClickListener(this);
            photoView.setTag(R.id.pdd_res_0x7f091625, Integer.valueOf(i));
            photoView.setOnScaleChangeListener(new d.e(this, photoView) { // from class: com.xunmeng.pinduoduo.sku_browse.b.b

                /* renamed from: a  reason: collision with root package name */
                private final a f21019a;
                private final PhotoView c;

                @Override // uk.co.senab.photoview.d.e
                public void b(float f, float f2, float f3) {
                    this.f21019a.y(this.c, f, f2, f3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21019a = this;
                    this.c = photoView;
                }
            });
            if (D(i) == this.f8654a) {
                l.T(findViewById, 8);
            } else {
                l.T(findViewById, 0);
                findViewById.startAnimation(AnimationUtils.loadAnimation(this.k, R.anim.pdd_res_0x7f01002c));
            }
            E(GlideUtils.getWebpSupportUrl(f(i), ImageConfig.a().b()), findViewById, photoView);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        e c = com.android.efix.d.c(new Object[0], this, j, false, 12249);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.z) {
            return Integer.MAX_VALUE;
        }
        return l.u(this.l);
    }

    @Override // com.xunmeng.pinduoduo.b.a, android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        e c = com.android.efix.d.c(new Object[]{view}, this, j, false, 12254);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        c.b bVar = this.A;
        if ((bVar == null || !bVar.b(view)) && !this.k.isFinishing() && view != null && (view.getTag(R.id.pdd_res_0x7f091625) instanceof Integer)) {
            if (com.xunmeng.pinduoduo.sku_browse.a.a.b()) {
                try {
                    F(f(((Integer) view.getTag(R.id.pdd_res_0x7f091625)).intValue()));
                } catch (Exception e) {
                    Logger.e("SkuPhotoBrowseAdapter", e);
                }
            } else {
                F(f(p.b((Integer) view.getTag(R.id.pdd_res_0x7f091625))));
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.b.a, uk.co.senab.photoview.d.f
    public void onViewTap(View view, float f, float f2) {
        if (com.android.efix.d.c(new Object[]{view, new Float(f), new Float(f2)}, this, j, false, 12251).f1422a) {
            return;
        }
        c.b bVar = this.A;
        if (bVar != null && bVar.a(view, f, f2)) {
            return;
        }
        b bVar2 = this.n;
        if (bVar2 != null) {
            bVar2.c();
            return;
        }
        this.k.finish();
        this.k.overridePendingTransition(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (com.android.efix.d.c(new Object[]{viewGroup, new Integer(i), obj}, this, j, false, 12258).f1422a) {
            return;
        }
        this.m = (View) obj;
        super.setPrimaryItem(viewGroup, i, obj);
    }

    public void v() {
        View view;
        View findViewById;
        if (com.android.efix.d.c(new Object[0], this, j, false, 12259).f1422a || (view = this.m) == null || (findViewById = view.findViewById(R.id.pdd_res_0x7f09094d)) == null) {
            return;
        }
        if (findViewById.getTag(R.id.pdd_res_0x7f090276) instanceof Boolean) {
            l.T(findViewById, 8);
            return;
        }
        l.T(findViewById, 0);
        findViewById.startAnimation(AnimationUtils.loadAnimation(this.m.getContext(), R.anim.pdd_res_0x7f01002c));
    }

    public boolean x(Activity activity) {
        e c = com.android.efix.d.c(new Object[]{activity}, this, j, false, 12261);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.aimi.android.common.build.a.v < 30 || Build.VERSION.SDK_INT < 30) {
            return PermissionManager.hasWriteStoragePermission(activity);
        }
        return true;
    }

    public void w(com.xunmeng.pinduoduo.api_review.entity.d dVar, String str) {
        this.C = dVar;
        this.t = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(PhotoView photoView, float f, float f2, float f3) {
        InterfaceC0861a interfaceC0861a = this.o;
        if (interfaceC0861a != null) {
            interfaceC0861a.a(photoView.getScale());
        }
    }

    public a(FragmentActivity fragmentActivity, int i, ViewPager viewPager, List<String> list, boolean z) {
        super(fragmentActivity, i, viewPager);
        this.B = 0;
        this.k = fragmentActivity;
        this.l = list;
        this.z = z;
    }

    public void u(int i) {
        this.B = i;
    }
}
