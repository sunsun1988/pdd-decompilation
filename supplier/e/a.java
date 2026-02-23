package com.xunmeng.pinduoduo.supplier.e;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.heytap.a.a;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.oaid.proxy.ThreadPool;
import com.xunmeng.pinduoduo.sa.aop.c;
import com.xunmeng.pinduoduo.supplier.e.a;
import java.security.MessageDigest;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.supplier.b {
    private Context c;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.e.a$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements ServiceConnection {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(IBinder iBinder) {
            a.this.a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            Logger.i("Identifier", "one-plus openid service connected");
            ThreadPool.instance().computeTask("op_oaid", new Runnable(this, iBinder) { // from class: com.xunmeng.pinduoduo.supplier.e.b

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f22746a;
                private final IBinder b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22746a.b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22746a = this;
                    this.b = iBinder;
                }
            });
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Logger.i("Identifier", "one-plus openid service disconnected");
        }
    }

    private void i(Context context) {
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        try {
            c.c(context, intent, new AnonymousClass1(), 1, "com.xunmeng.pinduoduo.supplier.e.a_2#b");
        } catch (Exception e) {
            Logger.e("Identifier", e);
        }
    }

    public void a(IBinder iBinder) {
        try {
            this.e = a.AbstractBinderC0114a.b(iBinder).a(this.c.getPackageName(), j(this.c), "OUID");
            Logger.i("Identifier", "oaid is: %s", this.e);
            g(this.e);
        } catch (Exception e) {
            Logger.e("Identifier", e);
        }
        this.f = true;
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public void b(Context context) {
        this.c = context;
        i(context);
    }

    private String j(Context context) {
        Signature[] signatureArr;
        try {
            signatureArr = d.a(context.getPackageManager(), l.F(context), 64).signatures;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            signatureArr = null;
        }
        if (signatureArr != null && signatureArr.length > 0) {
            byte[] byteArray = signatureArr[0].toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                if (messageDigest != null) {
                    byte[] digest = messageDigest.digest(byteArray);
                    StringBuilder sb = new StringBuilder();
                    for (byte b : digest) {
                        sb.append(Integer.toHexString((b & 255) | TDnsSourceType.kDSourceProxy).substring(1, 3));
                    }
                    return sb.toString();
                }
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public String d() {
        return this.e;
    }
}
