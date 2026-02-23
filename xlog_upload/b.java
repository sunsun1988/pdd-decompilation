package com.xunmeng.pinduoduo.xlog_upload;

import android.util.Pair;
import com.xunmeng.pinduoduo.xlog_upload.XlogUpload;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f26252a = new b() { // from class: com.xunmeng.pinduoduo.xlog_upload.b.1
        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public String c(String str) {
            return c.a(this, str);
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public boolean h(XlogUpload.Scenes scenes) {
            return c.c(this, scenes);
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public String i() {
            return c.d(this);
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public long j() {
            return System.currentTimeMillis();
        }

        static {
            c.f();
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public boolean b() {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public Pair<String, String> d() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public String e() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public String f() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public String g() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.b
        public void k() {
            c.e(this);
        }
    };

    boolean b();

    String c(String str);

    Pair<String, String> d();

    String e();

    String f();

    String g();

    boolean h(XlogUpload.Scenes scenes);

    String i();

    long j();

    void k();
}
