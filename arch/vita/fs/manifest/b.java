package com.xunmeng.pinduoduo.arch.vita.fs.manifest;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private final Map<com.xunmeng.pinduoduo.arch.vita.a.a, a> b = new HashMap();

    public a a(String str) {
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str);
        if (d == null) {
            return null;
        }
        com.xunmeng.pinduoduo.arch.vita.a.a aVar = new com.xunmeng.pinduoduo.arch.vita.a.a(d.uniqueName, d.version);
        a aVar2 = (a) l.h(this.b, aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str), d.dirName);
            a aVar3 = new a(d.uniqueName, d.version, ManifestReader.a(new File(file, d.uniqueName + ".manifest"), d.uniqueName, d.version));
            try {
                this.b.put(aVar, aVar3);
                return aVar3;
            } catch (Exception e) {
                e = e;
                aVar2 = aVar3;
                com.xunmeng.pinduoduo.arch.vita.b.a.e().b("readManifest", str, e);
                return aVar2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
