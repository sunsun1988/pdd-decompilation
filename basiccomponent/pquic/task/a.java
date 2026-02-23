package com.xunmeng.pinduoduo.basiccomponent.pquic.task;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.IOException;
import java.util.HashMap;
import okio.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f8840a;
    private final HashMap<String, String> f;
    private final e g;

    public byte[] d() throws IOException {
        try {
            return this.g.L();
        } finally {
            e();
        }
    }

    public void e() {
        try {
            this.g.close();
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public a(int i, HashMap<String, String> hashMap, e eVar) {
        this.f8840a = i;
        this.f = hashMap;
        this.g = eVar;
    }

    public HashMap<String, String> b() {
        return this.f;
    }

    public e c() {
        return this.g;
    }
}
