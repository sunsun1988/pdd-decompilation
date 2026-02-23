package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PaySignInfo implements Serializable {
    public boolean signDefSelected;
    public String signTipText;

    public String toString() {
        return JSONFormatUtils.toJson(this);
    }
}
