package com.xunmeng.pinduoduo.arch.vita.fs.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.utils.s;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i implements a {
    private final File m;
    private final String n;
    private final String o;
    private final long p;
    private boolean q = false;
    private final List<String> r = new ArrayList();
    private final Md5Checker s;

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public void k() {
        this.q = true;
    }

    public i(String str, String str2, long j, File file) {
        this.m = file;
        this.n = str;
        this.o = str2;
        this.p = j;
        this.s = s.a(new File(file, str + ".md5checker").getAbsolutePath());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String a() {
        if (j()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new RuntimeException("can not invoke getVersion() after released"));
            return "0.0.0";
        }
        return this.o;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String b() {
        if (j()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new RuntimeException("can not invoke getSoVirtualVersion() after released"));
            return null;
        }
        return "0";
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public List<String> d() {
        if (j()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new RuntimeException("can not invoke listFiles() after released"));
            return new ArrayList();
        } else if (!this.r.isEmpty()) {
            return new ArrayList(this.r);
        } else {
            Md5Checker md5Checker = this.s;
            if (md5Checker != null && md5Checker.md5PackMap != null) {
                ArrayList arrayList = new ArrayList(this.s.md5PackMap.keySet());
                arrayList.remove(c() + ".manifest");
                this.r.addAll(arrayList);
                return this.r;
            }
            return new ArrayList();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public InputStream e(String str) {
        if (j()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new RuntimeException("can not invoke getInputStream() after released"));
            return null;
        }
        File f = f(str);
        if (f == null || f.isDirectory()) {
            return null;
        }
        try {
            return new FileInputStream(f);
        } catch (FileNotFoundException e) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File f(String str) {
        if (j()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new RuntimeException("can not invoke getFile() after released"));
            return null;
        }
        if (str.startsWith("/")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        if (!str.contains("..") && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, ".") && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, "./") && !str.startsWith("/") && !str.isEmpty()) {
            File file = new File(this.m, str);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072xb\u0005\u0007%s\u0005\u0007%s", "0", c(), str);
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
    public File g(String str) {
        return f(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public File i() {
        if (j()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new RuntimeException("can not invoke getRootDir() after released"));
            return null;
        }
        return this.m;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public String c() {
        return this.n;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean h() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean j() {
        return this.q;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.a
    public boolean x_() {
        return true;
    }
}
