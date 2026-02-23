package com.xunmeng.pinduoduo.chat.biz.logisticsRecognition;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.chat.biz.logisticsRecognition.a;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.chat.api.foundation.a {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.mmkv.a f9551a;
    public boolean b = false;
    public boolean c = false;
    public List<String> d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.logisticsRecognition.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends NetworkWrap.c<ShipInfo> {
        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: f */
        public void a(NetworkWrap.b bVar, List<ShipInfo> list) {
            long j;
            if (list == null) {
                Object[] objArr = new Object[1];
                if (bVar != null) {
                    j = bVar.f8958a;
                } else {
                    j = -1;
                }
                objArr[0] = Long.valueOf(j);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072RR\u0005\u0007%d", "0", objArr);
                return;
            }
            List<String> k = m.b.i(list).n(c.f9553a).o(d.f9554a).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.logisticsRecognition.e

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f9555a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f9555a.h((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9555a = this;
                }
            }).k();
            Set<String> l = m.b.i(list).n(f.f9556a).o(g.f9557a).l();
            if (l.u(k) > 0) {
                a.this.d = k;
            }
            if (l.size() > 0) {
                a.this.f9551a.putStringSet("regex", l);
            }
            a.this.c = false;
            a.this.b = true;
        }

        AnonymousClass1(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ String h(String str) {
            return a.this.h(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean g(String str) {
            return !TextUtils.isEmpty(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean i(String str) {
            return !TextUtils.isEmpty(str);
        }
    }

    public static a e() {
        return (a) o.a(a.class);
    }

    private void i() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Sf", "0");
        if (this.c) {
            return;
        }
        this.c = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(ShipInfo.class);
        HashMap hashMap = new HashMap();
        l.I(hashMap, Consts.PAGE_SOURCE, "CHAT");
        NetworkWrap.a("/api/express/ship_info/list/all", hashMap, anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.Chat, "logistics_info").f();
        this.f9551a = f;
        List<String> k = m.b.i(f.c("regex")).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.logisticsRecognition.b

            /* renamed from: a  reason: collision with root package name */
            private final a f9552a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f9552a.h((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9552a = this;
            }
        }).k();
        this.d = k;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072RS\u0005\u0007%d", "0", Integer.valueOf(l.u(k)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void p() {
        if (!this.b) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072RT", "0");
            i();
        }
    }

    public List<String> f() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_disable_logistics_recognition", false)) {
            return new ArrayList();
        }
        if (l.u(this.d) == 0) {
            i();
        }
        return this.d;
    }

    /* renamed from: g */
    public String h(String str) {
        try {
            if (NewAppConfig.c()) {
                byte[] b = com.xunmeng.pinduoduo.basekit.commonutil.a.b(str);
                SecretKeySpec secretKeySpec = new SecretKeySpec(com.xunmeng.pinduoduo.secure_interface.d.a().y(8).getBytes(), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, new IvParameterSpec(com.xunmeng.pinduoduo.secure_interface.d.a().y(10).getBytes()));
                return new String(cipher.doFinal(b));
            }
            byte[] b2 = com.xunmeng.pinduoduo.basekit.commonutil.a.b(str);
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(com.xunmeng.pinduoduo.secure_interface.d.a().y(7).getBytes(), "AES");
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher2.init(2, secretKeySpec2, new IvParameterSpec(com.xunmeng.pinduoduo.secure_interface.d.a().y(9).getBytes()));
            return new String(cipher2.doFinal(b2));
        } catch (Exception e) {
            PLog.logW("getRegex failed!", Log.getStackTraceString(e), "0");
            return null;
        }
    }
}
