package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bs implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e, a> {
    private HomePageProps f;
    private com.xunmeng.pinduoduo.api_login.interfaces.j g;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.ViewHolder implements MessageReceiver {

        /* renamed from: a  reason: collision with root package name */
        public Context f10196a;
        TextView b;
        TextView c;
        TextView d;
        private View g;
        private View h;
        private View i;

        private void j() {
            String str;
            int i = com.xunmeng.pinduoduo.chat.foundation.utils.q.f11384a;
            PLog.logI("launchPddIdUnreadCount", "bindDate:" + i, "0");
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            if (i > 0) {
                this.b.setVisibility(0);
                if (i > 10) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, "10+ ");
                    str = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.mall_unlogin_has_unread_message_bottom), "10+");
                } else {
                    String h = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.mall_unlogin_has_unread_message_bottom), String.valueOf(i));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, String.valueOf(i));
                    str = h;
                }
                if (layoutParams != null) {
                    layoutParams.height = ScreenUtil.dip2px(84.0f);
                }
                this.g.setPadding(0, 0, 0, ScreenUtil.dip2px(24.0f));
            } else {
                if (layoutParams != null) {
                    layoutParams.height = ScreenUtil.dip2px(60.0f);
                }
                this.g.setPadding(0, 0, 0, 0);
                this.b.setVisibility(8);
                str = ImString.get(R.string.app_chat_mall_un_login_bottom_new);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str);
        }

        public void e() {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
            this.itemView.getLayoutParams().height = ScreenUtil.dip2px(320.0f);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.bs.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.chat.foundation.utils.d.k(a.this.itemView.getContext(), "login.html?login_scene=3");
                    com.xunmeng.pinduoduo.chat.api.a.d.b().f(a.this.f10196a);
                }
            };
            TextView textView = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091965);
            View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f090393);
            if (!com.xunmeng.pinduoduo.apollo.a.l().s(ImString.getString((int) R.string.ab_chat_tag_new_login_component_btn_4600), false)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                textView.setVisibility(0);
                textView.setOnClickListener(onClickListener);
            } else {
                textView.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                findViewById.setOnClickListener(onClickListener);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ve", "0");
            j();
        }

        public void f() {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
            j();
        }

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (message0 != null && message0.payload != null) {
                String str = message0.name;
                char c = 65535;
                if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -1117535627 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "chat_unread_pddid_message_count_event")) {
                    c = 0;
                }
                if (c == 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072VE", "0");
                    j();
                }
            }
        }

        public a(View view, Context context) {
            super(view);
            this.f10196a = context;
            MessageCenter.getInstance().register(this, "chat_unread_pddid_message_count_event");
            this.g = view.findViewById(R.id.pdd_res_0x7f090fd6);
            this.h = view.findViewById(R.id.pdd_res_0x7f090fd5);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091738);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091760);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091767);
            this.i = view.findViewById(R.id.pdd_res_0x7f0913dd);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: e */
    public void c(a aVar, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar, int i) {
        com.xunmeng.pinduoduo.api_login.interfaces.j jVar = this.g;
        if (jVar != null && jVar.shouldShow()) {
            this.g.show();
            aVar.f();
            return;
        }
        aVar.e();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: d */
    public a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c07f5, viewGroup, false);
        if (this.f.getFragment() != null) {
            this.g = com.xunmeng.pinduoduo.api_login.b.a.a().b().q().d(this.f.getFragment(), (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f090fd4), GalerieService.APPID_C);
        }
        return new a(inflate, viewGroup.getContext());
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.f = homePageProps;
    }
}
