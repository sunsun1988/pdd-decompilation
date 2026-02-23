package com.xunmeng.pinduoduo.social.common.ugc;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.a.c;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static List<UgcOutBean> a() {
        try {
            ArrayList arrayList = new ArrayList();
            com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_timeline").f();
            String string = f.getString("ugc_out_ids" + com.aimi.android.common.auth.b.N(), null);
            if (TextUtils.isEmpty(string)) {
                return arrayList;
            }
            List<UgcOutBean> fromJson2List = JSONFormatUtils.fromJson2List(string, UgcOutBean.class);
            if (!fromJson2List.isEmpty()) {
                long timeout = c().getTimeout();
                long longValue = TimeStamp.getRealLocalTime().longValue();
                Iterator<UgcOutBean> it = fromJson2List.iterator();
                while (it.hasNext()) {
                    UgcOutBean next = it.next();
                    if (next == null || longValue - next.getTime() > timeout) {
                        it.remove();
                    }
                }
            }
            b(fromJson2List);
            return fromJson2List;
        } catch (Exception unused) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750b", "0");
            return new ArrayList();
        }
    }

    public static void b(final List<UgcOutBean> list) {
        b.C0342b.a(new c(list) { // from class: com.xunmeng.pinduoduo.social.common.ugc.b
            private final List b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                a.d(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
            }
        }).c("Timeline.UgcUtil");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(List list) {
        if (list == null) {
            return;
        }
        String json = JSONFormatUtils.toJson(list);
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_timeline").f();
        f.putString("ugc_out_ids" + com.aimi.android.common.auth.b.N(), json);
    }

    public static UgcConfig c() {
        String configuration = Configuration.getInstance().getConfiguration("timeline.ugc_config", com.pushsdk.a.d);
        PLog.logI("Timeline.UgcUtil", "getUgcConfig: " + configuration, "0");
        UgcConfig ugcConfig = (UgcConfig) JSONFormatUtils.fromJson(configuration, UgcConfig.class);
        if (ugcConfig == null) {
            return new UgcConfig(86400000L);
        }
        return ugcConfig;
    }
}
