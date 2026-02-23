package com.xunmeng.pinduoduo.image_search.new_version.localFocus.video;

import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_search_common.g.n;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResponse;
import com.xunmeng.pinduoduo.image_search.h.q;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends com.xunmeng.pinduoduo.image_search.f.a {
    public i(String str, com.xunmeng.pinduoduo.upload_base.entity.a aVar, com.xunmeng.pinduoduo.image_search.e.a aVar2) {
        super(str, aVar, aVar2, true, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.i] */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    private String s(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        String str;
        String str2;
        String str3;
        ?? r5;
        if (this.f16430a instanceof com.xunmeng.pinduoduo.image_search.e.a) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073KG", "0");
            ((com.xunmeng.pinduoduo.image_search.e.a) this.f16430a).c(((com.xunmeng.pinduoduo.image_search.entity.i) aVar).o());
        }
        JSONObject jSONObject = new JSONObject();
        com.xunmeng.pinduoduo.image_search.entity.i iVar = (com.xunmeng.pinduoduo.image_search.entity.i) aVar;
        VideoSearchOutput a2 = iVar.a();
        if (a2.getUrls() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2.getUrls()) > 0) {
            str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(a2.getUrls(), 0);
        } else {
            str = com.pushsdk.a.d;
        }
        String e = com.xunmeng.pinduoduo.chat.api.foundation.f.e(a2.getUrls());
        String uuid = a2.getUuid();
        n.a i = n.b().f(com.xunmeng.pinduoduo.aj.b.i("/api/search-img/video/search", null)).i("url_list", e).i(BaseFragment.EXTRA_KEY_PUSH_URL, str);
        if (uuid != null) {
            str2 = uuid;
        } else {
            str2 = com.pushsdk.a.d;
        }
        n.a i2 = i.i("video_uuid", str2);
        if (com.xunmeng.pinduoduo.image_search.h.k.e()) {
            str3 = "video_uuid";
            i2.i("is_promotion_v2", "true");
        } else {
            str3 = "video_uuid";
        }
        List<byte[]> images = a2.getImages();
        if (images != null) {
            int i3 = 0;
            while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(images)) {
                i2.j("bytes_list", (byte[]) com.xunmeng.pinduoduo.aop_defensor.l.y(images, i3));
                i3++;
                images = images;
            }
        }
        if (aVar instanceof com.xunmeng.pinduoduo.image_search.entity.i) {
            try {
                String e2 = iVar.e();
                if (!TextUtils.isEmpty(e2)) {
                    i2.i("ext", e2);
                    jSONObject.put("ext", e2);
                }
                String h = iVar.h();
                if (!TextUtils.isEmpty(h)) {
                    i2.i("scene_id", h);
                    jSONObject.put("scene_id", h);
                }
                String w = iVar.w();
                if (!TextUtils.isEmpty(w)) {
                    jSONObject.put(Consts.PAGE_SOURCE, w);
                    i2.i(Consts.PAGE_SOURCE, w);
                }
                String y = iVar.y();
                if (!TextUtils.isEmpty(y)) {
                    jSONObject.put("search_met", y);
                    i2.i("search_met", y);
                }
                jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
                jSONObject.put("url_list", e);
                jSONObject.put(str3, uuid);
            } catch (Exception e3) {
                ThrowableExtension.printStackTrace(e3);
            }
        }
        String f = i2.n().f();
        PLog.logI("Pdd.SendVideoImageTaskV2", "UploadImageModel response " + f, "0");
        if (!TextUtils.isEmpty(f)) {
            try {
                r5 = aVar instanceof com.xunmeng.pinduoduo.image_search.entity.i;
            } catch (Exception e4) {
                e = e4;
                r5 = this;
            }
            try {
                if (r5 != 0) {
                    com.xunmeng.pinduoduo.image_search.entity.i iVar2 = (com.xunmeng.pinduoduo.image_search.entity.i) aVar;
                    ImageSearchResponse imageSearchResponse = (ImageSearchResponse) JSONFormatUtils.fromJson(f, ImageSearchResponse.class);
                    imageSearchResponse.setPreloadReqParams(jSONObject);
                    if (!imageSearchResponse.getItems().isEmpty() && !imageSearchResponse.getBoxes().isEmpty()) {
                        iVar2.v(imageSearchResponse);
                    } else {
                        PLog.logE("Pdd.SendVideoImageTaskV2", "response=" + f, "0");
                        if (q.d(imageSearchResponse.getErrorCode())) {
                            n(aVar, 8);
                            return "error response data ";
                        }
                        n(aVar, 6);
                        return "error response data ";
                    }
                }
                j.a().c(a2);
                o(aVar);
                return null;
            } catch (Exception e5) {
                e = e5;
                PLog.logE("Pdd.SendVideoImageTaskV2", Log.getStackTraceString(e), "0");
                r5.n(aVar, 6);
                return "Parse response Error";
            }
        }
        n(aVar, 7);
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073L3", "0");
        return "Upload Image Error";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.image_search.f.a, com.xunmeng.pinduoduo.av.a
    /* renamed from: k */
    public Object[] b(Object[] objArr) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kr", "0");
        Object[] objArr2 = new Object[1];
        if (com.xunmeng.pinduoduo.image_search.h.k.o() && z()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073KF", "0");
            return new Object[0];
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
        while (V.hasNext()) {
            String m = m((com.xunmeng.pinduoduo.upload_base.entity.a) V.next());
            if (!TextUtils.isEmpty(m)) {
                p(m);
            }
        }
        return objArr2;
    }

    @Override // com.xunmeng.pinduoduo.image_search.f.a
    protected String m(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        String s = s(aVar);
        if (this.i != null && this.c != null) {
            Logger.logI("Pdd.SendVideoImageTaskV2", "remove task id: " + this.c, "0");
            this.i.remove(this.c);
        }
        return s;
    }
}
