package com.xunmeng.pinduoduo.supplier.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.oaid.proxy.AppBuildInfo;
import com.xunmeng.pinduoduo.oaid.proxy.DeprecatedAb;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.supplier.b;
import com.xunmeng.pinduoduo.supplier.c;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a_2 extends b implements c {
    private BroadcastReceiver c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.d.a_2$a_2  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public class C0896a_2 extends BroadcastReceiver {
        private C0896a_2() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context != null && intent != null) {
                boolean z = false;
                int b = j.b(intent, "openIdNotifyFlag", 0);
                Logger.d("Identifier", "shouldUpdateId, notifyFlag : " + b);
                if (b == 1) {
                    z = TextUtils.equals(j.f(intent, "openIdPackage"), l.F(context));
                } else if (b == 2) {
                    ArrayList<String> k = j.k(intent, "openIdPackageList");
                    if (k != null) {
                        z = k.contains(l.F(context));
                    }
                } else if (b == 0) {
                    z = true;
                }
                if (!z) {
                    return;
                }
                String f = j.f(intent, "openIdType");
                Logger.d("Identifier", "shouldUpdateId, openIdType : " + f);
                if (TextUtils.equals("oaid", f)) {
                    a_2.this.a(context);
                }
            }
        }
    }

    private a i(Cursor cursor) {
        a aVar = new a(null, 0);
        if (cursor == null) {
            Logger.i("Identifier", "parseValue fail, cursor is null.");
        } else if (cursor.isClosed()) {
            Logger.i("Identifier", "parseValue fail, cursor is closed.");
        } else {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex >= 0) {
                aVar.f22743a = cursor.getString(columnIndex);
            } else {
                Logger.i("Identifier", "parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 >= 0) {
                aVar.b = cursor.getInt(columnIndex2);
            } else {
                Logger.i("Identifier", "parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                aVar.c = cursor.getLong(columnIndex3);
            } else {
                Logger.i("Identifier", "parseExpired fail, index < 0.");
            }
        }
        return aVar;
    }

    private void j(Context context) {
        if (this.c != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        this.c = new C0896a_2();
        try {
            if (Build.VERSION.SDK_INT >= 33 && DeprecatedAb.instance().isFlowControl("ab_mezu_adapt_new_reciever_65100", false)) {
                context.registerReceiver(this.c, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null, 2);
            } else {
                context.registerReceiver(this.c, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
            }
        } catch (Throwable th) {
            Logger.i("Identifier", "mezu register receiver fail: " + th);
        }
    }

    public void a(Context context) {
        try {
            Cursor a2 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.supplier.d.a_2"), r.a("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null, "com.xunmeng.pinduoduo.supplier.d.a_2");
            if (a2 != null) {
                a i = i(a2);
                if (!TextUtils.isEmpty(i.f22743a)) {
                    this.e = i.f22743a;
                    Logger.i("Identifier", "oaid is: %s", this.e);
                    g(this.e);
                    this.f = true;
                } else if (i.b != 1000 && (AppBuildInfo.instance().isDEBUG() || DeprecatedAb.instance().isFlowControl("ab_enable_meizu_oaid_receiver_5200", true))) {
                    j(context);
                }
                a2.close();
            }
            if (a2 != null) {
                a2.close();
            }
        } catch (Throwable unused) {
        }
        this.f = true;
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public void b(Context context) {
        a(context);
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public String d() {
        return this.e;
    }
}
