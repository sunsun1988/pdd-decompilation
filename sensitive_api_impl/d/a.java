package com.xunmeng.pinduoduo.sensitive_api_impl.d;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a<T> implements com.xunmeng.core.config.d {
    private final String c;
    private final String d;
    private final Class<T> e;
    private final CopyOnWriteArraySet<T> f;
    private InterfaceC0842a<T> g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sensitive_api_impl.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0842a<T> {
        void a(List<T> list);
    }

    public a(String str, Class<T> cls) {
        this(str, cls, null);
    }

    public void a(InterfaceC0842a<T> interfaceC0842a) {
        this.g = interfaceC0842a;
        List<T> h = h();
        InterfaceC0842a<T> interfaceC0842a2 = this.g;
        if (interfaceC0842a2 != null) {
            interfaceC0842a2.a(h);
        }
        Configuration.getInstance().registerListener(this.d, this);
    }

    @Override // com.xunmeng.core.config.d
    public void onConfigChanged(String str, String str2, String str3) {
        if (TextUtils.equals(this.d, str)) {
            List<T> h = h();
            InterfaceC0842a<T> interfaceC0842a = this.g;
            if (interfaceC0842a != null) {
                interfaceC0842a.a(h);
            }
        }
    }

    public a(String str, Class<T> cls, String str2) {
        this.d = str;
        this.e = cls;
        this.c = str2 == null ? com.pushsdk.a.d : str2;
        this.f = new CopyOnWriteArraySet<>();
    }

    private List<T> h() {
        String obj;
        String configuration = Configuration.getInstance().getConfiguration(this.d, this.c);
        if (!TextUtils.isEmpty(configuration) && !TextUtils.equals("{}", configuration) && !TextUtils.equals("[]", configuration)) {
            List<T> fromJson2List = JSONFormatUtils.fromJson2List(configuration, this.e);
            this.f.clear();
            if (fromJson2List != null) {
                this.f.addAll(fromJson2List);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("updateData:");
            sb.append(this.d);
            sb.append("  ,data:");
            if (fromJson2List == null) {
                obj = "null";
            } else {
                obj = fromJson2List.toString();
            }
            sb.append(obj);
            Logger.logE("SAPDD.AutoUpdateConfig", sb.toString(), "0");
            return fromJson2List;
        }
        this.f.clear();
        Logger.logE("SAPDD.AutoUpdateConfig", "updateData:" + this.d + "  ,data:null", "0");
        return null;
    }

    public CopyOnWriteArraySet<T> b() {
        return this.f;
    }
}
