package com.xunmeng.pinduoduo.image_search.api.a;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.image_search.api.entity.JumpProps;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static JumpProps a() {
        return new JumpProps();
    }

    public static void c(Activity activity, Map<String, String> map, String str) {
        if (activity == null) {
            return;
        }
        ForwardProps forwardProps = new ForwardProps("search_image_capture.html");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Consts.PAGE_SOURCE, str);
            if (!NewAppConfig.e()) {
                jSONObject.put("activity_style_", 2);
            }
        } catch (JSONException e) {
            Logger.e("ImageSearchJumpUtils", e);
        }
        forwardProps.setProps(jSONObject.toString());
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_auto_scan_switch_5480", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Iv", "0");
            forwardProps.setType("pdd_auto_image_search_page");
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_auto_scan_switch_8x_5810", true) && e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073J2", "0");
            forwardProps.setType("pdd_auto_image_search_page");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073J3", "0");
            forwardProps.setType("pdd_image_search_capture");
        }
        com.xunmeng.pinduoduo.router.e.a(activity, forwardProps, map);
    }

    private static boolean e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088 A[Catch: JSONException -> 0x0098, TryCatch #0 {JSONException -> 0x0098, blocks: (B:20:0x0056, B:22:0x005c, B:24:0x0067, B:26:0x0088, B:27:0x0091, B:23:0x0062), top: B:36:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(android.content.Context r9, java.nio.ByteBuffer r10, final com.xunmeng.pinduoduo.image_search.api.entity.JumpProps r11) {
        /*
            com.xunmeng.pinduoduo.apollo.a r0 = com.xunmeng.pinduoduo.apollo.a.l()
            java.lang.String r1 = "app_image_search_result_pr_return_url_5770"
            r2 = 1
            boolean r0 = r0.s(r1, r2)
            java.lang.String r1 = "sjs_search_img.html"
            if (r0 == 0) goto L27
            java.lang.String r0 = r11.getPrUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "?pr_return_url="
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = r11.getPrUrl()
            java.lang.String r1 = r0.concat(r1)
        L27:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r3 = r11.getSaveFilePath()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L3d
            java.lang.String r3 = com.xunmeng.pinduoduo.image_search.api.a.b.a()
            r11.setSaveFilePath(r3)
        L3d:
            java.lang.String r4 = com.xunmeng.pinduoduo.basekit.util.StringUtil.get36UUID()
            if (r10 == 0) goto L51
            int r5 = r11.getImageWidth()
            if (r5 <= 0) goto L51
            int r5 = r11.getImageHeight()
            if (r5 <= 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            java.lang.String r6 = "ImageSearchJumpUtils"
            if (r5 == 0) goto L62
            boolean r7 = com.xunmeng.pinduoduo.image_search.api.a.b.b(r3)     // Catch: org.json.JSONException -> L98
            if (r7 == 0) goto L62
            java.lang.String r3 = "pic_cache_id"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L98
            goto L67
        L62:
            java.lang.String r7 = "file_path"
            r0.put(r7, r3)     // Catch: org.json.JSONException -> L98
        L67:
            java.lang.String r3 = "search_met"
            java.lang.String r7 = r11.getSearchMet()     // Catch: org.json.JSONException -> L98
            r0.put(r3, r7)     // Catch: org.json.JSONException -> L98
            java.lang.String r3 = "source"
            java.lang.String r7 = r11.getSource()     // Catch: org.json.JSONException -> L98
            r0.put(r3, r7)     // Catch: org.json.JSONException -> L98
            java.lang.String r3 = "image_upload_id"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L98
            java.lang.String r3 = r11.getGoodsId()     // Catch: org.json.JSONException -> L98
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: org.json.JSONException -> L98
            if (r3 != 0) goto L91
            java.lang.String r3 = "goods_id"
            java.lang.String r7 = r11.getGoodsId()     // Catch: org.json.JSONException -> L98
            r0.put(r3, r7)     // Catch: org.json.JSONException -> L98
        L91:
            java.lang.String r3 = "activity_style_"
            r7 = 2
            r0.put(r3, r7)     // Catch: org.json.JSONException -> L98
            goto L9c
        L98:
            r3 = move-exception
            com.xunmeng.core.log.Logger.e(r6, r3)
        L9c:
            java.lang.String r3 = "ImageSearchUploadService"
            com.xunmeng.router.IRouter r3 = com.xunmeng.router.Router.build(r3)
            java.lang.Class<com.xunmeng.pinduoduo.image_search.api.services.ISearchImageUploadService> r7 = com.xunmeng.pinduoduo.image_search.api.services.ISearchImageUploadService.class
            java.lang.Object r3 = r3.getModuleService(r7)
            com.xunmeng.pinduoduo.image_search.api.services.ISearchImageUploadService r3 = (com.xunmeng.pinduoduo.image_search.api.services.ISearchImageUploadService) r3
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            r7.<init>(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r8 = "url="
            r9.append(r8)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            java.lang.String r8 = "0"
            com.tencent.mars.xlog.PLog.logI(r6, r9, r8)
            com.xunmeng.pinduoduo.image_search.api.a.d r9 = new com.xunmeng.pinduoduo.image_search.api.a.d
            r9.<init>(r7, r1, r0, r11)
            if (r5 == 0) goto Ld0
            r3.uploadImage(r4, r10, r11, r9)
            goto Ld6
        Ld0:
            r3.uploadImage(r4, r11)
            r9.run()
        Ld6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.api.a.c.b(android.content.Context, java.nio.ByteBuffer, com.xunmeng.pinduoduo.image_search.api.entity.JumpProps):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(WeakReference weakReference, String str, JSONObject jSONObject, JumpProps jumpProps) {
        Context context = (Context) weakReference.get();
        if (context == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073JC", "0");
            return;
        }
        RouterService.getInstance().builder(context, str).s(jSONObject).C(0, 0).r();
        if (!jumpProps.isShowTransition() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }
}
