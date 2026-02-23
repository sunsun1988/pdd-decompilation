package com.xunmeng.pinduoduo.arch.config.c;

import com.xunmeng.pinduoduo.arch.config.newstartup.d;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements b {
    private static volatile a j;
    private final b i = new com.xunmeng.pinduoduo.arch.config.newstartup.a();

    public static a a() {
        if (j == null) {
            synchronized (a.class) {
                if (j == null) {
                    j = new a();
                }
            }
        }
        return j;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public void b(byte[] bArr, d dVar) {
        this.i.b(bArr, dVar);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public String c(String str, String str2) {
        return this.i.c(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public Map<String, String> d(byte[] bArr) {
        return this.i.d(bArr);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public void e() {
        this.i.e();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public void f(boolean z) {
        this.i.f(z);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public boolean g() {
        return this.i.g();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.c.b
    public Object h() {
        return this.i.h();
    }

    private a() {
    }
}
