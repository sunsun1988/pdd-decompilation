package com.xunmeng.pinduoduo.image_search;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.image_search.h.o;
import com.xunmeng.pinduoduo.image_search.new_version.au;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i implements com.xunmeng.pinduoduo.image_search.c.a {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.image_search.c.c f16481a;
    private String y = com.pushsdk.a.d;
    public volatile boolean b = false;

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
        this.f16481a = null;
    }

    protected void j(Context context, String str, String str2, String str3, String str4) {
        k(context, str, str2, str3, str4, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, com.xunmeng.pinduoduo.image_search.entity.f r11) {
        /*
            r5 = this;
            com.aimi.android.common.entity.ForwardProps r0 = new com.aimi.android.common.entity.ForwardProps
            java.lang.String r1 = "sjs_search_img.html"
            r0.<init>(r1)
            java.lang.String r1 = "pdd_image_search_new_result"
            r0.setType(r1)
            com.xunmeng.pinduoduo.image_search.h.o r1 = com.xunmeng.pinduoduo.image_search.h.o.a()
            java.lang.String r1 = r1.c(r8)
            java.lang.String r2 = r5.y
            if (r2 == 0) goto L34
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L34
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.y
            r1.append(r2)
            java.lang.String r2 = "_"
            r1.append(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
        L34:
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r2 = "0"
            java.lang.String r3 = "Pdd.ImageCapturePresenter"
            if (r11 == 0) goto L62
            boolean r4 = r11.C()     // Catch: org.json.JSONException -> L9f
            if (r4 == 0) goto L62
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L9f
            r7.<init>()     // Catch: org.json.JSONException -> L9f
            java.lang.String r4 = "isEnableStorageApi true uploadId="
            r7.append(r4)     // Catch: org.json.JSONException -> L9f
            r7.append(r10)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = r7.toString()     // Catch: org.json.JSONException -> L9f
            com.xunmeng.core.log.Logger.logE(r3, r7, r2)     // Catch: org.json.JSONException -> L9f
            com.xunmeng.pinduoduo.image_search.h.l.a(r10, r11)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "pic_cache_id"
            r8.put(r7, r10)     // Catch: org.json.JSONException -> L9f
            goto L6e
        L62:
            java.lang.String r11 = ""
            java.lang.String r4 = "\u0005\u00073HW"
            com.xunmeng.core.log.Logger.logE(r11, r4, r2)     // Catch: org.json.JSONException -> L9f
            java.lang.String r11 = "file_path"
            r8.put(r11, r7)     // Catch: org.json.JSONException -> L9f
        L6e:
            java.lang.String r7 = "search_met"
            r8.put(r7, r1)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "image_upload_id"
            r8.put(r7, r10)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "source"
            r8.put(r7, r9)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "can_swipe_top_to_bottom"
            boolean r9 = com.xunmeng.pinduoduo.image_search.h.d.c()     // Catch: org.json.JSONException -> L9f
            r8.put(r7, r9)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "ext"
            java.lang.String r9 = r5.o()     // Catch: org.json.JSONException -> L9f
            r8.put(r7, r9)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "scene_id"
            java.lang.String r9 = r5.n()     // Catch: org.json.JSONException -> L9f
            r8.put(r7, r9)     // Catch: org.json.JSONException -> L9f
            java.lang.String r7 = "activity_style_"
            r9 = 2
            r8.put(r7, r9)     // Catch: org.json.JSONException -> L9f
            goto La3
        L9f:
            r7 = move-exception
            com.tencent.mars.xlog.PLog.e(r3, r7)
        La3:
            java.lang.String r7 = r8.toString()
            r0.setProps(r7)
            r7 = 0
            com.xunmeng.pinduoduo.router.e.a(r6, r0, r7)
            boolean r7 = r6 instanceof com.xunmeng.pinduoduo.base.activity.BaseActivity
            if (r7 == 0) goto Lb8
            com.xunmeng.pinduoduo.base.activity.BaseActivity r6 = (com.xunmeng.pinduoduo.base.activity.BaseActivity) r6
            r7 = 0
            r6.overridePendingTransition(r7, r7)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.i.k(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.xunmeng.pinduoduo.image_search.entity.f):void");
    }

    public String l() {
        com.xunmeng.pinduoduo.image_search.c.c cVar = this.f16481a;
        if (cVar != null) {
            return cVar.f();
        }
        return null;
    }

    public String m() {
        com.xunmeng.pinduoduo.image_search.c.c cVar = this.f16481a;
        if (cVar != null) {
            return cVar.g();
        }
        return null;
    }

    public String n() {
        com.xunmeng.pinduoduo.image_search.c.c cVar = this.f16481a;
        if (cVar != null) {
            return cVar.h();
        }
        return null;
    }

    public String o() {
        com.xunmeng.pinduoduo.image_search.c.c cVar = this.f16481a;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public void e() {
        com.xunmeng.pinduoduo.image_search.j.g.a().e();
    }

    public void f() {
        com.xunmeng.pinduoduo.image_search.j.g.a().b();
    }

    public void g() {
        com.xunmeng.pinduoduo.image_search.j.g.a().c();
    }

    public void h() {
        com.xunmeng.pinduoduo.image_search.j.g.a().d();
    }

    public void i(Context context, String str, String str2, String str3) {
        String str4 = StringUtil.get36UUID();
        String c = o.a().c(str2);
        String str5 = this.y;
        if (str5 != null && !str5.isEmpty()) {
            c = this.y + "_" + str2;
        }
        com.xunmeng.pinduoduo.image_search.controller.b.a().d(str4, str, null, l(), c, null, o(), n());
        j(context, str, str2, str3, str4);
    }

    public String p() {
        String m = m();
        if (!com.xunmeng.pinduoduo.image_search.h.d.x()) {
            return m;
        }
        if (TextUtils.isEmpty(m)) {
            return "camera_icon_real_time_rec";
        }
        return m + "_real_time_rec";
    }

    public String w(com.xunmeng.pinduoduo.image_search.entity.f fVar, String str, au auVar) {
        return com.xunmeng.pinduoduo.image_search.c.b.f(this, fVar, str, auVar);
    }

    public void c(View view) {
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: d */
    public void attachView(com.xunmeng.pinduoduo.image_search.c.c cVar) {
        this.f16481a = cVar;
    }

    public void q(String str) {
        this.y = str;
    }

    public void s(com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        com.xunmeng.pinduoduo.image_search.c.b.b(this, fVar);
    }

    public void u(boolean z) {
        com.xunmeng.pinduoduo.image_search.c.b.d(this, z);
    }

    public void t() {
        com.xunmeng.pinduoduo.image_search.c.b.c(this);
    }

    public void x() {
        com.xunmeng.pinduoduo.image_search.c.b.g(this);
    }

    public void r(Context context, com.xunmeng.pinduoduo.image_search.entity.f fVar, String str, String str2, String str3) {
        com.xunmeng.pinduoduo.image_search.c.b.a(this, context, fVar, str, str2, str3);
    }

    public void v(com.xunmeng.pinduoduo.image_search.entity.f fVar, au auVar) {
        com.xunmeng.pinduoduo.image_search.c.b.e(this, fVar, auVar);
    }
}
