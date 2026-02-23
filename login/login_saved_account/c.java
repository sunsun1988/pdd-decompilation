package com.xunmeng.pinduoduo.login.login_saved_account;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f17155a;
    public SwitchAccountTabItem b;
    public SwitchAccountTabItem c;
    private Map<String, com.xunmeng.pinduoduo.api_login.entity.b> l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f17156a = new c();
    }

    private synchronized void n() {
        if (this.l != null) {
            com.xunmeng.pinduoduo.ag.a.f("login", "Login").putString("key_saved_previous_login_account_info_5430", JSONFormatUtils.getGson().toJson(this.l)).apply();
        }
    }

    public synchronized List<com.xunmeng.pinduoduo.api_login.entity.b> e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Map.Entry<String, com.xunmeng.pinduoduo.api_login.entity.b> entry : this.l.entrySet()) {
            arrayList.add(entry.getValue());
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public synchronized List<com.xunmeng.pinduoduo.api_login.entity.b> f(String str) {
        ArrayList arrayList;
        SwitchAccountTabItem switchAccountTabItem;
        SwitchAccountTabItem switchAccountTabItem2;
        List<com.xunmeng.pinduoduo.api_login.entity.b> e = e();
        List fromJson2List = JSONFormatUtils.fromJson2List(str, SwitchAccountTabItem.class);
        arrayList = new ArrayList();
        this.b = new SwitchAccountTabItem();
        this.c = new SwitchAccountTabItem();
        for (int u = l.u(fromJson2List) - 1; u >= 0; u--) {
            SwitchAccountTabItem switchAccountTabItem3 = (SwitchAccountTabItem) l.y(fromJson2List, u);
            if (switchAccountTabItem3.getChangeLoginType() == 1) {
                this.c = switchAccountTabItem3;
            } else if (switchAccountTabItem3.getChangeLoginType() == 0) {
                this.b = switchAccountTabItem3;
            }
        }
        Iterator V = l.V(e);
        boolean z = false;
        boolean z2 = false;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.api_login.entity.b bVar = (com.xunmeng.pinduoduo.api_login.entity.b) V.next();
            if (this.b != null && TextUtils.equals(bVar.e(), this.b.getUid())) {
                bVar.g(com.aimi.android.common.auth.b.p());
                bVar.i(com.aimi.android.common.auth.b.v());
                bVar.n(LoginInfo.getAppId(this.b.getLoginType()));
                bVar.s(0);
                arrayList.add(bVar);
                z = true;
            } else if (this.c != null && TextUtils.equals(bVar.e(), this.c.getUid())) {
                bVar.g(this.c.getAvatar());
                bVar.i(this.c.getNickName());
                bVar.n(LoginInfo.getAppId(this.c.getLoginType()));
                bVar.s(1);
                arrayList.add(bVar);
                z2 = true;
            } else {
                bVar.s(2);
                arrayList.add(bVar);
            }
        }
        if (!z && (switchAccountTabItem2 = this.b) != null && !TextUtils.isEmpty(switchAccountTabItem2.getUid()) && TextUtils.equals(com.aimi.android.common.auth.b.g(), this.b.getUid())) {
            com.xunmeng.pinduoduo.api_login.entity.b bVar2 = new com.xunmeng.pinduoduo.api_login.entity.b(com.aimi.android.common.auth.b.g(), com.aimi.android.common.auth.b.N(), com.aimi.android.common.auth.b.p(), com.aimi.android.common.auth.b.v(), com.aimi.android.common.auth.b.f(), TimeStamp.getRealLocalTimeV2(), LoginInfo.getAppId(this.b.getLoginType()));
            bVar2.s(0);
            arrayList.add(bVar2);
        }
        if (!z2 && (switchAccountTabItem = this.c) != null && !TextUtils.isEmpty(switchAccountTabItem.getUid())) {
            com.xunmeng.pinduoduo.api_login.entity.b bVar3 = new com.xunmeng.pinduoduo.api_login.entity.b(this.c.getUid(), com.pushsdk.a.d, this.c.getAvatar(), this.c.getNickName(), com.pushsdk.a.d, TimeStamp.getRealLocalTimeV2(), LoginInfo.getAppId(this.c.getLoginType()));
            bVar3.s(1);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public synchronized void h(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        if (TextUtils.isEmpty(bVar.e())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qq", "0");
            return;
        }
        if (l.I(this.l, bVar.e(), bVar) == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qr\u0005\u0007%s", "0", bVar.e());
            int M = l.M(this.l) - com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("report.login_saved_account_max_size", GalerieService.APPID_C));
            if (M > 0) {
                Iterator<Map.Entry<String, com.xunmeng.pinduoduo.api_login.entity.b>> it = this.l.entrySet().iterator();
                while (M > 0 && it.hasNext()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073QL\u0005\u0007%s", "0", it.next().getValue().e());
                    it.remove();
                    M--;
                }
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073QM\u0005\u0007%s", "0", bVar.e());
        }
        n();
    }

    public synchronized boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073QZ", "0");
            return false;
        } else if (this.l.remove(str) == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073R0\u0005\u0007%s", "0", str);
            return false;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073R1\u0005\u0007%s", "0", str);
            n();
            return true;
        }
    }

    private void m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073PR", "0");
        Map map = (Map) JSONFormatUtils.getGson().fromJson(com.xunmeng.pinduoduo.ag.a.f("login", "Login").getString("key_saved_previous_login_account_info_5430", com.pushsdk.a.d), new TypeToken<LinkedHashMap<String, com.xunmeng.pinduoduo.api_login.entity.b>>() { // from class: com.xunmeng.pinduoduo.login.login_saved_account.b_3$1
        }.getType());
        this.l = new LinkedHashMap(16, 0.75f, true);
        if (map != null) {
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("report.login_saved_account_expired_time", "2592000000"));
            boolean z = false;
            for (Map.Entry entry : map.entrySet()) {
                if (realLocalTimeV2 - ((com.xunmeng.pinduoduo.api_login.entity.b) entry.getValue()).l() < b && !TextUtils.isEmpty(((com.xunmeng.pinduoduo.api_login.entity.b) entry.getValue()).h()) && !TextUtils.isEmpty(((com.xunmeng.pinduoduo.api_login.entity.b) entry.getValue()).e()) && !TextUtils.isEmpty(((com.xunmeng.pinduoduo.api_login.entity.b) entry.getValue()).j())) {
                    l.I(this.l, (String) entry.getKey(), (com.xunmeng.pinduoduo.api_login.entity.b) entry.getValue());
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qa\u0005\u0007%s", "0", ((com.xunmeng.pinduoduo.api_login.entity.b) entry.getValue()).e());
                    z = true;
                }
            }
            if (z) {
                n();
            }
        }
    }

    public com.xunmeng.pinduoduo.api_login.entity.b g(String str) {
        return (com.xunmeng.pinduoduo.api_login.entity.b) l.h(this.l, str);
    }

    private c() {
        this.f17155a = "Pdd.LoginSavedAccountModel";
        this.l = new LinkedHashMap(0);
        this.b = new SwitchAccountTabItem();
        this.c = new SwitchAccountTabItem();
        m();
    }

    public void j(String str, String str2) {
        com.xunmeng.pinduoduo.api_login.entity.b g = g(str);
        if (g == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rl\u0005\u0007%s", "0", str);
            return;
        }
        g.d(str2);
        h(g);
    }

    public String k(String str) {
        String str2;
        com.xunmeng.pinduoduo.api_login.entity.b g = g(str);
        if (g != null) {
            str2 = g.c();
        } else {
            str2 = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rm\u0005\u0007%s", "0", str2);
        return str2;
    }

    public static c d() {
        return a.f17156a;
    }
}
