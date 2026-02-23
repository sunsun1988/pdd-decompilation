package com.xunmeng.pinduoduo.rocket;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.appinit.annotations.PRIORITY;
import com.xunmeng.pinduoduo.appinit.annotations.PROCESS;
import com.xunmeng.pinduoduo.appinit.annotations.STAGE;
import com.xunmeng.pinduoduo.appinit.annotations.THREAD;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class PddRocketStaticTask implements PddRocketTask {

    /* renamed from: a  reason: collision with root package name */
    public String f19974a;
    public Set<String> b;
    public PRIORITY c;
    public List<PROCESS> d;
    public STAGE e;
    public THREAD f;
    public com.xunmeng.pinduoduo.appinit.annotations.a g;
    public String h;
    private Object p;

    private synchronized Object q() {
        com.xunmeng.pinduoduo.appinit.annotations.a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        if (this.p == null && !TextUtils.isEmpty(this.h)) {
            this.p = Class.forName(this.h).newInstance();
        }
        if (this.p == null) {
            Logger.logE(a.f19975a, "\u0005\u00074GG\u0005\u0007%s", "0", this.f19974a);
        }
        return this.p;
    }

    public void i() {
        Logger.logI(a.f19975a, "\u0005\u00074Gg\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.f19974a, this.g, this.p, this.h);
        q();
    }

    public PddRocketStaticTask(String str, Set<String> set, PRIORITY priority, List<PROCESS> list, STAGE stage, THREAD thread, String str2) {
        this.f19974a = str;
        this.b = set;
        this.c = priority;
        this.d = list;
        this.e = stage;
        this.f = thread;
        this.h = str2;
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        Object q = q();
        if (!(q instanceof com.xunmeng.pinduoduo.appinit.annotations.a)) {
            Logger.logE(a.f19975a, "\u0005\u00074GU\u0005\u0007%s", "0", this.f19974a);
            return;
        }
        Logger.logI(a.f19975a, "\u0005\u00074GV\u0005\u0007%s", "0", this.f19974a);
        ((com.xunmeng.pinduoduo.appinit.annotations.a) q).run(context);
    }

    @Override // com.xunmeng.pinduoduo.rocket.PddRocketTask
    public String j() {
        return this.f19974a;
    }

    @Override // com.xunmeng.pinduoduo.rocket.PddRocketTask
    public Set<String> k() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.rocket.PddRocketTask
    public PRIORITY l() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.rocket.PddRocketTask
    public List<PROCESS> m() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.rocket.PddRocketTask
    public THREAD n() {
        return this.f;
    }

    @Override // com.xunmeng.pinduoduo.rocket.PddRocketTask
    public STAGE o() {
        return this.e;
    }
}
