package com.xunmeng.pinduoduo.app_subjects.d;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.h;
import com.bumptech.glide.request.target.Target;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.entity.SkinConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private ICommonCallBack<com.xunmeng.pinduoduo.app_subjects.entity.c> d;
    private com.xunmeng.pinduoduo.app_subjects.entity.c f;
    private final List<com.xunmeng.pinduoduo.app_subjects.entity.a> e = new ArrayList();
    private boolean g = false;

    public void b() {
        this.g = true;
        ICommonCallBack<com.xunmeng.pinduoduo.app_subjects.entity.c> iCommonCallBack = this.d;
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, this.f);
        }
    }

    private void h(final com.xunmeng.pinduoduo.app_subjects.entity.a aVar) {
        if (aVar == null) {
            return;
        }
        GlideUtils.with(NewBaseApplication.getContext()).load(aVar.f7915a).diskCacheStrategy(DiskCacheStrategy.SOURCE).override(ScreenUtil.dip2px(aVar.b), ScreenUtil.dip2px(aVar.c)).transform(new h(NewBaseApplication.getContext())).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_subjects.d.e.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                PLog.logE("PddHome.TabImageDownloader", "tab icon " + aVar.f7915a + " load failed", "0");
                e.this.b();
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                e.this.c(aVar);
                return false;
            }
        }).preload();
    }

    private List<com.xunmeng.pinduoduo.app_subjects.entity.a> i(SkinConfig skinConfig, List<com.xunmeng.pinduoduo.app_subjects.entity.b> list) {
        ArrayList arrayList = new ArrayList(5);
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_subjects.entity.b bVar = (com.xunmeng.pinduoduo.app_subjects.entity.b) V.next();
            if (bVar != null) {
                JsonObject selectedTabSkinInfo = SkinConfig.getSelectedTabSkinInfo(skinConfig, bVar.f7916a);
                String j = com.xunmeng.pinduoduo.basekit.util.l.j(selectedTabSkinInfo, PayChannel.IconContentVO.TYPE_ICON);
                if (selectedTabSkinInfo != null && !TextUtils.isEmpty(j)) {
                    arrayList.add(new com.xunmeng.pinduoduo.app_subjects.entity.a(j, bVar.f, bVar.e));
                }
            }
        }
        return arrayList;
    }

    public void c(com.xunmeng.pinduoduo.app_subjects.entity.a aVar) {
        if (this.g) {
            return;
        }
        this.e.remove(aVar);
        if (l.u(this.e) == 0 && this.d != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hQ", "0");
            this.d.invoke(0, this.f);
        }
    }

    public void a(com.xunmeng.pinduoduo.app_subjects.entity.c cVar, ICommonCallBack<com.xunmeng.pinduoduo.app_subjects.entity.c> iCommonCallBack) {
        List<com.xunmeng.pinduoduo.app_subjects.entity.b> h = cVar.h();
        if (h != null && l.u(h) != 0) {
            this.f = cVar;
            this.d = iCommonCallBack;
            this.e.clear();
            this.g = false;
            JSONObject jSONObject = cVar.f;
            Iterator V = l.V(h);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_subjects.entity.b bVar = (com.xunmeng.pinduoduo.app_subjects.entity.b) V.next();
                if (bVar != null) {
                    String str = bVar.c;
                    String str2 = bVar.d;
                    if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
                        this.e.add(new com.xunmeng.pinduoduo.app_subjects.entity.a(str, bVar.f, bVar.e));
                    }
                    if (!TextUtils.isEmpty(str2) && str2.startsWith("http")) {
                        this.e.add(new com.xunmeng.pinduoduo.app_subjects.entity.a(str2, bVar.f, bVar.e));
                    }
                    if (jSONObject != null) {
                        List<com.xunmeng.pinduoduo.app_subjects.entity.a> i = i((SkinConfig) JSONFormatUtils.fromJson(jSONObject.optJSONObject(bVar.f7916a + com.pushsdk.a.d), SkinConfig.class), h);
                        if (!i.isEmpty()) {
                            this.e.addAll(i);
                        }
                    }
                }
            }
            if (l.u(this.e) == 0 && this.d != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072hK", "0");
                this.d.invoke(0, cVar);
                return;
            }
            Iterator V2 = l.V(new ArrayList(this.e));
            while (V2.hasNext()) {
                h((com.xunmeng.pinduoduo.app_subjects.entity.a) V2.next());
            }
            return;
        }
        iCommonCallBack.invoke(60000, cVar);
    }
}
