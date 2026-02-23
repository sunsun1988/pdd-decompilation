package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.HttpTextView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.MergeForwardInfo;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bw extends BaseShareViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public View.OnClickListener f14117a;
    private HttpTextView f;
    private HttpTextView g;
    private ConstraintLayout h;
    private String i;
    private String j;
    private Context k;

    public void b(Message message, MergeForwardInfo mergeForwardInfo, String str, String str2, int i) {
        LstMessage lstMessage;
        String str3;
        if (mergeForwardInfo == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073hl", "0");
            return;
        }
        this.i = str2;
        this.j = str;
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.d(this.f, mergeForwardInfo.getTitle());
        StringBuilder sb = new StringBuilder();
        final List<LstMessage> msg_list = mergeForwardInfo.getMsg_list();
        if (msg_list != null) {
            int i2 = 0;
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(msg_list); i3++) {
                String a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.helper.a.a((LstMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(msg_list, i3));
                if (a2 != null) {
                    str3 = a2.replaceAll("\\n", " ");
                } else {
                    str3 = com.pushsdk.a.d;
                }
                String str4 = M(mergeForwardInfo, lstMessage.getFrom().getUid(), lstMessage) + ": " + str3;
                sb.append(str4);
                float measureText = this.g.getPaint().measureText(str4);
                int i4 = 1;
                while (i4 < 5 && measureText > L() * i4) {
                    i4++;
                }
                if (i3 != com.xunmeng.pinduoduo.aop_defensor.l.u(msg_list) - 1 && i3 != 3) {
                    sb.append("\n");
                }
                i2 += i4;
                if (i3 == 3) {
                    break;
                }
            }
            HttpTextView httpTextView = this.g;
            if (i2 > 3) {
                i2 = 4;
            }
            httpTextView.setLines(i2);
        } else {
            sb.append("聊天记录");
        }
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.d(this.g, sb.toString());
        y(this.h, message, i);
        this.h.setOnClickListener(new View.OnClickListener(this, msg_list) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bx

            /* renamed from: a  reason: collision with root package name */
            private final bw f14118a;
            private final List b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14118a.e(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14118a = this;
                this.b = msg_list;
            }
        });
    }

    private int L() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_merge_message_new_max_width_6040", true)) {
            return com.xunmeng.pinduoduo.chat.foundation.utils.c.b(this.k) - ScreenUtil.dip2px(24.0f);
        }
        return ScreenUtil.dip2px(234.0f);
    }

    private String M(MergeForwardInfo mergeForwardInfo, String str, final LstMessage lstMessage) {
        String nickname;
        List k;
        if (mergeForwardInfo.getUser_list() != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mergeForwardInfo.getUser_list());
            while (V.hasNext()) {
                MergeForwardInfo.UserInfo userInfo = (MergeForwardInfo.UserInfo) V.next();
                if (TextUtils.equals(userInfo.getUid(), str)) {
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_merge_use_service_name_6040", true) && lstMessage.getCs_type() == LstMessage.Constant.CS_TYPE_MANUAL && !com.xunmeng.pinduoduo.chat.foundation.utils.z.d()) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(userInfo.getCs_list()).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(lstMessage) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.by

                            /* renamed from: a  reason: collision with root package name */
                            private final LstMessage f14119a;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                            public boolean test(Object obj) {
                                boolean equals;
                                equals = TextUtils.equals(((MergeForwardInfo.MallServiceInfo) obj).uid, this.f14119a.getFrom().getCs_uid());
                                return equals;
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f14119a = lstMessage;
                            }
                        }).k()) > 0) {
                            nickname = userInfo.getNickname() + "・" + ((MergeForwardInfo.MallServiceInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0)).nickname;
                            return nickname;
                        }
                    }
                    nickname = userInfo.getNickname();
                    return nickname;
                }
            }
            return com.pushsdk.a.d;
        } else if (TextUtils.equals(str, this.i)) {
            return com.aimi.android.common.auth.b.v();
        } else {
            Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.j).l(str);
            if (l == null) {
                return com.pushsdk.a.d;
            }
            return l.getNickName();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(List list, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.f14117a.onClick(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        super.u(view, i);
        this.k = view.getContext();
        this.h = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090df0);
        this.f = (HttpTextView) view.findViewById(R.id.tv_title);
        this.g = (HttpTextView) view.findViewById(R.id.tv_content);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_merge_fix_render_6050", true) && com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.a.b()) {
            this.g.setLayerType(2, null);
        }
        c(view.findViewById(R.id.tv_title), i);
        c(view.findViewById(R.id.tv_content), i);
        c(view.findViewById(R.id.pdd_res_0x7f0905ce), i);
        c(view.findViewById(R.id.pdd_res_0x7f091760), i);
    }

    public void c(View view, int i) {
    }
}
