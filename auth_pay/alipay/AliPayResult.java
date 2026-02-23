package com.xunmeng.pinduoduo.auth_pay.alipay;

import android.text.TextUtils;
import com.aimi.android.common.util.q;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AliPayResult {
    private String memo;
    private String result;
    private String resultStatus;

    public AliPayResult(String str) {
        String[] d;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            for (String str2 : q.d(str, ";")) {
                if (str2.startsWith("resultStatus")) {
                    this.resultStatus = gatValue(str2, "resultStatus");
                }
                if (str2.startsWith("result")) {
                    this.result = gatValue(str2, "result");
                }
                if (str2.startsWith("memo")) {
                    this.memo = gatValue(str2, "memo");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private String gatValue(String str, String str2) {
        String str3 = str2 + "={";
        return i.b(str, str.indexOf(str3) + l.m(str3), l.o(str, "}"));
    }

    public String toString() {
        return "resultStatus={" + this.resultStatus + "};memo={" + this.memo + "};result={" + this.result + "}";
    }

    public String getMemo() {
        return this.memo;
    }

    public String getResult() {
        return this.result;
    }

    public String getResultStatus() {
        return this.resultStatus;
    }
}
