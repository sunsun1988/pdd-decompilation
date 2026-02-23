package com.xunmeng.pinduoduo.arch.vita.j;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.am;
import com.xunmeng.pinduoduo.arch.vita.database.uri.UriInfo;
import com.xunmeng.pinduoduo.arch.vita.g;
import com.xunmeng.pinduoduo.arch.vita.model.ScanCompInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.s;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements am {
    private final Map<String, List<UriInfo>> d = new ConcurrentHashMap();
    private final com.xunmeng.pinduoduo.arch.vita.g e;

    private List<UriInfo> f(ScanCompInfo scanCompInfo) {
        String str;
        long j;
        String str2;
        LinkedList linkedList = new LinkedList();
        if (scanCompInfo != null && scanCompInfo.componentId != null && scanCompInfo.schemas != null && !scanCompInfo.schemas.isEmpty() && scanCompInfo.dirName != null) {
            if (scanCompInfo.schemas.remove("http") && !scanCompInfo.schemas.contains("https")) {
                scanCompInfo.schemas.add("https");
            }
            String str3 = scanCompInfo.componentId;
            File file = new File(this.e.k(), scanCompInfo.dirName);
            Md5Checker a2 = s.a(new File(file, str3 + ".md5checker").getAbsolutePath());
            int i = 2;
            String str4 = com.pushsdk.a.d;
            if (a2 != null && a2.md5PackMap != null && !a2.md5PackMap.isEmpty()) {
                String str5 = str3 + ".manifest";
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(scanCompInfo.schemas);
                while (V.hasNext()) {
                    String str6 = (String) V.next();
                    for (Map.Entry<String, Md5Checker.Md5Pack> entry : a2.md5PackMap.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            Md5Checker.Md5Pack value = entry.getValue();
                            if (key != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(key, str5)) {
                                String str7 = str6 + "://" + key;
                                File file2 = new File(file, key);
                                if (file2.isFile()) {
                                    str = file2.getAbsolutePath();
                                } else {
                                    Object[] objArr = new Object[i];
                                    objArr[0] = scanCompInfo;
                                    objArr[1] = file2;
                                    Logger.logW(str4, "\u0005\u00072AJ\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                                    str = str4;
                                }
                                if (value != null) {
                                    j = value.length;
                                } else {
                                    j = 0;
                                }
                                long j2 = j;
                                if (value != null) {
                                    str2 = value.md5;
                                } else {
                                    str2 = null;
                                }
                                linkedList.add(new UriInfo(str7, str3, scanCompInfo.getVersion(), key, str, j2, str2));
                                str4 = str4;
                                str5 = str5;
                                str6 = str6;
                                str3 = str3;
                                file = file;
                                i = 2;
                            }
                        }
                    }
                }
                return linkedList;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072AA\u0005\u0007%s\u0005\u0007%s", "0", scanCompInfo, a2);
        }
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.am
    public com.xunmeng.pinduoduo.arch.vita.model.c a(String str) {
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.d, str);
        if (list != null && !list.isEmpty()) {
            UriInfo uriInfo = (UriInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            if (uriInfo != null && uriInfo.absolutePath != null) {
                if (!new File(uriInfo.absolutePath).isFile()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072Bu\u0005\u0007%s\u0005\u0007%s", "0", str, uriInfo.absolutePath);
                    return null;
                }
                return new com.xunmeng.pinduoduo.arch.vita.model.c(uriInfo, this.e.g(uriInfo.compId));
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Be\u0005\u0007%s", "0", str);
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bd\u0005\u0007%s\u0005\u0007%s", "0", str, this.d);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.am
    public com.xunmeng.pinduoduo.arch.vita.model.c b(String str, String str2) {
        File k;
        if (!this.e.b()) {
            return null;
        }
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            if (this.e.k() == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Bw", "0");
                return null;
            }
            String str3 = k.getAbsolutePath() + File.separator + str + File.separator + str2;
            File file = new File(str3);
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && file.isFile()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072BS\u0005\u0007%s\u0005\u0007%s", "0", str2, str3);
                return new com.xunmeng.pinduoduo.arch.vita.model.c(str3);
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072BT", "0");
            return null;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Bv", "0");
        return null;
    }

    public void c() {
        this.d.clear();
        List<ScanCompInfo> i = this.e.i();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i);
        while (V.hasNext()) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(f((ScanCompInfo) V.next()));
            while (V2.hasNext()) {
                UriInfo uriInfo = (UriInfo) V2.next();
                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.d, uriInfo.uri);
                if (list == null) {
                    list = new LinkedList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, uriInfo.uri, list);
                }
                list.add(uriInfo);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ad\u0005\u0007%s\u0005\u0007%s", "0", i, this.d);
    }

    public a(com.xunmeng.pinduoduo.arch.vita.g gVar) {
        this.e = gVar;
        gVar.j(new g.d(this) { // from class: com.xunmeng.pinduoduo.arch.vita.j.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.vita.g.d
            public void a() {
                this.b.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        c();
    }
}
