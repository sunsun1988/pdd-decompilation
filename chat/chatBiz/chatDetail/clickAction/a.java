package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.Cdo;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.MentionUsersClickAction;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ag;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ai;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.aj;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.am;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.an;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ao;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.as;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.at;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.au;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.av;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.aw;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ax;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ay;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.az;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ba;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bd;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bl;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bp;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.br;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ck;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cr;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cs;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ct;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cu;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.cv;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dc;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dj;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dk;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dl;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dn;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dp;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ds;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dw;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dx;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dy;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dz;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ec;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ed;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ee;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.eh;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static final Map<String, Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e>> e = new HashMap<String, Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e>>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.ClickActionFactory$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put("pop_confirm", bl.class);
            put("sync_card", dz.class);
            put("call_phone_num", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ac.class);
            put("send_text_message", ds.class);
            put("update_app", ed.class);
            put("tracking_record", ec.class);
            put(ErrorPayload.STYLE_ALERT, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.c.class);
            put("show_toast", dy.class);
            put("batch_action", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.z.class);
            put("seq_action", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.z.class);
            put("navigate", ay.class);
            put("pop_sku", cs.class);
            put("pop_coupon_list", bp.class);
            put("show_highlayer", dw.class);
            put("pop_lego_half_overlay", as.class);
            put("pop_lego_half_layer", at.class);
            put("pop_lego_half_float_layer", au.class);
            put("pop_sku_layer", cs.class);
            put("pop_sku_layer_fast_pay", ct.class);
            put("open_lego_page", az.class);
            put("business_track_action", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.a.b.class);
            put("send_cmd_hide", dj.class);
            put("pop_phone_update", cr.class);
            put("send_cmd", dc.class);
            put("automatic_coupon_navigate", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.d.class);
            put("account_fill", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.a.class);
            put("send_faq", dk.class);
            put("send_message", dp.class);
            put("find_order", an.class);
            put("common_lists", ai.class);
            put("close_chat", ag.class);
            put("pop_float_layer", br.class);
            put("pop_float_layer_v2", br.class);
            put("pop_phone_call", ck.class);
            put("common_order_list", aj.class);
            put("get_coupon", ao.class);
            put("multi_coupon", ax.class);
            put("options_popup", ba.class);
            put("voice_call", ee.class);
            put("voip_call", eh.class);
            put("parrot_lego_action", bd.class);
            put("media_call", aw.class);
            put("show_input_box", dx.class);
            put("callback", av.class);
            put("send_logistics_faq", dn.class);
            put("send_logistics_command", dl.class);
            put("send_logistics_message", Cdo.class);
            put("call_logistics", com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.aa.class);
            put("check_red_envelope", cv.class);
            put("questions_options", cu.class);
            put("mention_users", MentionUsersClickAction.class);
            put("pop_cashier", am.class);
            put("flash_refund_repay", am.class);
            put("patient_fill", am.class);
            put("patient_update", am.class);
            put("pop_payment", am.class);
        }
    };

    public static com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e b(ClickAction clickAction) {
        Class cls = (Class) com.xunmeng.pinduoduo.aop_defensor.l.h(e, clickAction.getName());
        if (cls == null) {
            return new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e();
        }
        return (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(clickAction), cls);
    }

    public static boolean c(String str) {
        return e.containsKey(str);
    }

    public static void d(List<RichTextItem> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                RichTextItem richTextItem = (RichTextItem) V.next();
                if (richTextItem == null) {
                    V.remove();
                } else if (!c(richTextItem.getClick_action().getName())) {
                    V.remove();
                }
            }
        }
    }

    public static void a(String str, Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e> cls) {
        if (!TextUtils.isEmpty(str) && cls != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(e, str, cls);
        }
    }
}
