package com.xunmeng.pinduoduo.web.meepo.extension;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageVisibleToUserChangedEvent;
import com.xunmeng.pinduoduo.web.base.WebRecycleDimen;
import com.xunmeng.pinduoduo.web.base.WebRecycleType;
import com.xunmeng.pinduoduo.web.e.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebViewRecycleSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnCreateEvent, OnDestroyEvent, OnPageVisibleToUserChangedEvent {
    private final boolean enableRecyclePair = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mk_enable_recycle_pair_url_5580", "false"));
    private final boolean enhanceCompareRecycleUrl = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_enable_enhance_compare_recycle_url_6160", "false"));
    private WebRecycleType mExecutedRecycleType;
    private boolean mInsetPage;
    private String mRecycledReason;
    private String reloadPageUrl;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent
    public void onCreate(Bundle bundle) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075X9\u0005\u0007%b\u0005\u0007%s", "0", true, this.page);
        if (com.xunmeng.pinduoduo.web.prerender.a.e(this.page.l(), "pre_render_show")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075XR", "0");
            return;
        }
        boolean v = com.xunmeng.pinduoduo.web_util.q.v(this.page);
        this.mInsetPage = v;
        if (v) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ys", "0");
            return;
        }
        com.xunmeng.pinduoduo.web.j.r.a().b(this.page);
        Logger.logI("Uno.WebViewRecycleSubscriber", "page: %s", "0", this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zv\u0005\u0007%s", "0", this.page);
        com.xunmeng.pinduoduo.web.j.r.a().c(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wp\u0005\u0007%s", "0", this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageVisibleToUserChangedEvent
    public void onPageVisibleToUserChanged(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000760H\u0005\u0007%s\u0005\u0007%b\u0005\u0007%s", "0", this.page, Boolean.valueOf(z), this.page.o());
        if (this.mInsetPage) {
            return;
        }
        if (z) {
            onPageRecover();
        } else {
            recyclePairWeb();
        }
    }

    private boolean isRecycled() {
        if (this.mExecutedRecycleType != null) {
            return true;
        }
        return false;
    }

    private void recoverWeb() {
        WebRecycleType webRecycleType;
        FastJsWebView fastJsWebView = (FastJsWebView) this.page.i();
        if (fastJsWebView != null && (webRecycleType = this.mExecutedRecycleType) != null) {
            if (webRecycleType == WebRecycleType.REMOVE) {
                fastJsWebView.j();
            }
            if (this.mRecycledReason != null) {
                this.mRecycledReason = null;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762C\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.mExecutedRecycleType, this.page, this.page.o());
            this.mExecutedRecycleType = null;
            com.xunmeng.pinduoduo.web.e.b.b().g();
        }
    }

    private void recycleWebByRemove() {
        FastJsWebView fastJsWebView = (FastJsWebView) this.page.i();
        if (fastJsWebView == null) {
            return;
        }
        if (TextUtils.isEmpty(this.reloadPageUrl)) {
            this.reloadPageUrl = this.page.o();
        }
        fastJsWebView.i();
        this.mRecycledReason = WebRecycleDimen.PAIR.getReason();
        WebRecycleType webRecycleType = WebRecycleType.REMOVE;
        this.mExecutedRecycleType = webRecycleType;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000762B\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", webRecycleType, this.page, this.page.o());
        com.xunmeng.pinduoduo.web.e.b.b().f();
    }

    private Page getNextPage() {
        int e = com.xunmeng.pinduoduo.web.j.r.a().e(this.page);
        if (e >= com.xunmeng.pinduoduo.web.j.r.a().f() - 1) {
            return null;
        }
        return com.xunmeng.pinduoduo.web.j.r.a().d(e + 1);
    }

    private boolean hitRecyclePairUrl(a.C0946a c0946a, String str, String str2) {
        if (isUrlMatch(str, c0946a.a()) && isUrlMatch(str2, c0946a.b())) {
            return true;
        }
        return false;
    }

    private boolean isMatchH5LowEndDeviceUrl() {
        ConcurrentLinkedQueue<String> b = v.a().b();
        if (b.isEmpty()) {
            return false;
        }
        Iterator<String> it = b.iterator();
        while (it.hasNext()) {
            if (isUrlMatch(it.next(), this.page.o())) {
                return true;
            }
        }
        return false;
    }

    private boolean isPagePopup(Page page) {
        boolean z;
        int l = page.w().l("PAGE_STYLE", 0);
        if ((l == 1 || l == -10) && (page.n() instanceof com.xunmeng.pinduoduo.web.i)) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007604\u0005\u0007%b", "0", Boolean.valueOf(z));
        return z;
    }

    private boolean isUrlMatch(String str, String str2) {
        if (TextUtils.equals(str2, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763l", "0");
            return true;
        } else if (this.enhanceCompareRecycleUrl) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763m", "0");
            try {
                String path = Uri.parse(str).getPath();
                if (path != null && path.startsWith("/")) {
                    path = path.substring(1);
                }
                String path2 = Uri.parse(str2).getPath();
                if (path2 != null && path2.startsWith("/")) {
                    path2 = path2.substring(1);
                }
                Logger.logD(com.pushsdk.a.d, "\u0005\u000763p\u0005\u0007%s\u0005\u0007%s", "0", path, path2);
                if (path2 != null && !TextUtils.isEmpty(path2.trim()) && TextUtils.equals(path, path2)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007640\u0005\u0007%s", "0", path);
                    return true;
                }
            } catch (Throwable th) {
                Logger.e("Uno.WebViewRecycleSubscriber", "isUrlMatch", th);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007641", "0");
            return false;
        } else {
            return com.xunmeng.pinduoduo.meepo.core.g.b.b(str2, str);
        }
    }

    private void onPageRecover() {
        if (isRecycled()) {
            recoverWeb();
        }
    }

    private void recyclePairWeb() {
        Page nextPage = getNextPage();
        if (nextPage == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000761k", "0");
            return;
        }
        boolean z = !isPagePopup(nextPage);
        boolean isMatchH5LowEndDeviceUrl = isMatchH5LowEndDeviceUrl();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000761Z\u0005\u0007%b\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(this.enableRecyclePair), Boolean.valueOf(isMatchH5LowEndDeviceUrl), Boolean.valueOf(z));
        if ((this.enableRecyclePair || isMatchH5LowEndDeviceUrl) && z) {
            String o = nextPage.o();
            String o2 = this.page.o();
            List<a.C0946a> b = com.xunmeng.pinduoduo.web.e.a.a().b();
            if (!b.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
                while (V.hasNext()) {
                    if (hitRecyclePairUrl((a.C0946a) V.next(), o2, o) && !isRecycled()) {
                        recycleWebByRemove();
                        return;
                    }
                }
            }
        }
    }
}
