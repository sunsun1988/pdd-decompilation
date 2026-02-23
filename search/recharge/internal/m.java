package com.xunmeng.pinduoduo.search.recharge.internal;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import com.xunmeng.pinduoduo.search.recharge.internal.MobileHistoryResponse;
import com.xunmeng.pinduoduo.search.recharge.internal.RechargeInfoResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    private static Pattern i = Pattern.compile("[0-9]*");
    private static long j;

    public static List<RechargeInfoResponse.RechargeInfo> a() {
        ArrayList arrayList = new ArrayList();
        long[] jArr = {10, 20, 30, 50, 100, 200, 300, 500};
        for (int i2 = 0; i2 < 8; i2++) {
            RechargeInfoResponse.RechargeInfo rechargeInfo = new RechargeInfoResponse.RechargeInfo();
            rechargeInfo.setParPrice(com.xunmeng.pinduoduo.aop_defensor.l.c(jArr, i2) * 100);
            arrayList.add(rechargeInfo);
        }
        return arrayList;
    }

    public static SpannableString b(Context context, String str, String str2) {
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(context, R.style.pdd_res_0x7f110258);
        TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(context, R.style.pdd_res_0x7f110257);
        if (!TextUtils.isEmpty(str2)) {
            SpannableString spannableString = new SpannableString(str + str2);
            spannableString.setSpan(textAppearanceSpan, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
            spannableString.setSpan(textAppearanceSpan2, com.xunmeng.pinduoduo.aop_defensor.l.m(str), com.xunmeng.pinduoduo.aop_defensor.l.m(str) + com.xunmeng.pinduoduo.aop_defensor.l.m(str2), 33);
            return spannableString;
        }
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(textAppearanceSpan, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
        return spannableString2;
    }

    public static List<d> c(MobileHistoryResponse mobileHistoryResponse, Map<String, String> map) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<MobileHistoryResponse.Record> records = mobileHistoryResponse.getRecords();
        if (records != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(records);
            int i2 = 0;
            while (V.hasNext()) {
                MobileHistoryResponse.Record record = (MobileHistoryResponse.Record) V.next();
                if (record != null) {
                    String mobile = record.getMobile();
                    if (TextUtils.isEmpty(mobile)) {
                        continue;
                    } else {
                        String provinceOperator = record.getProvinceOperator();
                        if (i2 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        d dVar = new d(mobile, provinceOperator, z);
                        if (map != null) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(map, mobile, record.getProvinceOperator());
                        }
                        arrayList.add(dVar);
                        int i3 = i2 + 1;
                        if (i2 >= 1) {
                            break;
                        }
                        i2 = i3;
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<String> d(List<d> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                arrayList.add(((d) V.next()).a());
            }
        }
        return arrayList;
    }

    public static boolean e(Context context) {
        if (!(context instanceof LifecycleOwner) || ((LifecycleOwner) context).getLifecycle().c() == Lifecycle.State.DESTROYED) {
            return true;
        }
        return false;
    }

    public static boolean f(String str) {
        return i.matcher(str).matches();
    }

    public static String g(String str) {
        return com.xunmeng.pinduoduo.aop_defensor.l.l(Pattern.compile("[^0-9]").matcher(str).replaceAll(com.pushsdk.a.d));
    }

    public static synchronized boolean h(int i2) {
        synchronized (m.class) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = currentTimeMillis - j;
            if (0 < j2 && j2 < i2) {
                return true;
            }
            j = currentTimeMillis;
            return false;
        }
    }
}
