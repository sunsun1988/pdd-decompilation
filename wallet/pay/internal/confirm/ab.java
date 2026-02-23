package com.xunmeng.pinduoduo.wallet.pay.internal.confirm;

import android.text.format.DateUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ab {
    public boolean A;
    public boolean B;
    public boolean C;
    public String D;
    private List<PayTypeData> P;

    /* renamed from: a  reason: collision with root package name */
    public PayInfoResult f25776a;
    public String b;
    public String c;
    public PayTypeData d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public Boolean l;
    public PayPromotion m;
    public int o;
    public boolean q;
    public String r;
    public boolean s;
    public String t;
    public int u;
    public int v;
    public Boolean w;
    public Boolean x;
    public String y;
    public String z;
    public boolean n = false;
    public boolean p = true;

    public void E(boolean z) {
        F(z, true);
    }

    public void F(boolean z, boolean z2) {
        if (z2 && z) {
            if (!DateUtils.isToday(com.xunmeng.pinduoduo.wallet.common.util.g.a().e("mmkv_reset_finger_time_stamp"))) {
                com.xunmeng.pinduoduo.wallet.common.util.g.a().putLong("mmkv_reset_finger_time_stamp", System.currentTimeMillis());
                this.f = true;
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075L0", "0");
            return;
        }
        this.f = z;
    }

    public int I() {
        PayInfoResult payInfoResult = this.f25776a;
        if (payInfoResult != null) {
            return payInfoResult.signType;
        }
        return 0;
    }

    public void K() {
        this.u++;
    }

    public boolean M() {
        PayTypeData payTypeData = this.d;
        if (payTypeData != null && payTypeData.cardScene == 1) {
            return true;
        }
        return false;
    }

    public boolean N() {
        PayTypeData payTypeData = this.d;
        if (payTypeData != null && payTypeData.ignoreCvv == 1) {
            return true;
        }
        return false;
    }

    public void O(String str) {
        this.D = str;
        com.xunmeng.pinduoduo.wallet.common.error.b.b().c(str);
    }

    public void H(List<PayTypeData> list) {
        this.P = list;
    }

    public List<PayTypeData> G() {
        return this.P;
    }

    public Boolean J() {
        return this.l;
    }

    public Boolean L() {
        return this.w;
    }
}
