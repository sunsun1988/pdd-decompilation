package com.xunmeng.pinduoduo.image_search.f;

import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.aimi.android.common.util.j;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.image_search.h.k;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.av.a {

    /* renamed from: a  reason: collision with root package name */
    protected com.xunmeng.pinduoduo.upload_base.interfaces.b f16430a;
    protected String c;
    protected List<com.xunmeng.pinduoduo.upload_base.entity.a> d;
    protected boolean e;
    protected boolean f;
    protected boolean h;
    protected Map<String, com.xunmeng.pinduoduo.av.a> i;
    private int[] s;

    public a(String str, com.xunmeng.pinduoduo.upload_base.entity.a aVar, com.xunmeng.pinduoduo.upload_base.interfaces.b bVar, boolean z, boolean z2, boolean z3) {
        super("SendMessageTaskV2");
        this.s = new int[4];
        this.c = str;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(aVar);
        this.f16430a = bVar;
        this.e = z;
        this.f = z2;
        this.h = z3;
        t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: k */
    public Object[] b(Object[] objArr) {
        String str;
        String l;
        if (this.h) {
            str = "Image upload request with progress";
        } else {
            str = "Image upload request without process";
        }
        Logger.logI("ImageSearch.SendMessageTaskV2", str, "0");
        Object[] objArr2 = new Object[1];
        if (k.o() && z()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073IK", "0");
            return objArr2;
        }
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.upload_base.entity.a aVar = (com.xunmeng.pinduoduo.upload_base.entity.a) V.next();
            if (this.e) {
                l = m(aVar);
            } else {
                l = l(aVar);
            }
            if (!TextUtils.isEmpty(l)) {
                p(l);
            }
        }
        return objArr2;
    }

    protected String l(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073IN", "0");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(com.xunmeng.pinduoduo.upload_base.entity.a aVar, int i) {
        com.xunmeng.pinduoduo.upload_base.interfaces.b bVar = this.f16430a;
        if (bVar != null) {
            bVar.an(aVar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        com.xunmeng.pinduoduo.upload_base.interfaces.b bVar = this.f16430a;
        if (bVar != null) {
            bVar.ao(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "upload_image_status", str);
        l.I(hashMap, "id", this.c);
        l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
        l.I(hashMap, "network_info", j.b(NewBaseApplication.getContext()));
        l.I(hashMap, "socket_is_connected", String.valueOf(com.xunmeng.pinduoduo.chat.api.b.a.c().d()));
        EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10021, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public File q(String str) {
        File file = new File(str);
        if (!g.b(file)) {
            try {
                StorageApi.a(file, "com.xunmeng.pinduoduo.image_search.f.a_1");
            } catch (IOException e) {
                Logger.e("ImageSearch.SendMessageTaskV2", e);
                p("create new image file error");
            }
        }
        return file;
    }

    private void t() {
        String configuration = Configuration.getInstance().getConfiguration("image.upload_config", "[1200,800,75,307200]");
        Logger.logI("ImageSearch.SendMessageTaskV2", "Image Configuration: " + configuration, "0");
        if (!TextUtils.isEmpty(configuration)) {
            try {
                List fromJson2List = JSONFormatUtils.fromJson2List(configuration, Integer.TYPE);
                for (int i = 0; i < fromJson2List.size() && i < 4; i++) {
                    this.s[i] = ((Integer) fromJson2List.get(i)).intValue();
                }
            } catch (Exception e) {
                Logger.e("ImageSearch.SendMessageTaskV2", e);
                this.s = new int[]{1200, 800, 75, 307200};
            }
        }
    }

    protected String m(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        return null;
    }

    public void r(Map<String, com.xunmeng.pinduoduo.av.a> map) {
        this.i = map;
    }
}
