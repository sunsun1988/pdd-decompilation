package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i implements com.xunmeng.pinduoduo.sensitive_api.storage.c {
    private final File i;

    public i(String str) {
        this(new File(com.xunmeng.pinduoduo.sensitive_api.l.b(str)));
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public String a() {
        return this.i.getName();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public com.xunmeng.pinduoduo.sensitive_api.storage.i[] b() {
        File[] listFiles = this.i.listFiles();
        if (listFiles == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sensitive_api.storage.i[] iVarArr = new com.xunmeng.pinduoduo.sensitive_api.storage.i[listFiles.length];
        for (int i = 0; i < listFiles.length; i++) {
            iVarArr[i] = new com.xunmeng.pinduoduo.sensitive_api.storage.i(new i(listFiles[i]));
        }
        return iVarArr;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public com.xunmeng.pinduoduo.sensitive_api.storage.i c() {
        File parentFile = this.i.getParentFile();
        if (parentFile == null) {
            return null;
        }
        return new com.xunmeng.pinduoduo.sensitive_api.storage.i(new i(parentFile));
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public boolean d() {
        return this.i.isDirectory();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public long e() {
        return this.i.length();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public String f(File file, boolean z) {
        return com.xunmeng.pinduoduo.sensitive_api.c.w(this.i.getPath(), file, z);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public long g() {
        return this.i.lastModified();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.c
    public String h() {
        return MD5Utils.digest(this.i.getPath());
    }

    public i(File file) {
        this.i = file;
    }
}
