package com.xunmeng.pinduoduo.image_search;

import android.app.Dialog;
import android.app.PddActivityThread;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.app_search_common.g.n;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResponse;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j implements com.xunmeng.pinduoduo.image_search.c.e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16482a;
    public com.xunmeng.pinduoduo.image_search.c.f b;
    public com.xunmeng.pinduoduo.image_search.c.d c;
    public String d;
    boolean e;
    private boolean o;

    private void p(Object obj, JSONObject jSONObject, CMTCallback<ImageSearchResponse> cMTCallback, ImageSearchBox imageSearchBox) {
        String str;
        String a2;
        String str2;
        if (com.android.efix.d.c(new Object[]{obj, jSONObject, cMTCallback, imageSearchBox}, this, f16482a, false, 8475).f1422a) {
            return;
        }
        if (jSONObject != null) {
            str = jSONObject.optString(Consts.PAGE_SOURCE);
        } else {
            str = null;
        }
        if (this.e) {
            a2 = com.xunmeng.pinduoduo.aj.b.i("/api/search-img/video/search", null);
        } else {
            com.xunmeng.pinduoduo.image_search.c.d dVar = this.c;
            if (dVar == null) {
                return;
            }
            a2 = dVar.a(str);
            if (NewAppConfig.c()) {
                a2 = a2 + "?pdduid=" + com.aimi.android.common.auth.b.g();
            }
        }
        if (a2.contains(ImString.get(R.string.app_image_search_upload_merge_api))) {
            n.a f = n.b().f(a2);
            f.m("INSTALL-TOKEN", DeviceUtil.getUUID(PddActivityThread.getApplication()));
            if (com.xunmeng.pinduoduo.image_search.h.k.e()) {
                f.i("is_promotion_v2", "true");
            }
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    if (opt != null) {
                        f.i(next, opt.toString());
                    }
                }
            }
            f.n().c(cMTCallback, true);
        } else if (a2.contains("/api/search-img/video/search")) {
            n.a f2 = n.b().f(a2);
            if (com.xunmeng.pinduoduo.image_search.h.k.e()) {
                f2.i("is_promotion_v2", "true");
            }
            if (jSONObject != null) {
                Iterator<String> keys2 = jSONObject.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    Object opt2 = jSONObject.opt(next2);
                    if (opt2 != null) {
                        f2.i(next2, opt2.toString());
                    }
                }
            }
            List<String> urls = com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.j.a().b().getUrls();
            String str3 = com.pushsdk.a.d;
            if (imageSearchBox != null && !TextUtils.isEmpty(imageSearchBox.getUrl())) {
                str2 = imageSearchBox.getUrl();
            } else if (urls != null && com.xunmeng.pinduoduo.aop_defensor.l.u(urls) != 0) {
                str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(urls, 0);
            } else {
                str2 = com.pushsdk.a.d;
            }
            if (str2 != null && !str2.isEmpty()) {
                f2.i(BaseFragment.EXTRA_KEY_PUSH_URL, str2);
            }
            PLog.logI("ImageSearchPresenter", "url=%s", "0", str2);
            String e = com.xunmeng.pinduoduo.chat.api.foundation.f.e(urls);
            f2.i("url_list", e);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JB\u0005\u0007%s", "0", e);
            String uuid = com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.j.a().b().getUuid();
            if (uuid != null) {
                str3 = uuid;
            }
            f2.i("video_uuid", str3);
            if (jSONObject != null) {
                try {
                    jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str2);
                    jSONObject.put("url_list", e);
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
            com.xunmeng.pinduoduo.image_search.c.f fVar = this.b;
            if (fVar != null) {
                fVar.q(str2);
            }
            f2.n().c(cMTCallback, true);
        } else {
            HttpCall.get().method("POST").tag(obj).url(a2).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(cMTCallback).build().execute();
        }
    }

    private CMTCallback<ImageSearchResponse> q(final com.xunmeng.pinduoduo.image_search.entity.j jVar, final JSONObject jSONObject) {
        final boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jVar, jSONObject}, this, f16482a, false, 8476);
        if (c.f1422a) {
            return (CMTCallback) c.b;
        }
        if (jVar.p() == 1) {
            z = true;
        }
        return new CMTCallback<ImageSearchResponse>() { // from class: com.xunmeng.pinduoduo.image_search.j.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16484a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i, ImageSearchResponse imageSearchResponse) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), imageSearchResponse}, this, f16484a, false, 8467).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.image_search.c.d dVar = j.this.c;
                if (dVar != null) {
                    if (!dVar.e(jVar.z())) {
                        return;
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        dVar.b(jSONObject2.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
                    }
                    if (imageSearchResponse != null) {
                        if (j.this.b != null && j.this.b.r(imageSearchResponse.getForwardResponse())) {
                            return;
                        }
                        if (j.this.b != null && j.this.b.h(imageSearchResponse.getLandingPage())) {
                            return;
                        }
                    }
                    dVar.f(false);
                    if (imageSearchResponse != null && imageSearchResponse.isSuccessful() && !imageSearchResponse.getBoxes().isEmpty()) {
                        com.xunmeng.pinduoduo.image_search.h.k.s();
                        com.xunmeng.pinduoduo.image_search.entity.g q = dVar.q(jVar.d());
                        if (!jVar.x()) {
                            if (com.xunmeng.pinduoduo.image_search.h.k.e()) {
                                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(imageSearchResponse.getPromotionList());
                                while (V.hasNext()) {
                                    com.xunmeng.pinduoduo.image_search.entity.g gVar = (com.xunmeng.pinduoduo.image_search.entity.g) V.next();
                                    gVar.setTemporarySelected(gVar.isSelected());
                                }
                            } else if (q != null && q.isSelected()) {
                                imageSearchResponse.changePromotionSelectedState(q);
                            }
                        }
                        dVar.g(imageSearchResponse.getBoxes());
                        com.xunmeng.pinduoduo.image_search.j.j m = jVar.m();
                        if (m != null) {
                            m.h(imageSearchResponse, jVar.h(), jVar.q(), j.this.c.h());
                        } else {
                            dVar.i(imageSearchResponse, z);
                        }
                        dVar.j(imageSearchResponse.getImageCategoryInfo());
                    }
                }
                if (imageSearchResponse != null && !imageSearchResponse.getBoxes().isEmpty()) {
                    j.this.d = imageSearchResponse.getExt();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ir\u0005\u0007%s", "0", j.this.d);
                    if (j.this.b != null) {
                        j.this.b.d(i, imageSearchResponse, jVar, jSONObject);
                    }
                    if (dVar != null) {
                        dVar.k(jVar);
                    }
                } else if (j.this.b != null) {
                    PLog.logE("ImageSearchPresenter", "bindView.showErrorAndAction, response :" + imageSearchResponse, "0");
                    j.this.b.g(jVar.f(), imageSearchResponse, jSONObject, jVar);
                    com.xunmeng.pinduoduo.app_search_common.g.c.a(com.xunmeng.pinduoduo.image_search.h.f.d, "数据不合法");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f16484a, false, 8471).f1422a) {
                    return;
                }
                super.onEndCall();
                if (j.this.c != null) {
                    j.this.c.k(jVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f16484a, false, 8470).f1422a && j.this.b != null) {
                    j.this.b.f(jVar, exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16484a, false, 8468).f1422a && j.this.b != null) {
                    j.this.b.e(i, httpError, jVar);
                }
            }
        };
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
        this.b = null;
        this.c = null;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public void i(Context context, byte[] bArr, String str, ImageView imageView) {
        if (com.android.efix.d.c(new Object[]{context, bArr, str, imageView}, this, f16482a, false, 8469).f1422a || context == null) {
            return;
        }
        GlideUtils.Builder signature = GlideUtils.with(context).load(bArr).signature(str);
        Object tag = imageView.getTag(R.id.pdd_res_0x7f090238);
        if (tag instanceof m) {
            signature.listener((m) tag);
        }
        signature.diskCache(DiskCacheStrategy.NONE).asBitmap().into(imageView);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public void j(Context context, String str, ImageView imageView, int i) {
        if (!com.android.efix.d.c(new Object[]{context, str, imageView, new Integer(i)}, this, f16482a, false, 8472).f1422a && str != null && com.xunmeng.pinduoduo.sensitive_api.c.l(str)) {
            if (i != 0) {
                if (i == 1) {
                    com.xunmeng.pinduoduo.image_search.j.a.a().k(context, str, imageView);
                    return;
                }
                return;
            }
            Object tag = imageView.getTag(R.id.pdd_res_0x7f090238);
            GlideUtils.Builder dontAnimate = GlideUtils.with(context).load(str).asBitmap().atMost().diskCacheStrategy(DiskCacheStrategy.NONE).dontAnimate();
            if (tag instanceof m) {
                dontAnimate.listener((m) tag);
            }
            dontAnimate.into(imageView);
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public void k(Context context, String str, ImageView imageView, GlideUtils.ImageCDNParams imageCDNParams) {
        if (com.android.efix.d.c(new Object[]{context, str, imageView, imageCDNParams}, this, f16482a, false, 8473).f1422a || context == null) {
            return;
        }
        PLog.logE("ImageSearchPresenter", "loadSearchedImage=" + str, "0");
        Object tag = imageView.getTag(R.id.pdd_res_0x7f090238);
        com.bumptech.glide.a<String, Bitmap> O = Glide.with(context).m(str).z().U(DiskCacheStrategy.NONE).a().O();
        if (tag instanceof m) {
            O.J((m) tag);
        }
        O.B(imageView);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public void l(Object obj, com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        JSONObject jSONObject;
        ImageSearchBox imageSearchBox;
        com.xunmeng.pinduoduo.image_search.j.j m;
        long j;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{obj, jVar}, this, f16482a, false, 8474).f1422a) {
            return;
        }
        final ImageSearchResponse D = jVar.D();
        if (D != null) {
            jSONObject = D.getPreloadReqParams();
        } else {
            jSONObject = new JSONObject();
        }
        final CMTCallback<ImageSearchResponse> q = q(jVar, jSONObject);
        com.xunmeng.pinduoduo.image_search.c.d dVar = this.c;
        JSONObject jSONObject2 = null;
        if (dVar != null) {
            imageSearchBox = dVar.d();
        } else {
            imageSearchBox = null;
        }
        if (D != null) {
            String ext = D.getExt();
            this.d = ext;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Iu\u0005\u0007%s", "0", ext);
            com.xunmeng.pinduoduo.image_search.c.f fVar = this.b;
            if (fVar != null) {
                z = fVar.o();
            } else {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073Iw", "0");
            }
            PLog.logE("ImageSearchPresenter", "isInitViews=" + z, "0");
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                q.onResponseSuccess(CommandConfig.VIDEO_DUMP, D);
                return;
            }
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Search);
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.image_search.j.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16483a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f16483a, false, 8456).f1422a) {
                        return;
                    }
                    q.onResponseSuccess(CommandConfig.VIDEO_DUMP, D);
                }
            };
            if (z) {
                j = 0;
            } else {
                j = 100;
            }
            mainHandler.postDelayed("ImageSearchPresenter#requestImageSearch", runnable, j);
            return;
        }
        try {
            if (!this.e) {
                String b = jVar.b();
                if (!TextUtils.isEmpty(b)) {
                    jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, b);
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073J1", "0");
                }
                String F = jVar.F();
                if (!TextUtils.isEmpty(F)) {
                    jSONObject.put("ext", F);
                }
            }
            String v = jVar.v();
            if (!TextUtils.isEmpty(v)) {
                jSONObject.put("flip", v);
            }
            String u = jVar.u();
            if (!TextUtils.isEmpty(u)) {
                jSONObject.put("sort", u);
            }
            com.xunmeng.pinduoduo.image_search.c.f fVar2 = this.b;
            if (fVar2 != null) {
                String l = fVar2.l();
                if (!TextUtils.isEmpty(l)) {
                    jSONObject.put("search_met", l);
                }
                String k = this.b.k();
                if (!TextUtils.isEmpty(k)) {
                    jSONObject.put(Consts.PAGE_SOURCE, k);
                }
                String m2 = this.b.m();
                if (!TextUtils.isEmpty(m2)) {
                    jSONObject.put("goods_id", m2);
                }
                if (this.b.n()) {
                    jSONObject.put("need_goods_info", this.b.n());
                }
                String F2 = jVar.F();
                if (!TextUtils.isEmpty(F2)) {
                    jSONObject.put("ext", F2);
                }
            }
            if (imageSearchBox != null) {
                jSONObject2 = imageSearchBox.getParams();
                jSONObject.put("b_box", jSONObject2);
            } else if (jVar.B() != null) {
                jSONObject2 = jVar.B().getParams();
                jSONObject.put("b_box", jSONObject2);
                jSONObject.put("is_from_focus", true);
            }
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject.put("ext", this.d);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073J4\u0005\u0007%s", "0", this.d);
            }
            String G = jVar.G();
            if (!TextUtils.isEmpty(G)) {
                jSONObject.put("scene_id", G);
            }
            if (this.o && jSONObject2 != null) {
                jSONObject2.put("is_user_defined_loc", true);
            }
            if ((jVar.h() || com.xunmeng.pinduoduo.image_search.h.k.e()) && (m = jVar.m()) != null) {
                m.u(jSONObject);
            }
        } catch (JSONException e) {
            PLog.e("ImageSearchPresenter", e);
        }
        p(obj, jSONObject, q, imageSearchBox);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public Dialog m(Context context, String str, View.OnClickListener onClickListener, boolean z) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, str, onClickListener, new Byte(z ? (byte) 1 : (byte) 0)}, this, f16482a, false, 8477);
        if (c.f1422a) {
            return (Dialog) c.b;
        }
        if (context != null && this.b != null) {
            AlertDialogHelper.Builder canceledOnTouchOutside = AlertDialogHelper.build(context).title(str).cancelable(false).canceledOnTouchOutside(false);
            if (z) {
                i = R.string.app_image_search_failure_try_again;
            } else {
                i = R.string.app_image_search_search_dialog_confirm;
            }
            AlertDialogHelper.Builder showCloseBtn = canceledOnTouchOutside.confirm(ImString.get(i)).onConfirm(onClickListener).showCloseBtn(true);
            if (z) {
                showCloseBtn.cancel().onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.k

                    /* renamed from: a  reason: collision with root package name */
                    private final j f16498a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16498a.n(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16498a = this;
                    }
                });
            }
            StandardDialog create = showCloseBtn.create();
            create.show();
            PLog.logE("ImageSearchPresenter", "showFailureAlertDialog: " + str, "0");
            EventTrackSafetyUtils.with(context).pageElSn(294214).append("type", str).impr().track();
            return create;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        com.xunmeng.pinduoduo.image_search.c.f fVar = this.b;
        if (fVar != null) {
            fVar.j();
        }
    }

    public j() {
        this.o = false;
    }

    public j(boolean z) {
        this.o = false;
        this.o = z;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: f */
    public void attachView(com.xunmeng.pinduoduo.image_search.c.f fVar) {
        this.b = fVar;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public void g(boolean z) {
        this.e = z;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.e
    public void h(com.xunmeng.pinduoduo.image_search.c.d dVar) {
        this.c = dVar;
    }
}
