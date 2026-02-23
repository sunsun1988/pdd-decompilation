package com.xunmeng.pinduoduo.market_base_page;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.market_base_page.b.b;
import java.util.HashMap;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RedPacketTransInfo {

    /* renamed from: a  reason: collision with root package name */
    public String f18084a;
    HashMap<String, String> b;
    public String c;
    HashMap<String, String> d;
    String e;
    HashMap<String, String> f;
    String g;
    HashMap<String, String> h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum TransType {
        RED_PACKET,
        BACK_RED_PACKET,
        STAY,
        REFUND
    }

    public void k(Context context, EventStat.Op op, int i, TransType transType) {
        l(context, op, i, transType, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.market_base_page.RedPacketTransInfo$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18085a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EventStat.Op.values().length];
            b = iArr;
            try {
                iArr[EventStat.Op.IMPR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[EventStat.Op.CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[TransType.values().length];
            f18085a = iArr2;
            try {
                iArr2[TransType.RED_PACKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18085a[TransType.BACK_RED_PACKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18085a[TransType.STAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18085a[TransType.REFUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private EventTrackSafetyUtils.Builder n(EventTrackSafetyUtils.Builder builder, TransType transType) {
        int i = AnonymousClass1.f18085a[transType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return builder;
                    }
                    return builder.append(this.h).append("ext_json", this.g);
                }
                return builder.append(this.f).append("ext_json", this.e);
            }
            return builder.append(this.d).append("ext_json", this.c);
        }
        return builder.append(this.b).append("ext_json", this.f18084a);
    }

    private HashMap<String, String> m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b.a(k.a(str));
        } catch (JSONException e) {
            Logger.logI("RedPacketTransInfo", com.pushsdk.a.d + e, "0");
            return null;
        }
    }

    public void j(com.xunmeng.pinduoduo.market_base_page.bean.a aVar) {
        String c = aVar.c();
        this.f18084a = c;
        this.b = m(c);
        String d = aVar.d();
        this.c = d;
        this.d = m(d);
        String e = aVar.e();
        this.g = e;
        this.h = m(e);
        String f = aVar.f();
        this.e = f;
        this.f = m(f);
    }

    public void l(Context context, EventStat.Op op, int i, TransType transType, HashMap<String, String> hashMap) {
        EventTrackSafetyUtils.Builder n = n(NewEventTrackerUtils.with(context).pageElSn(i).append(hashMap), transType);
        int i2 = AnonymousClass1.b[op.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                n.click().track();
                return;
            }
            return;
        }
        n.impr().track();
    }

    public HashMap<String, String> i() {
        return this.d;
    }
}
