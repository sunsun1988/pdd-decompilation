package com.xunmeng.pinduoduo.home.base.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m {
    private ICommonCallBack<HomeTabList> f;
    private HomeTabList i;
    private List<String> g = new ArrayList();
    private List<String> h = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public Map<String, HomeTopTab> f16373a = new HashMap();
    private boolean j = false;

    public void c() {
        this.j = true;
        ICommonCallBack<HomeTabList> iCommonCallBack = this.f;
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, this.i);
        }
    }

    public static String e(String str) {
        HomeTabList homeTabList = IHomeBiz.c.f16353a.getHomeTabList();
        if (homeTabList == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Hm", "0");
            return null;
        }
        List<HomeTopTab> allTopOpts = homeTabList.getAllTopOpts();
        if (allTopOpts != null && com.xunmeng.pinduoduo.aop_defensor.l.u(allTopOpts) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(allTopOpts);
            while (V.hasNext()) {
                HomeTopTab homeTopTab = (HomeTopTab) V.next();
                if (homeTopTab != null) {
                    if (TextUtils.equals(str, homeTopTab.getImage())) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073HO", "0");
                        return homeTopTab.getImageFilePath();
                    } else if (TextUtils.equals(str, homeTopTab.getSelectedImage())) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073HP", "0");
                        return homeTopTab.getSelectedImageFilePath();
                    }
                }
            }
        }
        return null;
    }

    private static List<String> m(SkinConfig skinConfig, List<HomeBottomTab> list) {
        ArrayList arrayList = new ArrayList(5);
        if (list != null && !list.isEmpty() && skinConfig != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) V.next();
                if (homeBottomTab != null) {
                    String tabImageUrl = skinConfig.getTabImageUrl(homeBottomTab.group);
                    if (!TextUtils.isEmpty(tabImageUrl) && !d.d(tabImageUrl)) {
                        arrayList.add(tabImageUrl);
                    }
                }
            }
        }
        return arrayList;
    }

    public void b(HomeTabList homeTabList, ICommonCallBack<HomeTabList> iCommonCallBack) {
        List<HomeBottomTab> list = homeTabList.bottom_tabs;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.i = homeTabList;
            this.f = iCommonCallBack;
            this.g.clear();
            this.h.clear();
            this.f16373a.clear();
            this.j = false;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) V.next();
                String str = homeBottomTab.image;
                String str2 = homeBottomTab.image_selected;
                if (!d.d(str) && !TextUtils.isEmpty(str) && str.startsWith("http")) {
                    this.g.add(str);
                }
                if (!d.d(str2) && !TextUtils.isEmpty(str2) && str2.startsWith("http")) {
                    this.g.add(str2);
                }
                List<String> m = m(homeTabList.getSelectedTabBottomSkin(homeBottomTab.group), list);
                if (!m.isEmpty()) {
                    this.g.addAll(m);
                }
            }
            List<HomeTopTab> allTopOpts = homeTabList.getAllTopOpts();
            if (allTopOpts != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(allTopOpts);
                while (V2.hasNext()) {
                    HomeTopTab homeTopTab = (HomeTopTab) V2.next();
                    if (homeTopTab != null) {
                        String image = homeTopTab.getImage();
                        String selectedImage = homeTopTab.getSelectedImage();
                        if (!TextUtils.isEmpty(image) && image.startsWith("http")) {
                            this.h.add(image);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f16373a, image, homeTopTab);
                        }
                        if (!TextUtils.isEmpty(selectedImage) && selectedImage.startsWith("http")) {
                            this.h.add(selectedImage);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f16373a, selectedImage, homeTopTab);
                        }
                    }
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) == 0 && this.f != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.h) == 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073GO", "0");
                this.f.invoke(0, homeTabList);
                return;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) > 0) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.g));
                while (V3.hasNext()) {
                    k((String) V3.next());
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.h) > 0) {
                Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.h));
                while (V4.hasNext()) {
                    l((String) V4.next());
                }
                return;
            }
            return;
        }
        iCommonCallBack.invoke(60000, homeTabList);
    }

    public void d(String str) {
        if (this.j) {
            return;
        }
        this.g.remove(str);
        this.h.remove(str);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) == 0 && this.f != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.h) == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Hg", "0");
            this.f16373a.clear();
            this.f.invoke(0, this.i);
        }
    }

    private void k(final String str) {
        GlideUtils.with(NewBaseApplication.getContext()).load(str).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.f.f()).ignoreComponentPackage().pageSn(10002L).into(new EmptyTarget<com.bumptech.glide.load.resource.a.b>() { // from class: com.xunmeng.pinduoduo.home.base.util.m.1
            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            /* renamed from: c */
            public void onResourceReady(com.bumptech.glide.load.resource.a.b bVar) {
                m.this.d(str);
            }

            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            public void onLoadFailed(Drawable drawable) {
                PLog.logE("TabImageDownloader", "tab icon " + str + " load failed", "0");
                m.this.c();
            }
        });
    }

    private void l(final String str) {
        GlideUtils.with(NewBaseApplication.getContext()).load(str).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.f.f()).ignoreComponentPackage().pageSn(10002L).loadMonitorListener(new GlideUtils.b() { // from class: com.xunmeng.pinduoduo.home.base.util.m.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
            public void d(com.xunmeng.pinduoduo.glide.monitor.c cVar, Object obj, Object obj2, Target target, boolean z, boolean z2) {
                HomeTopTab homeTopTab;
                if (!TextUtils.isEmpty(str) && (homeTopTab = (HomeTopTab) com.xunmeng.pinduoduo.aop_defensor.l.h(m.this.f16373a, str)) != null) {
                    if (TextUtils.equals(homeTopTab.getImage(), str)) {
                        if (cVar != null && !TextUtils.isEmpty(cVar.d())) {
                            PLog.logI("TabImageDownloader", "setImageFilePath of " + homeTopTab.opt_name, "0");
                            homeTopTab.setImageFilePath(cVar.d());
                        } else {
                            homeTopTab.setImageFilePath(m.e(str));
                        }
                        if (obj instanceof com.bumptech.glide.load.resource.bitmap.j) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Hj", "0");
                            Bitmap c = ((com.bumptech.glide.load.resource.bitmap.j) obj).c();
                            if (c != null) {
                                homeTopTab.setImageDrawable(e.v(c));
                            }
                        }
                    }
                    if (TextUtils.equals(homeTopTab.getSelectedImage(), str)) {
                        if (cVar != null && !TextUtils.isEmpty(cVar.d())) {
                            PLog.logI("TabImageDownloader", "setSelectedImageFilePath of " + homeTopTab.opt_name, "0");
                            homeTopTab.setSelectedImageFilePath(cVar.d());
                        } else {
                            homeTopTab.setSelectedImageFilePath(m.e(str));
                        }
                        if (obj instanceof com.bumptech.glide.load.resource.bitmap.j) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073HT", "0");
                            Bitmap c2 = ((com.bumptech.glide.load.resource.bitmap.j) obj).c();
                            if (c2 != null) {
                                homeTopTab.setSelectedImageDrawable(e.v(c2));
                            }
                        }
                    }
                }
                m.this.d(str);
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
            public void e(com.xunmeng.pinduoduo.glide.monitor.c cVar, Exception exc, Object obj, Target target, boolean z) {
                PLog.logE("TabImageDownloader", "top tab icon " + str + " load failed", "0");
                m.this.c();
            }
        }).into(new EmptyTarget());
    }
}
