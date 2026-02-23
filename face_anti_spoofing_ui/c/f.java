package com.xunmeng.pinduoduo.face_anti_spoofing_ui.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public String f14836a;
    public Object b;
    public String c;
    public g d;
    public e e;
    public String f;
    private HashMap<String, String> o;

    public f g() {
        this.f14836a = "POST";
        return this;
    }

    public f i(Object obj) {
        if (obj != null) {
            this.b = obj;
        }
        return this;
    }

    public f m(e eVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        this.o = hashMap;
        l.K(hashMap, "biz_content", eVar.b());
        this.e = eVar;
        return this;
    }

    public f n(g gVar) {
        if (gVar != null) {
            this.d = gVar;
        }
        return this;
    }

    public f j(String str) {
        this.c = str;
        return this;
    }

    public f l(String str) {
        this.f = str;
        return this;
    }

    public HashMap<String, String> h() {
        return this.o;
    }

    public f k() {
        return this;
    }
}
