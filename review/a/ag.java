package com.xunmeng.pinduoduo.review.a;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.widgets.PhotoBrowserViewPager;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.review.constants.ReviewPmmError;
import com.xunmeng.pinduoduo.review.f.bi;
import com.xunmeng.pinduoduo.review.f.bj;
import com.xunmeng.pinduoduo.review.f.bk;
import com.xunmeng.pinduoduo.review.fragment.CommentPgcBrowseFragmentV2;
import com.xunmeng.pinduoduo.review.widget.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import uk.co.senab.photoview.PhotoView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag extends com.xunmeng.pinduoduo.app_base_photo_browser.b.b implements View.OnLongClickListener, com.xunmeng.pinduoduo.photo_browser_effect_service.c, bk.a, a.InterfaceC0809a {
    private com.xunmeng.pinduoduo.review.video.a.c aA;
    private PhotoBrowserItemEntity aB;
    private com.xunmeng.pinduoduo.review.widget.a aC;
    private com.xunmeng.pinduoduo.api_review.a.c aD;
    private LoadingViewHolder aE;
    private List<File> aF;
    public String ag;
    private com.xunmeng.pinduoduo.app_base_photo_browser.c.b ax;
    private CommentPgcBrowseFragmentV2 ay;
    private int az;

    public ag(CommentPgcBrowseFragmentV2 commentPgcBrowseFragmentV2, Context context, PhotoBrowserViewPager photoBrowserViewPager, PhotoBrowserConfig photoBrowserConfig, int i, com.xunmeng.pinduoduo.review.video.a.c cVar) {
        super(context, photoBrowserViewPager, photoBrowserConfig, true);
        this.ay = commentPgcBrowseFragmentV2;
        int defaultDataIndex = photoBrowserConfig.getDefaultDataIndex();
        if (defaultDataIndex >= 0 && defaultDataIndex < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            this.aB = (PhotoBrowserItemEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, defaultDataIndex);
        }
        this.az = i;
        this.aA = cVar;
    }

    private com.xunmeng.pinduoduo.review.widget.a aH() {
        if (this.aC == null) {
            com.xunmeng.pinduoduo.review.widget.a b = com.xunmeng.pinduoduo.review.widget.a.b(this.d);
            this.aC = b;
            b.f19912a = this;
        }
        return this.aC;
    }

    private void aI(final String str) {
        Logger.logI("CommentPgcBrowserPagerAdapter", "saveImage: save image with url = " + str, "0");
        ac();
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#saveImage", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.review.a.aj

            /* renamed from: a  reason: collision with root package name */
            private final ag f19713a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19713a.au(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19713a = this;
                this.b = str;
            }
        });
    }

    private void aJ(String str, String str2) {
        Logger.logI("CommentPgcBrowserPagerAdapter", "saveEffect: save effect image with effect info = " + str + ", url = " + str2, "0");
        ac();
        Y().saveEffect(ThreadBiz.Goods, str2, str, com.xunmeng.pinduoduo.review.utils.s.a("pgc_browser_effect"), this);
    }

    private void aM() {
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#onSaveSucceed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.ao

            /* renamed from: a  reason: collision with root package name */
            private final ag f19718a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19718a.aq();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19718a = this;
            }
        });
    }

    private void aN() {
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#onSaveFailed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.ap

            /* renamed from: a  reason: collision with root package name */
            private final ag f19719a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19719a.ap();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19719a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: J */
    public void m(int i, com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, PhotoBrowserItemEntity photoBrowserItemEntity) {
        boolean z;
        if (bVar.q != null) {
            bVar.q.setOnLongClickListener(this);
        }
        if (bVar instanceof bi) {
            bVar.bindData(photoBrowserItemEntity);
        } else if (bVar instanceof bk) {
            bk bkVar = (bk) bVar;
            if (photoBrowserItemEntity == this.aB) {
                z = true;
            } else {
                z = false;
            }
            bkVar.b(photoBrowserItemEntity, z, this);
        } else if (bVar instanceof bj) {
            ((bj) bVar).b(photoBrowserItemEntity, this.x, this.z, i, this);
        } else {
            bVar.t(photoBrowserItemEntity, this.x, this.z, i, this, this.y);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b
    protected String Z() {
        return EffectBiz.EVALUATION.BROWSE.VALUE;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b
    public List<File> ab() {
        if (this.aF == null) {
            this.aF = new LinkedList();
        }
        return this.aF;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b
    public void ac() {
        Window window;
        Activity d = com.xunmeng.pinduoduo.util.x.d(this.d);
        if (d != null && (window = d.getWindow()) != null) {
            ae().showLoading(window.getDecorView(), com.pushsdk.a.d, LoadingType.BLACK);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b
    public LoadingViewHolder ae() {
        if (this.aE == null) {
            this.aE = new LoadingViewHolder();
        }
        return this.aE;
    }

    public void ah(int i) {
        PhotoView photoView;
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar = this.ax;
        if (bVar != null && (photoView = bVar.q) != null && photoView.getScale() != 1.0f) {
            photoView.setScale(1.0f, 0.0f, 0.0f, false);
        }
    }

    public void ai(boolean z) {
        com.xunmeng.pinduoduo.review.video.a.c cVar = this.aA;
        if (cVar == null) {
            cVar = com.xunmeng.pinduoduo.review.video.a.b.a(this.az);
        }
        if (cVar != null) {
            cVar.f19899a = z;
        }
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar = this.ax;
        if (bVar instanceof bk) {
            ((bk) bVar).c(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.review.f.bk.a
    public void aj(boolean z) {
        this.ay.i(z);
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void al(String str) {
        com.xunmeng.pinduoduo.review.utils.e.a(ReviewPmmError.PMM_ERROR_PGC_BROWSER_SAVE_EFFECT_FAILED, str);
        if (com.xunmeng.pinduoduo.review.c.a.c()) {
            aK();
        } else {
            aN();
        }
    }

    com.xunmeng.pinduoduo.api_review.a.c an() {
        if (this.aD == null) {
            this.aD = new com.xunmeng.pinduoduo.api_review.a.c(false);
        }
        return this.aD;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar() {
        com.xunmeng.pinduoduo.review.utils.s.e(this.aF, ag.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aw(com.xunmeng.pinduoduo.review.widget.a aVar, boolean z) {
        if (com.xunmeng.pinduoduo.util.x.b(this.d)) {
            if (z) {
                aVar.e(0);
            } else {
                aVar.e(8);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.a, android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        View view = (View) obj;
        viewGroup.removeView(view);
        Object tag = view.getTag(R.id.pdd_res_0x7f090187);
        if (tag instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.b) {
            int q = q(i);
            if (tag instanceof bk) {
                q = 48;
                ((bk) tag).l();
            } else if (tag instanceof bi) {
                q = 64;
                ((bi) tag).l();
            }
            List list = (List) this.b.get(q);
            if (list == null) {
                list = new ArrayList();
                this.b.put(q, list);
            }
            list.add((com.xunmeng.pinduoduo.app_base_photo_browser.c.b) tag);
        }
        this.f6954a.remove(i);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.ay)) {
            return false;
        }
        int q = q(this.f.getCurrentItem());
        if (q == 16 || q == 64) {
            aG();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.review.widget.a.InterfaceC0809a
    public void w() {
        if (!com.xunmeng.pinduoduo.util.x.c(this.ay)) {
            return;
        }
        PermissionManager.CallBack callBack = new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.review.a.ag.1
            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onSuccessCallBack() {
                ag.this.w();
            }

            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onFailedCallBack() {
            }
        };
        com.xunmeng.pinduoduo.permission.scene_manager.c cVar = new com.xunmeng.pinduoduo.permission.scene_manager.c() { // from class: com.xunmeng.pinduoduo.review.a.ag.2
            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                if (z) {
                    ag.this.w();
                }
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        };
        if (com.xunmeng.pinduoduo.api_review.review.a.a.c()) {
            if (!com.xunmeng.pinduoduo.api_review.review.b.a.b("goods_review_save", cVar)) {
                return;
            }
        } else if (!PermissionManager.hasReadStoragePermission(this.d, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO") || !com.xunmeng.pinduoduo.api_review.review.b.a.a(this.d)) {
            PermissionManager.requestReadStoragePermission(callBack, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
            return;
        }
        PhotoBrowserItemEntity j = j();
        if (j != null) {
            String imgUrl = j.getImgUrl();
            String effectUrl = j.getEffectUrl();
            if (!TextUtils.isEmpty(imgUrl)) {
                if (TextUtils.isEmpty(effectUrl)) {
                    aI(imgUrl);
                } else {
                    aJ(effectUrl, imgUrl);
                }
            }
        }
        aH().dismiss();
    }

    @Override // com.xunmeng.pinduoduo.review.widget.a.InterfaceC0809a
    public void x() {
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar;
        PhotoView photoView;
        if (!com.xunmeng.pinduoduo.util.x.c(this.ay) || (bVar = this.ax) == null || (photoView = bVar.q) == null) {
            return;
        }
        Drawable drawable = photoView.getDrawable();
        if (drawable instanceof com.bumptech.glide.load.resource.bitmap.j) {
            com.xunmeng.pinduoduo.review.utils.r.d(this.d, ((com.bumptech.glide.load.resource.bitmap.j) drawable).c(), this.ag);
            aH().dismiss();
        }
    }

    private void aG() {
        final com.xunmeng.pinduoduo.review.widget.a aH = aH();
        com.xunmeng.pinduoduo.api_review.a.c an = an();
        com.xunmeng.pinduoduo.api_review.entity.d k = this.ay.k();
        if (k == null) {
            aH.e(8);
        } else {
            an.o(this.d, new com.xunmeng.pinduoduo.api_review.a.b(this, aH) { // from class: com.xunmeng.pinduoduo.review.a.ah
                private final ag b;
                private final com.xunmeng.pinduoduo.review.widget.a c;

                @Override // com.xunmeng.pinduoduo.api_review.a.b
                public void a(boolean z) {
                    this.b.aw(this.c, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = aH;
                }
            }, k);
        }
        aH.f19912a = this;
        aH.setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.review.a.ai

            /* renamed from: a  reason: collision with root package name */
            private final ag f19712a;

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                this.f19712a.av(dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19712a = this;
            }
        });
        aH.show();
    }

    private void aK() {
        PhotoBrowserItemEntity j = j();
        if (j != null && j.getImgUrl() != null) {
            String imgUrl = j.getImgUrl();
            Logger.logI("CommentPgcBrowserPagerAdapter", "save effect failed, save imgUrl" + imgUrl, "0");
            aL();
            aI(imgUrl);
            return;
        }
        aN();
    }

    private void aL() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#postHideLoading", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.al

            /* renamed from: a  reason: collision with root package name */
            private final ag f19715a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19715a.ad();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19715a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: I */
    public com.xunmeng.pinduoduo.app_base_photo_browser.c.b l(int i, LayoutInflater layoutInflater, ViewGroup viewGroup, PhotoBrowserItemEntity photoBrowserItemEntity) {
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b s;
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b s2;
        int q = q(i);
        if (q == 48) {
            if (this.aA != null) {
                return bk.a(viewGroup.getContext(), this.az, this.aA);
            }
            if (com.xunmeng.pinduoduo.review.c.a.g()) {
                s2 = bj.a(layoutInflater, viewGroup);
            } else {
                s2 = com.xunmeng.pinduoduo.app_base_photo_browser.c.b.s(layoutInflater, viewGroup);
            }
            s2.r.setImageResource(R.drawable.pdd_res_0x7f0705ae);
            return s2;
        } else if (q == 64) {
            return bi.a(layoutInflater, viewGroup, Y().acquire(this.d));
        } else {
            if (com.xunmeng.pinduoduo.review.c.a.g()) {
                s = bj.a(layoutInflater, viewGroup);
            } else {
                s = com.xunmeng.pinduoduo.app_base_photo_browser.c.b.s(layoutInflater, viewGroup);
            }
            s.r.setImageResource(R.drawable.pdd_res_0x7f0705ae);
            return s;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b
    public void ad() {
        ae().hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void ak(final File file) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#onSaveEffectSucceed", new Runnable(this, file) { // from class: com.xunmeng.pinduoduo.review.a.ak

            /* renamed from: a  reason: collision with root package name */
            private final ag f19714a;
            private final File b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19714a.at(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19714a = this;
                this.b = file;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void am(final String str, String str2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#onSaveRequestDenied", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.review.a.am

            /* renamed from: a  reason: collision with root package name */
            private final ag f19716a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19716a.as(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19716a = this;
                this.b = str;
            }
        });
    }

    public void ao() {
        Y().release();
        if (this.aF != null) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CommentPgcBrowserPagerAdapter#release", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.an

                /* renamed from: a  reason: collision with root package name */
                private final ag f19717a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19717a.ar();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19717a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ap() {
        ad();
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.d), (int) R.string.app_review_save_failed);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aq() {
        ad();
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.d), (int) R.string.app_review_save_succeed);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as(String str) {
        if (com.xunmeng.pinduoduo.review.utils.s.b(str)) {
            aM();
        } else {
            aN();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at(File file) {
        if (com.xunmeng.pinduoduo.review.utils.s.d(file)) {
            aM();
            ab().add(file);
        } else if (com.xunmeng.pinduoduo.review.c.a.c()) {
            aK();
        } else {
            aN();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void au(String str) {
        if (com.xunmeng.pinduoduo.review.utils.s.b(str)) {
            aM();
        } else {
            aN();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void av(DialogInterface dialogInterface) {
        an().u();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    public int q(int i) {
        boolean z;
        PhotoBrowserItemEntity k = k(i);
        if (k == null) {
            return 16;
        }
        if (!TextUtils.isEmpty(k.getEffectUrl())) {
            return 64;
        }
        if (k.isVideoValid() && com.xunmeng.pinduoduo.review.video.a.b()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return 16;
        }
        return 48;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b i2 = i();
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar = this.ax;
        if (bVar != i2) {
            if (bVar != null) {
                bVar.y();
                this.ax.i();
            }
            this.ax = i2;
            if (i2 != null) {
                i2.g();
            }
            this.ay.j(i2);
        }
    }

    @Override // com.xunmeng.pinduoduo.review.widget.a.InterfaceC0809a
    public void y() {
        an().p();
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }
}
