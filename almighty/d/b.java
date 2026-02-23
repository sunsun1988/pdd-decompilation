package com.xunmeng.pinduoduo.almighty.d;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements com.xunmeng.almighty.a.a {
    private static final MessageReceiver l = d.f6306a;
    private final List<com.xunmeng.almighty.a.a.a> f = new ArrayList();
    private final cc.suitalk.ipcinvoker.event.b<Bundle> g;
    private final String h;
    private volatile com.xunmeng.almighty.a.b.a i;
    private volatile Boolean j;
    private final cc.suitalk.ipcinvoker.event.c<Bundle> k;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements cc.suitalk.ipcinvoker.b<Bundle, Bundle> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(Bundle bundle, final cc.suitalk.ipcinvoker.c<Bundle> cVar) {
            cc.suitalk.ipcinvoker.c<Bundle> cVar2 = new cc.suitalk.ipcinvoker.c<Bundle>() { // from class: com.xunmeng.pinduoduo.almighty.d.b.a.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(Bundle bundle2) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(bundle2);
                    }
                }
            };
            if (bundle == null) {
                cVar2.i(null);
                return;
            }
            String string = bundle.getString("choice");
            if (string == null) {
                cVar2.i(null);
                return;
            }
            Bundle bundle2 = new Bundle();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(string, "info")) {
                bundle2.putString("userId", com.aimi.android.common.auth.b.g());
                bundle2.putString("username", com.aimi.android.common.auth.b.v());
                bundle2.putString("gender", com.aimi.android.common.auth.b.A());
                bundle2.putString("avatar", com.aimi.android.common.auth.b.p());
                bundle2.putString("city", com.aimi.android.common.auth.b.G());
                bundle2.putString("province", com.aimi.android.common.auth.b.F());
                bundle2.putString("birthday", com.aimi.android.common.auth.b.C());
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(string, "status")) {
                bundle2.putBoolean("accountStatus", com.aimi.android.common.auth.b.K());
            }
            cVar2.i(bundle2);
        }

        private a() {
        }
    }

    @Override // com.xunmeng.almighty.a.a
    public synchronized void a(com.xunmeng.almighty.a.a.a aVar) {
        this.f.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Message0 message0) {
        boolean z;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(BotMessageConstants.LOGIN_STATUS_CHANGED, message0.name)) {
            int optInt = message0.payload.optInt("type");
            if (optInt != 0 && optInt != 1) {
                return;
            }
            if (optInt == 0) {
                z = true;
            } else {
                z = false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rn\u0005\u0007%b", "0", Boolean.valueOf(z));
            com.xunmeng.pinduoduo.almighty.e.c.d(z);
        }
    }

    private void m(Bundle bundle, String str) {
        this.i.d = bundle.getString("avatar");
        this.i.f1805a = str;
        this.i.b = bundle.getString("username");
        this.i.e = bundle.getString("city");
        this.i.f = bundle.getString("province");
        String string = bundle.getString("gender");
        if (!TextUtils.isEmpty(string)) {
            try {
                this.i.c = Integer.parseInt(string);
            } catch (Exception e) {
                Logger.w("Almighty.AlmightyAccountSystemImpl", "parseInt gender failed", e);
            }
        }
        String string2 = bundle.getString("birthday");
        if (!TextUtils.isEmpty(string2)) {
            try {
                this.i.g = Long.parseLong(string2);
            } catch (Exception e2) {
                Logger.w("Almighty.AlmightyAccountSystemImpl", "parseLong birthday failed", e2);
            }
        }
    }

    @Override // com.xunmeng.almighty.a.a
    public boolean b() {
        if (this.j == null) {
            Bundle bundle = new Bundle();
            bundle.putString("choice", "status");
            Bundle bundle2 = (Bundle) com.xunmeng.almighty.client.h.b.c(this.h, bundle, a.class, 2500);
            if (bundle2 == null) {
                return false;
            }
            this.j = Boolean.valueOf(bundle2.getBoolean("accountStatus"));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.j);
    }

    @Override // com.xunmeng.almighty.a.a
    public com.xunmeng.almighty.a.b.a c() {
        if (this.i == null) {
            this.i = new com.xunmeng.almighty.a.b.a();
            Bundle bundle = new Bundle();
            bundle.putString("choice", "info");
            Bundle bundle2 = (Bundle) com.xunmeng.almighty.client.h.b.c(this.h, bundle, a.class, 2500);
            if (bundle2 == null) {
                return null;
            }
            this.i = new com.xunmeng.almighty.a.b.a();
            m(bundle2, bundle2.getString("userId"));
        }
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("accountStatus")) == null) {
            return;
        }
        String string2 = bundle.getString("userId");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(string, "login")) {
            this.i = new com.xunmeng.almighty.a.b.a();
            m(bundle, string2);
            this.j = true;
            synchronized (this) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f);
                while (V.hasNext()) {
                    ((com.xunmeng.almighty.a.a.a) V.next()).a(string2);
                }
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(string, "logout")) {
            this.j = false;
            synchronized (this) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f);
                while (V2.hasNext()) {
                    ((com.xunmeng.almighty.a.a.a) V2.next()).b(string2);
                }
            }
        }
    }

    public b(Context context) {
        cc.suitalk.ipcinvoker.event.c<Bundle> cVar = new cc.suitalk.ipcinvoker.event.c(this) { // from class: com.xunmeng.pinduoduo.almighty.d.c

            /* renamed from: a  reason: collision with root package name */
            private final b f6305a;

            @Override // cc.suitalk.ipcinvoker.c
            public void i(Object obj) {
                this.f6305a.e((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6305a = this;
            }
        };
        this.k = cVar;
        String b = com.xunmeng.almighty.l.b.b(context);
        b = b == null ? com.pushsdk.a.d : b;
        this.h = b;
        com.xunmeng.almighty.client.h.c cVar2 = new com.xunmeng.almighty.client.h.c(b, com.xunmeng.pinduoduo.almighty.e.c.class);
        this.g = cVar2;
        cVar2.c(cVar);
        if (TextUtils.equals(b, cc.suitalk.ipcinvoker.e.g())) {
            MessageCenter.getInstance().register(l, BotMessageConstants.LOGIN_STATUS_CHANGED);
        }
    }
}
