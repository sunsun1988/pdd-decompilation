package com.xunmeng.pinduoduo.basekit.http.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.net_base.hera.model.d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public Map<String, String> f8749a;
    public Map<String, Object> b;
    public HttpError c;
    private final d h;

    public long d() {
        String[] split;
        Map<String, String> map = this.f8749a;
        if (map != null) {
            try {
                String str = (String) l.h(map, "yak-timeinfo");
                if (!TextUtils.isEmpty(str) && (split = TextUtils.split(str, "\\|")) != null && split.length >= 2) {
                    String str2 = split[1];
                    if (!TextUtils.isEmpty(str2)) {
                        return Long.parseLong(str2);
                    }
                    return -1L;
                }
                return -1L;
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072L4\u0005\u0007%s", "0", l.r(th));
                return -1L;
            }
        }
        return -1L;
    }

    public long e() {
        d dVar = this.h;
        if (dVar != null) {
            if (dVar.aJ) {
                return this.h.ae;
            }
            return this.h.af;
        }
        return 0L;
    }

    public long f() {
        long j;
        long j2;
        d dVar = this.h;
        if (dVar == null) {
            return 0L;
        }
        if (dVar.aJ) {
            if (this.h.X <= 0 || this.h.W <= 0) {
                return 0L;
            }
            j = this.h.X;
            j2 = this.h.W;
        } else if (this.h.V <= 0 || this.h.U <= 0) {
            return 0L;
        } else {
            j = this.h.V;
            j2 = this.h.U;
        }
        return j - j2;
    }

    public long g() {
        long j;
        long j2;
        d dVar = this.h;
        if (dVar == null) {
            return 0L;
        }
        if (dVar.ax && !this.h.az) {
            if (this.h.s <= 0 || this.h.J <= 0) {
                return 0L;
            }
            j = this.h.J;
            j2 = this.h.s;
        } else if (this.h.ay) {
            if (this.h.F <= 0 || this.h.s <= 0) {
                return 0L;
            }
            j = this.h.F;
            j2 = this.h.s;
        } else if (!this.h.ax || !this.h.az || this.h.s <= 0 || this.h.J <= 0) {
            return 0L;
        } else {
            j = this.h.J;
            j2 = this.h.s;
        }
        return j - j2;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("ExtraInfoData{");
        stringBuffer.append("headers=");
        stringBuffer.append(this.f8749a);
        stringBuffer.append(", extraInfo=");
        stringBuffer.append(this.b);
        stringBuffer.append(", httpError=");
        stringBuffer.append(this.c);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public a(Map<String, String> map, Map<String, Object> map2, HttpError httpError, d dVar) {
        this.f8749a = new HashMap();
        this.b = new HashMap();
        this.c = null;
        this.f8749a = map;
        this.b = map2;
        this.c = httpError;
        this.h = dVar;
    }
}
