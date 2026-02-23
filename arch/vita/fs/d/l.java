package com.xunmeng.pinduoduo.arch.vita.fs.d;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.ak;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.s;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l implements j {
    protected final LocalComponentInfo p;
    protected Md5Checker q;
    private final List<String> t = Collections.synchronizedList(new ArrayList());
    private final ak o = com.xunmeng.pinduoduo.arch.vita.b.a.j();

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File f(String str) {
        return v(str, true);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File g(String str) {
        return v(str, false);
    }

    private void u() {
        File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(c()), this.p.dirName);
        this.q = s.a(new File(file, this.p.uniqueName + ".md5checker").getAbsolutePath());
    }

    private File v(String str, boolean z) {
        String str2;
        while (str.startsWith("/")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        if (!str.startsWith("../") && !str.contains("/../") && !str.isEmpty()) {
            if (z) {
                str2 = this.p.getAbsFilesDir();
            } else {
                str2 = null;
            }
            File file = new File(r(), str);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072xZ\u0005\u0007%s\u0005\u0007%s", "0", c(), str);
                if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str2)) {
                    return null;
                }
                file = new File(str2, str);
                if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072yk\u0005\u0007%s\u0005\u0007%s", "0", c(), str);
                    return null;
                }
            }
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(file.getAbsolutePath(), r().getAbsolutePath())) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072yl\u0005\u0007%s", "0", c(), str);
                return null;
            } else if (com.xunmeng.pinduoduo.vita.patch.b.d.a(file.getAbsolutePath(), str2)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072yl\u0005\u0007%s", "0", c(), str);
                return null;
            } else if (file.isFile()) {
                if (!d().contains(str)) {
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().f("readNonExistFile", c());
                    return null;
                }
                return file;
            } else if (!file.isDirectory()) {
                return null;
            } else {
                return file;
            }
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "path", str);
        com.xunmeng.pinduoduo.arch.vita.b.a.e().d("invalidPath", c(), hashMap);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String a() {
        return this.p.version;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String b() {
        if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(this.p.privateProperties)) {
            try {
                String optString = new JSONObject(this.p.privateProperties).optString("virtualVersion");
                if (com.xunmeng.pinduoduo.vita.patch.b.d.b(optString)) {
                    return null;
                }
                return optString;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String c() {
        return this.p.uniqueName;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public List<String> d() {
        if (!this.t.isEmpty()) {
            return new ArrayList(this.t);
        }
        Md5Checker md5Checker = this.q;
        if (md5Checker != null && md5Checker.md5PackMap != null) {
            ArrayList arrayList = new ArrayList(this.q.md5PackMap.keySet());
            arrayList.remove(c() + ".manifest");
            this.t.addAll(arrayList);
            return arrayList;
        }
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean h() {
        return !com.xunmeng.pinduoduo.vita.patch.b.d.b(this.p.getAbsFilesDir());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.j
    public String m() {
        return this.p.dirName;
    }

    public File r() {
        return new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(c()), m());
    }

    public File s() {
        if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(this.p.getAbsFilesDir())) {
            return new File(this.p.getAbsFilesDir());
        }
        if (!this.o.c(c())) {
            return r();
        }
        com.xunmeng.pinduoduo.arch.vita.d b = this.o.b(c());
        if (b == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xp\u0005\u0007%s", "0", c());
            com.xunmeng.pinduoduo.arch.vita.b.a.e().f("fileSeparate", c());
            return r();
        }
        String b2 = b.b(c(), a());
        if (b2 == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xJ\u0005\u0007%s", "0", c());
            com.xunmeng.pinduoduo.arch.vita.b.a.e().f("fileSeparate", c());
            return r();
        }
        File file = new File(b2);
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && file.isDirectory()) {
            return file;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072xK\u0005\u0007%s", "0", c());
        com.xunmeng.pinduoduo.arch.vita.b.a.e().f("fileSeparate", c());
        return r();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.j
    public long w_() {
        Md5Checker md5Checker = this.q;
        long j = 0;
        if (md5Checker != null && md5Checker.md5PackMap != null) {
            for (Md5Checker.Md5Pack md5Pack : this.q.md5PackMap.values()) {
                j += md5Pack.length;
            }
        }
        return j;
    }

    public l(LocalComponentInfo localComponentInfo) {
        this.p = localComponentInfo;
        u();
    }

    public l(LocalComponentInfo localComponentInfo, Md5Checker md5Checker) {
        this.p = localComponentInfo;
        this.q = md5Checker;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public InputStream e(String str) {
        File f = f(str);
        if (f != null && !f.isDirectory()) {
            try {
                return new FileInputStream(f);
            } catch (FileNotFoundException e) {
                com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File i() {
        return s();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean x_() {
        return b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean j() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public void k() {
    }
}
