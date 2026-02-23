package com.xunmeng.pinduoduo.order.utils;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.ReasonEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static int af(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 3;
            if (i != 2) {
                if (i == 3) {
                    return 4;
                }
                if (i == 4) {
                    return 5;
                }
                if (i == 5) {
                    return 2;
                }
                return 0;
            }
        }
        return i2;
    }

    public static boolean av(String str, Context context) {
        if (context == null) {
            return false;
        }
        String versionName = VersionUtils.getVersionName(context);
        return VersionUtils.versionCompare(str, versionName) || TextUtils.equals(str, versionName);
    }

    public static void aw(boolean z, int i, com.xunmeng.pinduoduo.order.entity.k kVar, com.xunmeng.pinduoduo.order.view.d dVar) {
        if (z) {
            if (kVar == null) {
                dVar.p(i, null, 3);
            } else if (kVar.b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(kVar.b) != 0) {
                dVar.p(i, kVar, 1);
            } else {
                dVar.p(i, kVar, 2);
            }
        } else if (kVar != null && kVar.b != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(kVar.b) == 0) {
                dVar.p(i, kVar, 5);
            } else {
                dVar.p(i, kVar, 4);
            }
        } else {
            dVar.p(i, null, 6);
        }
    }

    public static String A() {
        return ad() + "/api/aristotle/search_recommends";
    }

    public static String B() {
        return ad() + "/api/express/track/latest";
    }

    public static String C(String str) {
        return ad() + "/api/vancouver/direct_auto_confirm_group?group_order_id=" + str;
    }

    public static String D(String str) {
        return ad() + "/api/robot/order/precheck/receipt?page_sn=" + str;
    }

    public static String E() {
        return ad() + "/api/robot/order/precheck/batch/receipt?source=APP_ORDER_LIST";
    }

    public static String F() {
        return ad() + "/api/robot/order/batch/receipt?source=APP_ORDER_LIST";
    }

    public static String G(String str, boolean z) {
        String str2 = ad() + "/order/" + str + "/cancel";
        if (z) {
            return str2 + "?cancel_type=1";
        }
        return str2;
    }

    public static String H(int i, int i2) {
        return ad() + "/rec_order_list?offset=" + i + "&count=" + i2 + "&pdduid=" + com.aimi.android.common.auth.b.g();
    }

    public static String I(String str) {
        return ad() + "/api/aristotle/pay_check?order_sn=" + str;
    }

    public static String J() {
        return ad() + "/api/plymouth/take_repurchase_coupon";
    }

    public static String L(String str, boolean z) {
        return ad() + "/order/" + str + "/delete?anonymous=" + z;
    }

    public static String M() {
        return ad() + "/api/debye/delete_parent_order";
    }

    public static String N(String str) {
        return ad() + "/order/" + str + "/urge?source=APP_ORDER_LIST";
    }

    public static String O(String str) {
        return ad() + "/order/" + str + "/extention?pdduid=" + com.aimi.android.common.auth.b.g();
    }

    public static String P(String str) {
        return "/friend_pay.html?order_sn=" + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String Q(String str) {
        return "/group7.html?group_order_id=" + str + "&ts=" + System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String R(String str, String str2) {
        StringBuilder sb;
        String str3;
        if (str2.contains("?")) {
            sb = new StringBuilder();
            sb.append("/");
            sb.append(str2);
            str3 = "&group_order_id=";
        } else {
            sb = new StringBuilder();
            sb.append("/");
            sb.append(str2);
            str3 = "?group_order_id=";
        }
        sb.append(str3);
        sb.append(str);
        sb.append("&ts=");
        sb.append(System.currentTimeMillis());
        return sb.toString();
    }

    public static String T() {
        return ad() + "/api/vancouver/direct_auto_close_group";
    }

    public static String V() {
        return ad() + "/api/wizard/month/broker/general/mark";
    }

    public static String W() {
        return ad() + "/api/engels/review/my/review/info";
    }

    public static String X() {
        return ad() + "/api/engels/reviews/require/append";
    }

    public static String Y() {
        return ad() + "/api/aristotle/unrated_order_for_unreceived_tab";
    }

    public static String Z() {
        return ad() + "/api/icon/query_top_icon_entry";
    }

    private static SpannableString aH(ClickableSpan clickableSpan, String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(str2);
        if (clickableSpan != null && indexOf >= 0) {
            spannableString.setSpan(new ForegroundColorSpan(-9389830), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf, 33);
            spannableString.setSpan(clickableSpan, indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf, 33);
        }
        return spannableString;
    }

    private static String aI(long j) {
        if (j < 10) {
            return "0" + j;
        }
        return j + com.pushsdk.a.d;
    }

    public static String aa() {
        return ad() + "/api/asm/price_matching/apply";
    }

    public static String ab() {
        return ad() + "/api/aristotle/cancel_grouping_order_popup";
    }

    public static String ac(String str) {
        return ad() + str;
    }

    public static int ae(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 5;
                if (i != 2) {
                    if (i == 3) {
                        return 2;
                    }
                    if (i == 4) {
                        return 3;
                    }
                    if (i == 5) {
                        return 4;
                    }
                    return -1;
                }
            }
            return i2;
        }
        return 0;
    }

    public static String ag(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return i != 5 ? com.pushsdk.a.d : "grouping";
                        }
                        return com.pushsdk.a.d + "unrated";
                    }
                    return com.pushsdk.a.d + "unreceived";
                }
                return "unshipping";
            }
            return "unpaidV2";
        }
        return "all";
    }

    public static String ah(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return com.pushsdk.a.d;
                            }
                            return "unrated";
                        }
                        return "unreceived";
                    }
                    return "unshipping";
                }
                return "grouping";
            }
            return "unpaid";
        }
        return "all";
    }

    public static List<String> ai() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(ImString.get(R.string.app_order_tab_all));
        arrayList.add(ImString.get(R.string.app_order_tab_unpaid));
        arrayList.add(ImString.get(R.string.app_order_tab_grouping));
        arrayList.add(ImString.get(R.string.app_order_tab_unshipping));
        arrayList.add(ImString.get(R.string.app_order_tab_unreceived));
        arrayList.add(ImString.get(R.string.app_order_tab_comment));
        return arrayList;
    }

    public static List<ReasonEntity> aj() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new ReasonEntity("error_address", ImString.get(R.string.app_order_reason_address)));
        arrayList.add(new ReasonEntity("password_forgotten_or_insufficient_account_balance", ImString.get(R.string.app_order_reason_forget_or_insufficient)));
        arrayList.add(new ReasonEntity("error_payment", ImString.get(R.string.app_order_reason_payment)));
        arrayList.add(new ReasonEntity("will_not_buy", ImString.get(R.string.app_order_reason_not_buy)));
        arrayList.add(new ReasonEntity("others", ImString.get(R.string.app_order_reason_others)));
        return arrayList;
    }

    public static int ak(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return -1;
                            }
                            return 99656;
                        }
                        return 99657;
                    }
                    return 99658;
                }
                return 99659;
            }
            return 99660;
        }
        return 99661;
    }

    public static String ar(long j, String str) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = j2 / 60;
        return str.replace("${SS}", aI(j3)).replace("${MM}", aI(j4 % 60)).replace("${HH}", aI(j4 / 60));
    }

    public static String as(String str) {
        if (!str.startsWith("/")) {
            return "/" + str;
        }
        return str;
    }

    public static String at(JSONObject jSONObject, String str) {
        return au(jSONObject, str, com.pushsdk.a.d);
    }

    public static boolean ay(long j) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(BotDateUtil.FORMAT_DATE);
        return com.xunmeng.pinduoduo.aop_defensor.l.R(simpleDateFormat.format(date), simpleDateFormat.format(new Date()));
    }

    public static String az(String str) {
        return "grp_gift_group.html?page_from=1&launch_type=highlayer&group_order_id=" + str;
    }

    public static String q() {
        return ad() + "/api/aristotle/order_list_v3";
    }

    public static String r() {
        return ad() + "/api/aristotle/order_list_v4";
    }

    public static String s() {
        return ad() + "/api/aristotle/order_list_search_v4";
    }

    public static String t() {
        return ad() + "/api/selene/expert/order/review/expert/task/invite";
    }

    public static String u() {
        return ad() + "/api/buffon/kayle/promotion/send/bank/reduction";
    }

    public static String v() {
        return ad() + "/api/social/share/order/goods/query/snap/info";
    }

    public static String w() {
        return ad() + "/api/social/share/order/goods/share";
    }

    public static String U(int i, Context context) {
        if (m()) {
            return ad() + "/api/aristotle/query_order_list_tabs_element?type=" + ag(i) + "&width=" + ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(context));
        }
        return ad() + "/api/aristotle/query_order_list_tabs_element?type=" + ag(i);
    }

    public static boolean a() {
        return com.aimi.android.common.auth.b.S();
    }

    public static String ad() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }

    public static SpannableString al(ClickableSpan clickableSpan) {
        return aH(clickableSpan, ImString.get(R.string.app_order_empty_desc_direct_text_change_account), ImString.get(R.string.app_order_empty_desc_change_account));
    }

    public static SpannableString am(ClickableSpan clickableSpan) {
        return aH(clickableSpan, ImString.get(R.string.app_order_empty_desc_direct_text_change_account_search), ImString.get(R.string.app_order_empty_desc_change_account));
    }

    public static SpannableString an(ClickableSpan clickableSpan, ClickableSpan clickableSpan2) {
        String str = ImString.get(R.string.app_order_empty_desc_all_or_change_account);
        String str2 = ImString.get(R.string.app_order_empty_desc_look_all);
        String str3 = ImString.get(R.string.app_order_empty_desc_change_account);
        SpannableString spannableString = new SpannableString(str);
        if (clickableSpan != null) {
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new ForegroundColorSpan(-9389830), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf, 33);
            spannableString.setSpan(clickableSpan, indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf, 33);
        }
        if (clickableSpan2 != null) {
            int indexOf2 = str.indexOf(str3);
            spannableString.setSpan(new ForegroundColorSpan(-9389830), indexOf2, com.xunmeng.pinduoduo.aop_defensor.l.m(str3) + indexOf2, 33);
            spannableString.setSpan(clickableSpan2, indexOf2, com.xunmeng.pinduoduo.aop_defensor.l.m(str3) + indexOf2, 33);
        }
        return spannableString;
    }

    public static int ao() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("order.page_size", GalerieService.APPID_OTHERS), 10);
    }

    public static int ap() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("order.min_load_more_size", GalerieService.APPID_OTHERS), 10);
    }

    public static int aq() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("order.param_goods_id_size", "20"), 20);
    }

    public static String au(JSONObject jSONObject, String str, String str2) {
        if (!jSONObject.isNull(str)) {
            return jSONObject.optString(str, str2);
        }
        return com.pushsdk.a.d;
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_order_more_dialog_lego_6050", true);
    }

    public static boolean c() {
        return AbTest.instance().isFlowControl("ab_order_paying_error_code_6140", false);
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("ab_order_urged_order_6140", true);
    }

    public static boolean e() {
        return AbTest.instance().isFlowControl("ab_order_show_more_btn_6160", true);
    }

    public static boolean f() {
        return AbTest.instance().isFlowControl("ab_order_delete_max_limited_value_6160", true);
    }

    public static boolean g() {
        return AbTest.instance().isFlowControl("ab_order_cancel_order_lego_dialog_6180", true);
    }

    public static boolean h() {
        return AbTest.instance().isFlowControl("ab_order_limit_load_more_6180", true);
    }

    public static boolean i() {
        return AbTest.instance().isFlowControl("ab_order_use_last_request_6180", true);
    }

    public static boolean j() {
        return AbTest.instance().isFlowControl("ab_order_fix_invoice_icon_6190", true);
    }

    public static boolean k() {
        return AbTest.instance().isFlowControl("ab_order_cache_query_tab_element_6230", true);
    }

    public static boolean l() {
        return AbTest.instance().isFlowControl("ab_order_handle_error_response_6270", true);
    }

    public static boolean m() {
        return AbTest.instance().isFlowControl("ab_order_add_width_param_6310", true);
    }

    public static boolean n() {
        return AbTest.instance().isFlowControl("ab_order_expert_task_invite_6320", true);
    }

    public static boolean o() {
        return AbTest.instance().isFlowControl("ab_order_flexible_screen_6360", true);
    }

    public static boolean p() {
        return AbTest.instance().isFlowControl("ab_order_fix_get_context_6370", true);
    }

    public static String x() {
        return Configuration.getInstance().getConfiguration("order.str_detail", "order.html");
    }

    public static String y() {
        return Configuration.getInstance().getConfiguration("order.str_re_login", ImString.getString((int) R.string.app_order_relogin_string));
    }

    public static String z() {
        return Configuration.getInstance().getConfiguration("order.str_repurchase_toast_delay", "1500");
    }

    public static String K() {
        return "mkt_bargain_list.html?src=order&campaign=bargain&cid=success_order";
    }

    public static String S() {
        return "direct_pay_settings.html";
    }

    public static String aA() {
        return "confirm_order.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fconfirm_ship&lego_type=v8&review_source=1";
    }

    public static String aB() {
        return "sell_out_alert.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fsell_out_alert&lego_type=v8&review_source=1";
    }

    public static String aC() {
        return "popover_view.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fpopover_view&lego_type=v8&review_source=1&rp=0";
    }

    public static String aD() {
        return "cancel_grouping_order_popup_view.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fcancel_grouping_order_popup_view&lego_type=v8&review_source=1";
    }

    public static String aE() {
        return "cancel_order_reason_dialog.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fcancel_order_reason_dialog&lego_type=v8&review_source=1";
    }

    public static String aF() {
        return "my_evaluation_cash_return_layer_view.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order_v2/get_config/my_evaluation_cash_return_layer_view&lego_type=v8&rp=0";
    }

    public static String aG() {
        return "confirm_register_usefirst.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order_v2/get_config/confirm_register_usefirst&lego_type=v8&rp=0";
    }

    public static String ax() {
        return "https://commimg.pddpic.com/upload/personal/b6a5b27c-fb7d-44d9-a633-e61de73eb386.png.slim.png";
    }
}
