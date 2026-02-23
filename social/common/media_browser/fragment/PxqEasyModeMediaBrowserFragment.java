package com.xunmeng.pinduoduo.social.common.media_browser.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.dialog.c;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.EasyModeBackComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.fragment.PxqEasyModeMediaBrowserFragment;
import com.xunmeng.pinduoduo.social.common.media_browser.fw;
import com.xunmeng.pinduoduo.social.common.media_browser.gq;
import com.xunmeng.pinduoduo.social.common.util.av;
import com.xunmeng.pinduoduo.social.common.util.bp;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PxqEasyModeMediaBrowserFragment extends BaseMediaBrowserFragment {
    private com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> O;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.media_browser.fragment.PxqEasyModeMediaBrowserFragment$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f21991a;

        AnonymousClass2(String str) {
            this.f21991a = str;
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        /* renamed from: c */
        public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
            PLog.logI("PxqEasyModeMediaBrowserFragment", "downloadFile: downloadResponse = " + dVar, "0");
            if (dVar != null && dVar.f == 8) {
                av.b(dVar.c, this.f21991a, true);
                av.d(dVar.c);
                com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.ap

                    /* renamed from: a  reason: collision with root package name */
                    private final PxqEasyModeMediaBrowserFragment.AnonymousClass2 f21997a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f21997a.d();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21997a = this;
                    }
                }, "PxqEasyModeMediaBrowserFragment#downloadFile");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d() {
            PxqEasyModeMediaBrowserFragment.this.hideLoading();
            ActivityToastUtil.showActivityToast(PxqEasyModeMediaBrowserFragment.this.getActivity(), (int) R.string.app_social_common_photo_end_text);
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        public void onProgress(long j, long j2) {
            int i;
            if (j2 > 0) {
                i = (int) (j / j2);
            } else {
                i = 0;
            }
            PLog.logI("PxqEasyModeMediaBrowserFragment", "downloadFile: progress = " + j + ", total = " + j2 + ", percent = " + i, "0");
        }
    }

    private com.xunmeng.pinduoduo.social.common.media_browser.a.a P() {
        return new com.xunmeng.pinduoduo.social.common.media_browser.a.a() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.PxqEasyModeMediaBrowserFragment.1
            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> a() {
                return new EasyModeBackComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent b() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent c() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.c(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent d() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.d(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent e() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.e(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent f() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.f(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent g() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.g(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent h() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.h(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent i() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.i(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public com.xunmeng.pinduoduo.social.common.media_browser.a.d j() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.j(this);
            }
        };
    }

    private String R() {
        return StorageApi.o(SceneType.TIMELINE) + File.separator + "media_browser";
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.social.common.media_browser.fq.a
    public boolean e() {
        final String str;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Zh", "0");
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b q = q();
        boolean r = r();
        if (!r) {
            gq.k();
        }
        if (r && (q instanceof fw) && (str = ((fw) q).c) != null && !TextUtils.isEmpty(str) && str.startsWith("http")) {
            final com.xunmeng.pinduoduo.dialog.c cVar = new com.xunmeng.pinduoduo.dialog.c(getContext());
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.dialog.PictureDialog");
            cVar.f14327a = new c.a(this, str, cVar) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.ah

                /* renamed from: a  reason: collision with root package name */
                private final PxqEasyModeMediaBrowserFragment f21995a;
                private final String b;
                private final com.xunmeng.pinduoduo.dialog.c d;

                @Override // com.xunmeng.pinduoduo.dialog.c.a
                public void c() {
                    this.f21995a.M(this.b, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21995a = this;
                    this.b = str;
                    this.d = cVar;
                }
            };
            cVar.show();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment
    public com.xunmeng.pinduoduo.social.common.media_browser.b.a n() {
        if (this.g != null) {
            return this.g;
        }
        this.g = new com.xunmeng.pinduoduo.social.common.media_browser.b.a();
        this.g.f21888a = this.k;
        this.g.b = this.l;
        this.g.l = getPagerAdapter();
        this.g.j = getPhotoBrowserConfig();
        this.g.p = true;
        this.g.m = P();
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void N(String str) {
        if (!TextUtils.isEmpty(str) && str != null) {
            String S = S(str);
            PLog.logI("PxqEasyModeMediaBrowserFragment", "downloadFile: fileName = " + S + ", downloadUrl = " + str, "0");
            if (StorageApi.m(StorageApi.Params.p().v(S).z(SceneType.TIMELINE).u(StorageApi.Params.FileType.IMAGE).y(true).A())) {
                ActivityToastUtil.showActivityToast(getActivity(), (int) R.string.app_social_common_photo_end_text);
                return;
            }
            showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT);
            com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = com.xunmeng.basiccomponent.irisinterface.downloader.f.a().c(new c.a().A("pxq_media_browser").w(str).B(4).x(R()).y(S).T());
            this.O = c;
            if (c == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Zy", "0");
            } else {
                c.a(new AnonymousClass2(S));
            }
        }
    }

    private String S(String str) {
        String str2;
        String configuration;
        int i;
        if (ci.Q()) {
            String str3 = System.currentTimeMillis() + ".jpg";
            PLog.logI("PxqEasyModeMediaBrowserFragment", "getFileName: fileName = " + str3, "0");
            return str3;
        } else if (!TextUtils.isEmpty(str) && str != null) {
            int n = com.xunmeng.pinduoduo.aop_defensor.l.n(str, 47);
            if (n != -1 && (i = n + 1) < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                str2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, i);
            } else {
                str2 = str;
            }
            if (ci.P() && (configuration = Configuration.getInstance().getConfiguration("timeline.media_browser_easy_mode_image_suffix", ".jpg")) != null && !str2.endsWith(configuration)) {
                str2 = str2 + configuration;
            }
            PLog.logI("PxqEasyModeMediaBrowserFragment", "getFileName: downloadUrl = " + str + ", fileName = " + str2, "0");
            return str2;
        } else {
            return StringUtil.get36UUID();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(String str) {
        try {
            final JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            if (a2.has("need_transcode")) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(a2) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.am
                    private final JSONObject b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((com.xunmeng.pinduoduo.social.common.media_browser.c.b) obj).j(this.b.optBoolean("need_transcode"));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = a2;
                    }
                });
            }
            if (a2.has("need_fill_host_view")) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(a2) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.an
                    private final JSONObject b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((com.xunmeng.pinduoduo.social.common.media_browser.c.b) obj).i(this.b.optBoolean("need_fill_host_view"));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = a2;
                    }
                });
            }
        } catch (JSONException e) {
            PLog.e("PxqEasyModeMediaBrowserFragment", "initParam", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(final String str, com.xunmeng.pinduoduo.dialog.c cVar) {
        bp.a("PxqEasyModeMediaBrowserFragment", getActivity(), new bp.a(this, str) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.ao
            private final PxqEasyModeMediaBrowserFragment b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.social.common.util.bp.a
            public void a() {
                this.b.N(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
        cVar.dismiss();
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j = true;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).f(ai.b);
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(aj.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment
    public void p() {
        super.p();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getForwardProps()).h(ak.f21996a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fragment.al
            private final PxqEasyModeMediaBrowserFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.I((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.social.common.media_browser.fq.a
    public void a() {
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.social.common.media_browser.fq.a
    public void d() {
    }
}
