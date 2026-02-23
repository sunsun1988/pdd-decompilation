package com.xunmeng.pinduoduo.app_home.pupup;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private PopConfig b;

    private PopConfig c() {
        if (this.b == null) {
            this.b = (PopConfig) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("home.popup_filter_config", "{\"filter_list\":[{\"name\":\"691@payment_android_homepage_back_0order_bwd\",\"show_tab_ids\":[\"1\"]},{\"name\":\"690@payment_android_homepage_back_coupon_bwd\",\"show_tab_ids\":[\"1\"]}]}"), PopConfig.class);
        }
        return this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0086, code lost:
        if (r8.contains(r9.getTabId() + com.pushsdk.a.d) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
        if (r8.contains(r9.id + com.pushsdk.a.d) != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.popup.page.PopupLoadResult a(com.xunmeng.pinduoduo.popup.entity.PopupInfoModel r8, com.xunmeng.pinduoduo.home.base.entity.HomeTopTab r9) {
        /*
            r7 = this;
            if (r9 == 0) goto Lc0
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = r9.getTabId()
            java.lang.String r2 = ""
            if (r1 == 0) goto L12
            java.lang.String r1 = r9.getTabId()
            goto L13
        L12:
            r1 = r2
        L13:
            r3 = 0
            r0[r3] = r1
            java.lang.String r1 = r9.id
            r4 = 1
            r0[r4] = r1
            r1 = 2
            java.lang.String r5 = r9.opt_name
            r0[r1] = r5
            java.lang.String r1 = "\u0005\u000725p\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s"
            java.lang.String r5 = "0"
            com.tencent.mars.xlog.PLog.logI(r2, r1, r5, r0)
            com.xunmeng.pinduoduo.app_home.pupup.PopConfig r0 = r7.c()
            if (r0 == 0) goto Lc0
            java.util.List<com.xunmeng.pinduoduo.app_home.pupup.PopConfig$PopFilterConfig> r1 = r0.filterList
            if (r1 == 0) goto Lc0
            java.util.List<com.xunmeng.pinduoduo.app_home.pupup.PopConfig$PopFilterConfig> r1 = r0.filterList
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)
            if (r1 <= 0) goto Lc0
            java.util.List<com.xunmeng.pinduoduo.app_home.pupup.PopConfig$PopFilterConfig> r0 = r0.filterList
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L3f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc0
            java.lang.Object r1 = r0.next()
            com.xunmeng.pinduoduo.app_home.pupup.PopConfig$PopFilterConfig r1 = (com.xunmeng.pinduoduo.app_home.pupup.PopConfig.PopFilterConfig) r1
            java.lang.String r5 = r1.name
            java.lang.String r6 = r8.getPopupName()
            boolean r5 = android.text.TextUtils.equals(r5, r6)
            if (r5 == 0) goto L3f
            java.util.List<java.lang.String> r8 = r1.showTabIds
            java.lang.String r0 = "ALL"
            if (r8 == 0) goto L8a
            java.util.List<java.lang.String> r8 = r1.showTabIds
            int r8 = com.xunmeng.pinduoduo.aop_defensor.l.u(r8)
            if (r8 <= 0) goto L8a
            java.util.List<java.lang.String> r8 = r1.showTabIds
            boolean r8 = r8.contains(r0)
            if (r8 != 0) goto L88
            java.util.List<java.lang.String> r8 = r1.showTabIds
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r9 = r9.getTabId()
            r0.append(r9)
            r0.append(r2)
            java.lang.String r9 = r0.toString()
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto Lb8
        L88:
            r3 = 1
            goto Lb8
        L8a:
            java.util.List<java.lang.String> r8 = r1.showIds
            if (r8 == 0) goto Lb8
            java.util.List<java.lang.String> r8 = r1.showIds
            int r8 = com.xunmeng.pinduoduo.aop_defensor.l.u(r8)
            if (r8 <= 0) goto Lb8
            java.util.List<java.lang.String> r8 = r1.showIds
            boolean r8 = r8.contains(r0)
            if (r8 != 0) goto L88
            java.util.List<java.lang.String> r8 = r1.showIds
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r9 = r9.id
            r0.append(r9)
            r0.append(r2)
            java.lang.String r9 = r0.toString()
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto Lb8
            goto L88
        Lb8:
            if (r3 == 0) goto Lbd
            com.xunmeng.pinduoduo.popup.page.PopupLoadResult r8 = com.xunmeng.pinduoduo.popup.page.PopupLoadResult.LOAD_NOW
            goto Lbf
        Lbd:
            com.xunmeng.pinduoduo.popup.page.PopupLoadResult r8 = com.xunmeng.pinduoduo.popup.page.PopupLoadResult.LOAD_LATER
        Lbf:
            return r8
        Lc0:
            com.xunmeng.pinduoduo.popup.page.PopupLoadResult r8 = com.xunmeng.pinduoduo.popup.page.PopupLoadResult.LOAD_NOW
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_home.pupup.a.a(com.xunmeng.pinduoduo.popup.entity.PopupInfoModel, com.xunmeng.pinduoduo.home.base.entity.HomeTopTab):com.xunmeng.pinduoduo.popup.page.PopupLoadResult");
    }
}
