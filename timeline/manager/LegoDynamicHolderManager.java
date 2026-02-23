package com.xunmeng.pinduoduo.timeline.manager;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager;
import com.xunmeng.pinduoduo.ui.widget.IconFontUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LegoDynamicHolderManager {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        Activity a();

        void b(String str, boolean z);

        String c(String str);

        JSONObject d(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f23476a;

        static {
            int[] iArr = new int[PxqLegoAction.values().length];
            f23476a = iArr;
            try {
                iArr[PxqLegoAction.SHOW_TOAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23476a[PxqLegoAction.REMOVE_CURRENT_CELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23476a[PxqLegoAction.REMOVE_CURRENT_CELL_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23476a[PxqLegoAction.SHOW_HIGH_LAYER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23476a[PxqLegoAction.GET_NEARBY_MOMENTS_TIMESTAMP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23476a[PxqLegoAction.GET_HOST_PAGE_INFO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum PxqLegoAction {
        SHOW_TOAST(39004),
        REMOVE_CURRENT_CELL(39005),
        REMOVE_CURRENT_CELL_2(39006),
        SHOW_HIGH_LAYER(39007),
        GET_NEARBY_MOMENTS_TIMESTAMP(39008),
        GET_HOST_PAGE_INFO(39009);
        
        private final int code;

        PxqLegoAction(int i) {
            this.code = i;
        }

        public int getCode() {
            return this.code;
        }
    }

    private static void d(Activity activity, Object obj) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eM", "0");
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                long j = jSONObject.getLong("type");
                String string = jSONObject.getString("message");
                if (!TextUtils.isEmpty(string)) {
                    if (j == 0) {
                        ActivityToastUtil.showActivityToast(activity, string);
                        PLog.logI("LegoDynamicHolderManager", "showActivityToast message = " + string, "0");
                    } else if (j == 1) {
                        com.xunmeng.pinduoduo.amui.toast.a.e(string).v(IconFontUtils.getCommonIconFontDrawable(34.0f, ImString.get(R.string.app_timeline_toast_success_icon), ImString.getString((int) R.color.pdd_res_0x7f060086))).x(activity);
                        PLog.logI("LegoDynamicHolderManager", "AmuiCustomToast message = " + string, "0");
                    }
                }
            }
        } catch (Exception e) {
            PLog.logE("LegoDynamicHolderManager", "sendToast 39004 e = " + e, "0");
        }
    }

    private static void e(Object obj, boolean z, a aVar) {
        try {
            if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                String str = (String) obj;
                PLog.logI("LegoDynamicHolderManager", "removeCurrentCell useActivityId = " + z + ", key = " + str, "0");
                aVar.b(str, z);
            }
        } catch (Exception e) {
            PLog.logE("LegoDynamicHolderManager", "removeCurrentCell useActivityId " + z + ", e = " + e, "0");
        }
    }

    private static void f(Activity activity, Object obj) {
        boolean z;
        boolean z2;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fh", "0");
        try {
            if (obj instanceof JSONObject) {
                JSONObject optJSONObject = ((JSONObject) obj).optJSONObject("model");
                PLog.logI("LegoDynamicHolderManager", "showHighLayer model = " + optJSONObject, "0");
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                    String optString2 = optJSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                    int optInt = optJSONObject.optInt("display_type", 0);
                    int optInt2 = optJSONObject.optInt("block_loading", 0);
                    String optString3 = optJSONObject.optString("name");
                    int optInt3 = optJSONObject.optInt("delay_loading_ui_time", 0);
                    if (!TextUtils.isEmpty(optString)) {
                        if (optInt == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (optInt2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bj.g(activity, optString, "LegoDynamicHolderManager", optString2, z, z2, optString3, optInt3, null, null);
                    }
                }
            }
        } catch (Exception e) {
            PLog.logE("LegoDynamicHolderManager", "showHighLayer 39007 e = " + e, "0");
        }
    }

    private static String g(Object obj, a aVar) {
        try {
            if (!(obj instanceof String) || TextUtils.isEmpty((String) obj)) {
                return null;
            }
            String str = (String) obj;
            PLog.logI("LegoDynamicHolderManager", "getNearbyMomentsTimestamp , key = " + str, "0");
            return aVar.c(str);
        } catch (Exception unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075fn", "0");
            return null;
        }
    }

    private static JSONObject h(Object obj, a aVar) {
        try {
            if (!(obj instanceof String) || TextUtils.isEmpty((String) obj)) {
                return null;
            }
            String str = (String) obj;
            PLog.logI("LegoDynamicHolderManager", "getHostPageInfo , key = " + str, "0");
            return aVar.d(str);
        } catch (Exception unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075fo", "0");
            return null;
        }
    }

    public static com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> a(ViewGroup viewGroup, final a aVar) {
        PxqLegoAction[] values;
        com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> Z = com.xunmeng.pinduoduo.app_dynamic_view.f.b.Z(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        for (final PxqLegoAction pxqLegoAction : PxqLegoAction.values()) {
            Z.ai(pxqLegoAction.code, new com.xunmeng.pinduoduo.lego.service.a(pxqLegoAction, aVar) { // from class: com.xunmeng.pinduoduo.timeline.manager.b
                private final LegoDynamicHolderManager.PxqLegoAction b;
                private final LegoDynamicHolderManager.a c;

                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List list, Context context) {
                    Object c;
                    c = LegoDynamicHolderManager.c(this.b, this.c, list);
                    return c;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = pxqLegoAction;
                    this.c = aVar;
                }
            });
        }
        return Z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object c(PxqLegoAction pxqLegoAction, a aVar, List<Object> list) {
        Activity a2 = aVar.a();
        if (a2 != null && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f23476a, pxqLegoAction.ordinal())) {
                case 1:
                    d(a2, y);
                    break;
                case 2:
                    e(y, true, aVar);
                    break;
                case 3:
                    e(y, false, aVar);
                    break;
                case 4:
                    f(a2, y);
                    break;
                case 5:
                    return g(y, aVar);
                case 6:
                    return h(y, aVar);
            }
            return null;
        }
        PLog.logI("LegoDynamicHolderManager", "handleLegoAction return, legoAction = " + pxqLegoAction.code, "0");
        return null;
    }
}
