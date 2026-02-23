package com.xunmeng.pinduoduo.wallet.pay.internal.a;

import com.xunmeng.pinduoduo.wallet.pay.internal.data.CardInfoBO;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeInfo;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface c {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a extends p {

        /* renamed from: a  reason: collision with root package name */
        public int f25744a;
        public String b;
        public String c;
        public String d;
        public boolean e;
        public long f;
        public boolean g;
        public int h;
        public String i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f25745a;
        public String b;
        public String c;
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public String f25747a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public String f25749a;
        public String b;
        public int c;
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public long f25750a;
        public String b;
        public JSONObject c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public String f25751a;
        public String b;
        public String c;
        public String d;
        public String e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class m {

        /* renamed from: a  reason: collision with root package name */
        public String f25755a;
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class p {
        public String j;
        public String k;
        public String m;
        public String n;
        public Boolean p;
        public String q;
        public boolean l = false;
        public final int o = 1;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0941c extends j {

        /* renamed from: a  reason: collision with root package name */
        public String f25746a;
        public boolean b;

        public C0941c(String str, String str2, String str3, String str4, String str5) {
            super(str, str2, str3, str4);
            this.f25746a = str5;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class e extends j {

        /* renamed from: a  reason: collision with root package name */
        public final String f25748a;
        public final String b;
        public final String c;

        public e(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            super(str, str2, str3, str4);
            this.f25748a = str5;
            this.b = str6;
            this.c = str7;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class i extends j {

        /* renamed from: a  reason: collision with root package name */
        public String f25752a;
        public String b;
        public boolean c;
        public String d;

        public i(String str, String str2, String str3, String str4, String str5) {
            super(str, str2, str3, str4);
            this.f25752a = str5;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static abstract class j {
        public String e;
        public String f;
        public String g;
        public int h;
        public String i;
        public List<PayTypeInfo> j;
        public boolean k;
        public int l = 0;
        public String m;
        public String n;
        public String o;
        public String p;
        public String q;
        public boolean r;
        public int s;
        public String t;
        public String u;
        public boolean v;
        public boolean w;

        public void y(String str) {
            this.h = 1;
            this.i = str;
        }

        public void z() {
            this.h = 0;
        }

        public j(String str, String str2, String str3, String str4) {
            this.e = str;
            this.f = str2;
            this.g = str3;
            this.o = str4;
        }

        public void x(List<PayTypeInfo> list) {
            this.j = list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class k extends j {

        /* renamed from: a  reason: collision with root package name */
        public String f25753a;
        public List<CardInfoBO> b;
        public String c;

        public k(String str, String str2, String str3, String str4, String str5, String str6, List<CardInfoBO> list) {
            super(str, str2, str3, str4);
            this.w = true;
            this.c = str5;
            this.f25753a = str6;
            this.b = list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class l extends j {

        /* renamed from: a  reason: collision with root package name */
        public String f25754a;
        public String b;

        public l(String str, String str2, String str3, String str4, String str5, String str6) {
            super(str, str2, str3, str4);
            this.f25754a = str5;
            this.b = str6;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class n extends j {
        public String A;

        /* renamed from: a  reason: collision with root package name */
        public String f25756a;
        public boolean b;
        public boolean c;
        public String d;

        public n(String str, String str2, String str3, String str4, String str5) {
            super(str, str2, str3, str4);
            this.f25756a = str5;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class o extends j {

        /* renamed from: a  reason: collision with root package name */
        public String f25757a;

        public o(String str, String str2, String str3, String str4, String str5) {
            super(str, str2, str3, str4);
            this.f25757a = str5;
        }
    }
}
