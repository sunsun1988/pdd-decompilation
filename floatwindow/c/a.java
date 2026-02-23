package com.xunmeng.pinduoduo.floatwindow.c;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.floatwindow.b.a {
    private static volatile a f;
    private com.xunmeng.pinduoduo.floatwindow.b.a g;
    private Class<? extends com.xunmeng.pinduoduo.floatwindow.b.a> h;

    public static a e() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private com.xunmeng.pinduoduo.floatwindow.b.a i() {
        com.xunmeng.pinduoduo.floatwindow.b.a aVar = this.g;
        if (aVar == null) {
            aVar = j();
            this.g = aVar;
        }
        if (aVar == null) {
            return new com.xunmeng.pinduoduo.floatwindow.a.a();
        }
        return aVar;
    }

    private com.xunmeng.pinduoduo.floatwindow.b.a j() {
        Class<? extends com.xunmeng.pinduoduo.floatwindow.b.a> cls = this.h;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                Logger.e("FloatBaseService", e);
                return null;
            }
        }
        return null;
    }

    private void l() {
        this.h = com.xunmeng.pinduoduo.float_window_base.a.a.class;
    }

    public a() {
        l();
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public void a(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        i().a(jSONObject, iCommonCallBack);
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public boolean b(Context context) {
        return i().b(context);
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public void c(Context context) {
        i().c(context);
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public void d(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        i().d(jSONObject, iCommonCallBack);
    }

    static {
        k();
    }

    private static void k() {
    }
}
