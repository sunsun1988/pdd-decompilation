package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bd extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't wrap try/catch for region: R(8:6|(1:8)(2:19|(1:21)(6:22|10|11|12|13|14))|9|10|11|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
        com.tencent.mars.xlog.PLog.logE("ParrotLegoDialogClickAction", com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.l.s(r0), "0");
     */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b r12, final com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r13) {
        /*
            r11 = this;
            android.support.v4.app.Fragment r0 = r12.f9893a
            boolean r0 = r0 instanceof com.xunmeng.pinduoduo.base.fragment.PDDFragment
            if (r0 == 0) goto L10
            com.xunmeng.pinduoduo.chat.chatBiz.a.c r0 = new com.xunmeng.pinduoduo.chat.chatBiz.a.c
            android.support.v4.app.Fragment r1 = r12.f9893a
            com.xunmeng.pinduoduo.base.fragment.PDDFragment r1 = (com.xunmeng.pinduoduo.base.fragment.PDDFragment) r1
            r0.<init>(r1)
            goto L11
        L10:
            r0 = 0
        L11:
            r7 = r0
            com.xunmeng.pinduoduo.chat.api.foundation.c r0 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.be.f9914a
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(r7, r0)
            com.google.gson.JsonObject r0 = r11.getParams()
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r0 = com.xunmeng.pinduoduo.chat.api.foundation.m.a.a(r0)
            com.xunmeng.pinduoduo.arch.foundation.a.c r1 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bf.f9915a
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r0 = r0.g(r1)
            com.xunmeng.pinduoduo.arch.foundation.a.c r1 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bg.f9916a
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r0 = r0.g(r1)
            java.lang.Object r0 = r0.b()
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lb6
            java.lang.String r1 = "freight_amount"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            java.lang.String r2 = ""
            if (r1 == 0) goto L45
            java.lang.String r1 = "refund-freight-alert"
        L43:
            r8 = r1
            goto L51
        L45:
            java.lang.String r1 = "reverse_tracking_number"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r1 == 0) goto L50
            java.lang.String r1 = "refund-express-number-alert"
            goto L43
        L50:
            r8 = r2
        L51:
            com.google.gson.JsonObject r4 = new com.google.gson.JsonObject
            r4.<init>()
            java.lang.String r1 = "scene_name"
            r4.addProperty(r1, r0)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = "scene_params"
            com.google.gson.JsonObject r1 = r11.getParams()     // Catch: java.lang.Exception -> L75
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r1 = com.xunmeng.pinduoduo.chat.api.foundation.m.a.a(r1)     // Catch: java.lang.Exception -> L75
            com.xunmeng.pinduoduo.arch.foundation.a.c r3 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bh.f9917a     // Catch: java.lang.Exception -> L75
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r1 = r1.g(r3)     // Catch: java.lang.Exception -> L75
            java.lang.Object r1 = r1.b()     // Catch: java.lang.Exception -> L75
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1     // Catch: java.lang.Exception -> L75
            r4.add(r0, r1)     // Catch: java.lang.Exception -> L75
            goto L90
        L75:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r0 = com.xunmeng.pinduoduo.aop_defensor.l.s(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "ParrotLegoDialogClickAction"
            java.lang.String r2 = "0"
            com.tencent.mars.xlog.PLog.logE(r1, r0, r2)
        L90:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            java.lang.String r1 = "name"
            r0.addProperty(r1, r8)
            java.lang.String r1 = "params"
            r0.add(r1, r4)
            com.xunmeng.pinduoduo.chat.biz.lego.c r9 = new com.xunmeng.pinduoduo.chat.biz.lego.c
            r9.<init>()
            java.lang.String r0 = com.xunmeng.pinduoduo.chat.api.foundation.f.e(r0)
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bd$1 r10 = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bd$1
            r1 = r10
            r2 = r11
            r3 = r8
            r5 = r13
            r6 = r12
            r1.<init>()
            r9.a(r8, r0, r10)
            goto Lc0
        Lb6:
            com.xunmeng.pinduoduo.chat.api.foundation.c r12 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bi.f9918a
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(r7, r12)
            java.lang.String r12 = "参数错误"
            com.aimi.android.common.util.ToastUtil.showCustomToast(r12)
        Lc0:
            r12 = 1
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bd.a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message):boolean");
    }
}
