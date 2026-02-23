package com.xunmeng.pinduoduo.app_lego;

import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private boolean f;
    private int g;
    private Boolean h;
    private int i;
    private int j = h.a("#D2D2D2");

    public d(String str) {
        this.f = false;
        this.g = -1;
        this.i = h.a("#333333");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Uri parse = Uri.parse(str);
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames.contains("_pdd_fs") && Build.VERSION.SDK_INT >= 23) {
                String queryParameter = parse.getQueryParameter("_pdd_fs");
                if (TextUtils.equals("1", queryParameter) || TextUtils.equals("0", queryParameter)) {
                    this.f = TextUtils.equals("1", queryParameter);
                    if (queryParameterNames.contains("_pdd_nc")) {
                        this.g = Color.parseColor("#" + parse.getQueryParameter("_pdd_nc"));
                    }
                    if (queryParameterNames.contains("_pdd_tc")) {
                        this.i = Color.parseColor("#" + parse.getQueryParameter("_pdd_tc"));
                    }
                    String queryParameter2 = parse.getQueryParameter("_pdd_sbs");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        this.h = Boolean.valueOf(TextUtils.equals("1", queryParameter2) ? false : true);
                    }
                }
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.log.d.b("NavBarParams", l.s(e));
        }
    }

    public Integer b() {
        return Integer.valueOf(this.g);
    }

    public Integer c() {
        return Integer.valueOf(this.i);
    }

    public boolean a() {
        return this.f;
    }

    public Boolean d() {
        return this.h;
    }

    public int e() {
        return this.j;
    }
}
