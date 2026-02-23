package com.xunmeng.pinduoduo.goods.navigation.bottom;

import android.content.Context;
import android.content.DialogInterface;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.j.a.t;
import com.xunmeng.pinduoduo.goods.model.ag;
import com.xunmeng.pinduoduo.goods.navigation.a.a;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.util.an;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private final ProductDetailFragment h;
    private final com.xunmeng.pinduoduo.goods.navigation.bottom.a i;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a();
    }

    private void k(com.xunmeng.pinduoduo.goods.model.m mVar, boolean z) {
        l(mVar, null, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(a.C0670a c0670a) {
        c0670a.r = 1;
        a.C0670a x = c0670a.x();
        if (x != null) {
            this.i.bindSelectBackup(x);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(com.xunmeng.pinduoduo.goods.model.m mVar, Context context, IDialog iDialog, View view) {
        if (mVar != null) {
            an.b("goods_refresh_lego_action", mVar.u());
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(4672459).n().p();
        iDialog.dismiss();
    }

    private void j(final a.C0670a c0670a, final com.xunmeng.pinduoduo.goods.model.m mVar) {
        boolean z;
        a.C0670a c0670a2;
        if (!n.b(this.h)) {
            return;
        }
        GoodsResponse a2 = ab.a(mVar);
        if (mVar != null && a2 != null) {
            Context context = this.h.getContext();
            if (c0670a.r == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c0670a2 = c0670a.x();
            } else {
                c0670a2 = c0670a;
            }
            if (c0670a2 == null) {
                return;
            }
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(context, c0670a2.s);
            if (a2.getGroupNumFull() == 1) {
                ActivityToastUtil.showActivityToast(this.h.getActivity(), ImString.get(R.string.goods_detail_spike_group_num_full_toast));
                return;
            }
            List<GroupEntity> group = a2.getGroup();
            if (group != null && com.xunmeng.pinduoduo.aop_defensor.l.u(group) != 0) {
                Collections.sort(group);
                int i = ag.i(p.c(TimeStamp.getRealLocalTime()) / 1000, ((GroupEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(group, com.xunmeng.pinduoduo.aop_defensor.l.u(group) - 1)).getStart_time(), ((GroupEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(group, com.xunmeng.pinduoduo.aop_defensor.l.u(group) - 1)).getEnd_time());
                if (i == 1) {
                    if (z) {
                        ActivityToastUtil.showActivityToast(this.h.getActivity(), ImString.get(R.string.goods_detail_spike_notified_remote));
                        return;
                    } else if (context != null) {
                        if (PermissionManager.hasNotificationPermission(context)) {
                            b(c0670a, mVar);
                            return;
                        } else {
                            PermissionManager.requestNotificationPermission(context, new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.c.1
                                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                                public void onFailedCallBack() {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ee", "0");
                                }

                                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                                public void onSuccessCallBack() {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073DV", "0");
                                    c.this.b(c0670a, mVar);
                                }
                            });
                            return;
                        }
                    } else {
                        return;
                    }
                }
                Logger.logI("NewBottomAction", "[onClickSpike], spike = " + i, "0");
                if (mVar.e()) {
                    k(mVar, false);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ed", "0");
                }
            }
        }
    }

    private void l(com.xunmeng.pinduoduo.goods.model.m mVar, a.C0670a c0670a, boolean z) {
        String str;
        if (!n.b(this.h)) {
            return;
        }
        com.xunmeng.pinduoduo.goods.bottom.a.a(this.h, 1);
        com.xunmeng.pinduoduo.goods.model.ag agVar = mVar.P;
        if (agVar != null) {
            PostcardExt X = this.h.X();
            if (X != null) {
                str = X.getGroupOrderId();
            } else {
                str = com.pushsdk.a.d;
            }
            GoodsDetailTransitionExt goodsDetailTransitionExt = new GoodsDetailTransitionExt(z, false);
            if (c0670a != null) {
                JsonElement jsonElement = c0670a.i;
                Map<String, String> n = n(jsonElement);
                if (n != null) {
                    goodsDetailTransitionExt.putAllPassMap(n);
                }
                String m = m(jsonElement);
                if (!TextUtils.isEmpty(m)) {
                    str = m;
                }
            }
            agVar.j(ag.b.k(2).o(goodsDetailTransitionExt).l(str).m(X));
        }
    }

    private String m(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            JsonElement jsonElement2 = ((JsonObject) jsonElement).get("selected_group");
            if (jsonElement2 instanceof JsonObject) {
                JsonElement jsonElement3 = ((JsonObject) jsonElement2).get("group_order_id");
                if (jsonElement3 instanceof com.google.gson.l) {
                    return jsonElement3.getAsString();
                }
                return null;
            }
            return null;
        }
        return null;
    }

    private Map<String, String> n(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            JsonElement jsonElement2 = ((JsonObject) jsonElement).get("sku_ext_properties");
            HashMap hashMap = new HashMap();
            if (jsonElement2 instanceof JsonObject) {
                for (Map.Entry<String, JsonElement> entry : ((JsonObject) jsonElement2).entrySet()) {
                    String key = entry.getKey();
                    JsonElement value = entry.getValue();
                    if (value != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, value.toString());
                    }
                }
                return hashMap;
            }
            return null;
        }
        return null;
    }

    public void b(final a.C0670a c0670a, com.xunmeng.pinduoduo.goods.model.m mVar) {
        new com.xunmeng.pinduoduo.goods.n.b(this.h, new a(this, c0670a) { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.h
            private final c b;
            private final a.C0670a c;

            @Override // com.xunmeng.pinduoduo.goods.navigation.bottom.c.a
            public void a() {
                this.b.c(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c0670a;
            }
        }).c(mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, a.C0670a c0670a, int i, Object obj) {
        if (i == 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("add", str)) {
                c0670a.r = 1;
                c0670a = c0670a.x();
            } else {
                c0670a.r = 0;
            }
            if (c0670a != null) {
                this.i.bindSelectBackup(c0670a);
            }
        }
    }

    public c(ProductDetailFragment productDetailFragment, com.xunmeng.pinduoduo.goods.navigation.bottom.a aVar) {
        this.h = productDetailFragment;
        this.i = aVar;
    }

    public void a(final Context context, final a.C0670a c0670a, final com.xunmeng.pinduoduo.goods.model.m mVar) {
        a.C0670a c0670a2;
        t.a b;
        String str;
        a.C0670a c0670a3;
        if (!n.a(context)) {
            return;
        }
        if (c0670a.r == 1) {
            c0670a2 = c0670a.x();
        } else {
            c0670a2 = null;
        }
        if (c0670a2 == null) {
            c0670a2 = c0670a;
        }
        String str2 = c0670a2.h;
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            Logger.logI("NewBottomAction", "onClick, action = " + str2 + ", actionData = " + c0670a2.i, "0");
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str2)) {
                case -1913642710:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "showToast")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1155994652:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "clickUnregister")) {
                        c = 3;
                        break;
                    }
                    break;
                case -962628131:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "directBuy")) {
                        c = 6;
                        break;
                    }
                    break;
                case -941919125:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "addReservation")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -931548142:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "localGroupBuy")) {
                        c = 4;
                        break;
                    }
                    break;
                case -114411225:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "waitForRefresh")) {
                        c = 2;
                        break;
                    }
                    break;
                case 461519016:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "removeReservation")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 506334087:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "groupBuy")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1164631243:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "limitBuy")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1609131596:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "inviteFriends")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    t tVar = new t();
                    JsonElement jsonElement = c0670a2.i;
                    if (jsonElement != null && (b = tVar.b(jsonElement)) != null) {
                        tVar.c(context, b, null);
                        break;
                    }
                    break;
                case 1:
                    if (mVar != null) {
                        mVar.aj().f();
                        break;
                    }
                    break;
                case 2:
                    JsonElement jsonElement2 = c0670a2.i;
                    if (jsonElement2 != null) {
                        String i = com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement2, ErrorPayload.STYLE_ALERT);
                        String i2 = com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement2, "cancel");
                        if (!TextUtils.isEmpty(i) && !TextUtils.isEmpty(i2)) {
                            DialogHelper.showContentWithBottomBtn((FragmentActivity) context, true, i, i2, new IDialog.OnClickListener(mVar, context) { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.d

                                /* renamed from: a  reason: collision with root package name */
                                private final com.xunmeng.pinduoduo.goods.model.m f16102a;
                                private final Context b;

                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                                public void onClick(IDialog iDialog, View view) {
                                    c.g(this.f16102a, this.b, iDialog, view);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f16102a = mVar;
                                    this.b = context;
                                }
                            }, new IDialog.OnCreateViewListener(context) { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.e

                                /* renamed from: a  reason: collision with root package name */
                                private final Context f16103a;

                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                                public void onCreateView(IDialog iDialog, View view) {
                                    com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16103a).b(4672459).o().p();
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f16103a = context;
                                }

                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                                public void onCloseBtnClick(IDialog iDialog, View view) {
                                    com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
                                }
                            }, f.f16104a);
                            break;
                        }
                    }
                    break;
                case 3:
                    j(c0670a, mVar);
                    return;
                case 4:
                case 5:
                    if (mVar != null) {
                        l(mVar, c0670a, false);
                        break;
                    }
                    break;
                case 6:
                    if (mVar != null) {
                        if (com.xunmeng.pinduoduo.goods.util.j.cp()) {
                            l(mVar, c0670a, true);
                            break;
                        } else {
                            k(mVar, true);
                            break;
                        }
                    }
                    break;
                case 7:
                    if (!n.b(this.h)) {
                        return;
                    }
                    String i3 = com.xunmeng.pinduoduo.basekit.util.l.i(c0670a2.i, "group_order_id");
                    if (!TextUtils.isEmpty(i3)) {
                        GoodsResponse a2 = ab.a(mVar);
                        if (mVar != null && a2 != null) {
                            int event_type = a2.getEvent_type();
                            Logger.logI("NewBottomAction", "INVITE_FRIENDS, groupOrderIdString = " + i3 + ", eventType = " + event_type, "0");
                            RouterService.getInstance().go(context, com.xunmeng.pinduoduo.goods.util.ag.E(i3, event_type), null);
                            break;
                        } else {
                            return;
                        }
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073DW", "0");
                        if (com.xunmeng.pinduoduo.goods.util.j.R()) {
                            com.xunmeng.pinduoduo.goods.m.a.c.a(54200, "group_order_id is empty", "useButtonData.getClickAction() = " + c0670a2.h);
                            break;
                        }
                    }
                    break;
                case '\b':
                case '\t':
                    if (c0670a.r == 1) {
                        c0670a3 = c0670a.x();
                        str = "remove";
                    } else {
                        str = "add";
                        c0670a3 = c0670a;
                    }
                    final String str3 = str;
                    if (c0670a3 == null) {
                        return;
                    }
                    JsonElement jsonElement3 = c0670a3.i;
                    long p = com.xunmeng.pinduoduo.basekit.util.l.p(jsonElement3, "start_time") * 1000;
                    long c2 = p - p.c(TimeStamp.getRealLocalTime());
                    if (p != 0) {
                        if (c2 <= 0) {
                            ActivityToastUtil.showActivityToast(n.c(context), com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement3, "start_toast"));
                            return;
                        } else if (c2 < 180000) {
                            ActivityToastUtil.showActivityToast(n.c(context), com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement3, "wait_toast"));
                            return;
                        }
                    }
                    new com.xunmeng.pinduoduo.goods.t.a().b(context, str3, String.valueOf(com.xunmeng.pinduoduo.basekit.util.l.h(jsonElement3, "params")), com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement3, "want_buy_tip"), new ICommonCallBack(this, str3, c0670a) { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.g

                        /* renamed from: a  reason: collision with root package name */
                        private final c f16105a;
                        private final String b;
                        private final a.C0670a c;

                        @Override // com.aimi.android.common.callback.ICommonCallBack
                        public void invoke(int i4, Object obj) {
                            this.f16105a.d(this.b, this.c, i4, obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16105a = this;
                            this.b = str3;
                            this.c = c0670a;
                        }
                    });
                    com.xunmeng.pinduoduo.goods.dynamic.b.b.f(context, c0670a3.s);
                    return;
            }
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(context, c0670a.s);
            return;
        }
        Logger.logI("NewBottomAction", "processAction(), action = " + str2, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(DialogInterface dialogInterface) {
    }
}
