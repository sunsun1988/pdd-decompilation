package com.xunmeng.pinduoduo.app_base_photo_browser.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.widgets.PhotoBrowserViewPager;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.dialog.c;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends b implements View.OnLongClickListener, com.xunmeng.pinduoduo.photo_browser_effect_service.c {
    private final Map<Integer, com.xunmeng.pinduoduo.app_base_photo_browser.c.b> as;
    private String at;
    private com.xunmeng.pinduoduo.dialog.c au;

    private void aw(final String str) {
        Logger.logI("pdd.MediaBrowserPagerAdapter", "saveImage: save image with url = " + str, "0");
        ac();
        ThreadPool.getInstance().ioTask(ThreadBiz.PddUI, "MediaBrowserPagerAdapter#saveImage", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.e

            /* renamed from: a  reason: collision with root package name */
            private final d f6963a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f6963a.an(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6963a = this;
                this.b = str;
            }
        });
    }

    private void ay() {
        if (x.a(this.d)) {
            ThreadPool.getInstance().uiTask(ThreadBiz.PddUI, "MediaBrowserPagerAdapter#onSaveSucceed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.h

                /* renamed from: a  reason: collision with root package name */
                private final d f6966a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6966a.aq();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6966a = this;
                }
            });
        }
    }

    private void az() {
        if (x.a(this.d)) {
            ThreadPool.getInstance().uiTask(ThreadBiz.PddUI, "MediaBrowserPagerAdapter#onSaveFailed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.i

                /* renamed from: a  reason: collision with root package name */
                private final d f6967a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6967a.ap();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6967a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: J */
    public void m(int i, com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, final PhotoBrowserItemEntity photoBrowserItemEntity) {
        if (photoBrowserItemEntity == null) {
            l.T(bVar.itemView, 8);
            return;
        }
        if (bVar.q != null) {
            bVar.q.setOnLongClickListener(this);
        }
        l.T(bVar.itemView, 0);
        if (bVar instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.c) {
            ((com.xunmeng.pinduoduo.app_base_photo_browser.c.c) bVar).t(photoBrowserItemEntity, this.x, this.z, i, this, this.y);
        } else if (bVar instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.a) {
            ((com.xunmeng.pinduoduo.app_base_photo_browser.c.a) bVar).f(i, photoBrowserItemEntity.getImgUrl(), photoBrowserItemEntity.getEffectUrl(), new com.xunmeng.pinduoduo.app_base_photo_browser.d.a() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.d.1
                @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.a
                public void c() {
                    photoBrowserItemEntity.setImageLoadState(2);
                }

                @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.a
                public void d() {
                    photoBrowserItemEntity.setImageLoadState(1);
                }
            });
        } else if (bVar instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.b) {
            bVar.itemView.setPadding(0, 0, 0, ScreenUtil.dip2px(3.0f));
            bVar.t(photoBrowserItemEntity, this.x, this.z, i, this, this.y);
        }
    }

    public int ag() {
        return l.u(this.c);
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: ah */
    public PhotoBrowserItemEntity j() {
        return k(this.f.getCurrentItem() % ag());
    }

    public void aj() {
        if (!x.b(this.d)) {
            return;
        }
        if (PmmCheckPermission.needRequestPermissionPmm(x.d(this.d), "com.xunmeng.pinduoduo.app_base_photo_browser.adapter.a_3", "a", "android.permission.WRITE_EXTERNAL_STORAGE")) {
            PmmRequestPermission.requestPermissionsPmm(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.d.3
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    d.this.aj();
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                }
            }, 5, "com.xunmeng.pinduoduo.app_base_photo_browser.adapter.a_3", "a", "android.permission.WRITE_EXTERNAL_STORAGE");
            return;
        }
        PhotoBrowserItemEntity j = j();
        if (j != null) {
            String imgUrl = j.getImgUrl();
            String effectUrl = j.getEffectUrl();
            if (!TextUtils.isEmpty(imgUrl)) {
                if (TextUtils.isEmpty(effectUrl)) {
                    aw(imgUrl);
                } else {
                    ax(imgUrl, effectUrl, j.getOutputPath());
                }
            }
        }
        com.xunmeng.pinduoduo.dialog.c cVar = this.au;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!x.b(this.d)) {
            return false;
        }
        com.xunmeng.pinduoduo.dialog.c cVar = new com.xunmeng.pinduoduo.dialog.c(this.d, R.style.pdd_res_0x7f110214, R.layout.pdd_res_0x7f0c00b5);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.dialog.PictureDialog");
        this.au = cVar;
        Window window = cVar.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.pdd_res_0x7f110228);
        }
        this.au.f14327a = new c.a() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.d.2
            @Override // com.xunmeng.pinduoduo.dialog.c.a
            public void c() {
                d.this.aj();
            }
        };
        com.xunmeng.pinduoduo.dialog.c cVar2 = this.au;
        if (cVar2 != null) {
            cVar2.show();
        }
        return false;
    }

    public d(Context context, PhotoBrowserViewPager photoBrowserViewPager, PhotoBrowserConfig photoBrowserConfig) {
        super(context, photoBrowserViewPager, photoBrowserConfig);
        this.as = new HashMap(3);
        String effectBiz = photoBrowserConfig.getEffectBiz();
        this.at = effectBiz;
        if (TextUtils.isEmpty(effectBiz)) {
            this.at = "MEDIA_BROWSER##default";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aA */
    public /* synthetic */ void ap() {
        ad();
        ActivityToastUtil.showActivityToast(x.d(this.d), (int) R.string.app_base_photo_browser_save_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aB */
    public /* synthetic */ void aq() {
        ad();
        ActivityToastUtil.showActivityToast(x.d(this.d), (int) R.string.app_base_photo_browser_save_succeed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aC */
    public /* synthetic */ void ao(String str) {
        if (com.xunmeng.pinduoduo.app_base_photo_browser.a.b.a(str)) {
            ay();
        } else {
            az();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aD */
    public /* synthetic */ void ar(File file) {
        if (com.xunmeng.pinduoduo.app_base_photo_browser.a.b.c(file)) {
            ay();
            ab().add(file);
            return;
        }
        az();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aE */
    public /* synthetic */ void an(String str) {
        if (com.xunmeng.pinduoduo.app_base_photo_browser.a.b.a(str)) {
            ay();
        } else {
            az();
        }
    }

    private int av(int i) {
        if (N().isEnablePagerLoop() && ag() != 0) {
            return i % ag();
        }
        return i;
    }

    private void ax(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            str3 = com.xunmeng.pinduoduo.app_base_photo_browser.a.b.d("pgc_browser_effect");
        }
        String str4 = str3;
        Logger.logI("pdd.MediaBrowserPagerAdapter", "saveEffect: save effect image with effect info = " + str2 + ", url = " + str + ", output path = " + str4, "0");
        ac();
        Y().saveEffect(ThreadBiz.PddUI, str, str2, str4, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: I */
    public com.xunmeng.pinduoduo.app_base_photo_browser.c.b l(int i, LayoutInflater layoutInflater, ViewGroup viewGroup, PhotoBrowserItemEntity photoBrowserItemEntity) {
        int q = q(i);
        if (q != 3) {
            if (q != 5) {
                return com.xunmeng.pinduoduo.app_base_photo_browser.c.b.s(layoutInflater, viewGroup);
            }
            return com.xunmeng.pinduoduo.app_base_photo_browser.c.c.a(layoutInflater, viewGroup);
        } else if (com.xunmeng.pinduoduo.app_base_photo_browser.a.a.b()) {
            return com.xunmeng.pinduoduo.app_base_photo_browser.c.a.d(Y(), layoutInflater, viewGroup);
        } else {
            return com.xunmeng.pinduoduo.app_base_photo_browser.c.a.c(layoutInflater, viewGroup, Z());
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: ai */
    public com.xunmeng.pinduoduo.app_base_photo_browser.c.b i() {
        if (ag() == 0) {
            return null;
        }
        if (ag() < 3) {
            return (com.xunmeng.pinduoduo.app_base_photo_browser.c.b) l.h(this.as, Integer.valueOf(this.f.getCurrentItem() % ag()));
        }
        return (com.xunmeng.pinduoduo.app_base_photo_browser.c.b) this.f6954a.get(this.f.getCurrentItem() % ag());
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void ak(final File file) {
        ThreadPool.getInstance().ioTask(ThreadBiz.PddUI, "MediaBrowserPagerAdapter#onSaveEffectSucceed", new Runnable(this, file) { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.f

            /* renamed from: a  reason: collision with root package name */
            private final d f6964a;
            private final File b;

            @Override // java.lang.Runnable
            public void run() {
                this.f6964a.ar(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6964a = this;
                this.b = file;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void am(final String str, String str2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.PddUI, "MediaBrowserPagerAdapter#onSaveRequestDenied", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.b.g

            /* renamed from: a  reason: collision with root package name */
            private final d f6965a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f6965a.ao(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6965a = this;
                this.b = str;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.a, android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, av(i), obj);
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.a, android.support.v4.view.PagerAdapter
    public int getCount() {
        if (N().isEnablePagerLoop()) {
            return Integer.MAX_VALUE;
        }
        return l.u(this.c);
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.a, android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar;
        int ag = i % ag();
        PhotoBrowserItemEntity k = k(ag);
        List list = (List) this.b.get(q(ag));
        if (list != null && l.u(list) > 0) {
            bVar = (com.xunmeng.pinduoduo.app_base_photo_browser.c.b) list.remove(l.u(list) - 1);
        } else {
            bVar = null;
        }
        if (bVar == null) {
            bVar = l(ag, this.e, viewGroup, k);
            bVar.itemView.setTag(R.id.pdd_res_0x7f090187, bVar);
        }
        this.f6954a.put(ag, bVar);
        viewGroup.addView(bVar.itemView);
        m(ag, bVar, k);
        if (ag() < 3 && !this.as.containsKey(Integer.valueOf(ag))) {
            l.I(this.as, Integer.valueOf(ag), bVar);
        }
        return bVar.itemView;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    public int q(int i) {
        PhotoBrowserItemEntity photoBrowserItemEntity = (PhotoBrowserItemEntity) l.y(this.c, av(i));
        if (photoBrowserItemEntity == null) {
            return -1;
        }
        if (photoBrowserItemEntity.isVideoValid() && com.xunmeng.pinduoduo.app_base_photo_browser.b.a() && Router.hasRoute(com.xunmeng.pinduoduo.app_base_photo_browser.c.a())) {
            return 5;
        }
        if (H() && !TextUtils.isEmpty(photoBrowserItemEntity.getEffectUrl()) && !TextUtils.isEmpty(photoBrowserItemEntity.getImgUrl()) && Router.hasRoute("IEffectViewService")) {
            return 3;
        }
        return 4;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        int av = av(i);
        if ((obj instanceof View) && this.E != obj) {
            if (this.E != null) {
                Object tag = this.E.getTag(R.id.pdd_res_0x7f090187);
                if (tag instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.c) {
                    ((com.xunmeng.pinduoduo.app_base_photo_browser.c.c) tag).y();
                } else if (tag instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.a) {
                    ((com.xunmeng.pinduoduo.app_base_photo_browser.c.a) tag).i();
                }
            }
            View view = (View) obj;
            Object tag2 = view.getTag(R.id.pdd_res_0x7f090187);
            if (tag2 instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.c) {
                ((com.xunmeng.pinduoduo.app_base_photo_browser.c.c) tag2).g();
            } else if (tag2 instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.a) {
                ((com.xunmeng.pinduoduo.app_base_photo_browser.c.a) tag2).g();
            }
            this.E = view;
        }
        super.setPrimaryItem(viewGroup, av, obj);
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void al(String str) {
        az();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b
    protected String Z() {
        return this.at;
    }
}
