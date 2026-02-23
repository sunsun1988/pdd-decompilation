package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.r;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Conversation>, a> {
    public static com.android.efix.a d;
    protected HomePageProps e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public View f10222a;
        public View b;
        private ImageView e;
        private TextView f;
        private TextView g;
        private TextView h;
        private TextView i;
        private com.xunmeng.pinduoduo.basekit.date.a j;
        private TextView k;

        private void l(int i, boolean z) {
            if (z) {
                if (i == 0) {
                    this.k.setVisibility(0);
                    this.k.setTextColor(com.xunmeng.pinduoduo.basekit.util.g.a(11711154));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, ImString.getString((int) R.string.app_chat_send_msg_icon_status_sending));
                } else if (i == 2) {
                    this.k.setTextColor(com.xunmeng.pinduoduo.basekit.util.g.a(14691876));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, ImString.getString((int) R.string.app_chat_send_msg_icon_status_faid));
                    this.k.setVisibility(0);
                } else {
                    this.k.setVisibility(8);
                }
            }
        }

        private void m(long j) {
            if (j <= 0) {
                this.i.setVisibility(8);
                return;
            }
            this.i.setVisibility(0);
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(this.i, com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"), com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#e02e24"), ScreenUtil.dip2px(10.0f));
            if (j < 100) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, String.valueOf(j));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, "99+");
            }
        }

        private void n(String str, int i) {
            Context context = this.itemView.getContext();
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                GlideUtils.with(context).load(str).asBitmap().reportEmptyUrlStack(false).placeHolder(i).error(i).into(this.e);
            }
        }

        public a(View view) {
            super(view);
            this.j = new com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a.b();
            c(view);
        }

        public void c(View view) {
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a0b);
            this.f = (TextView) view.findViewById(R.id.tv_title);
            this.g = (TextView) view.findViewById(R.id.tv_content);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091be2);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091738);
            this.f10222a = view.findViewById(R.id.pdd_res_0x7f0913f7);
            this.b = view.findViewById(R.id.pdd_res_0x7f091cd2);
            this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb1);
        }

        public void d(Conversation conversation) {
            int i;
            int i2;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, conversation.getNickName());
            String summary = conversation.getSummary();
            String str = com.pushsdk.a.d;
            if (summary == null) {
                summary = com.pushsdk.a.d;
            }
            String replaceAll = summary.replaceAll("\\n", " ");
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, replaceAll);
            if (conversation.getDisplayTime() == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, com.pushsdk.a.d);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, DateUtil.getDescriptionTimeFromTimestamp(DateUtil.getMills(conversation.getDisplayTime()), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()), this.j));
            }
            n(conversation.getLogo(), conversation.getImagePlaceHolder());
            if (conversation instanceof MConversation) {
                l(((MConversation) conversation).getLastMessageStatus(), true);
                String draft = conversation.getDraft();
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_reply_msg");
                if (TextUtils.isEmpty(draft) && (!(h instanceof String) || TextUtils.isEmpty((String) h))) {
                    i = 0;
                    i2 = 0;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ImString.get(R.string.app_im_conversation_draft));
                    if (draft != null) {
                        str = draft;
                    }
                    sb.append(str);
                    replaceAll = sb.toString();
                    i = -2085340;
                    i2 = 4;
                }
                g.a a2 = com.xunmeng.pinduoduo.rich.g.a(replaceAll);
                if (i2 > 0) {
                    a2.f(0, i2, i);
                }
                a2.a(new com.xunmeng.pinduoduo.rich.d().q(16));
                a2.q(this.g);
            }
            m(conversation.getAllUnreadCount());
            this.f10222a.setTag(R.id.pdd_res_0x7f09161e, conversation);
        }
    }

    private void i(View view, boolean z) {
        if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 21326).f1422a && Build.VERSION.SDK_INT >= 16) {
            if (z) {
                view.setBackground(view.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f0704d0));
            } else {
                view.setBackground(view.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f0704cf));
            }
        }
    }

    private void j(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, d, false, 21327).f1422a && view != null) {
            view.setBackgroundColor(view.getContext().getResources().getColor(R.color.pdd_res_0x7f0602c4));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: f */
    public a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, this, d, false, 21323);
        if (c.f1422a) {
            return (a) c.b;
        }
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c00fd, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: g */
    public void c(final a aVar, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Conversation> eVar, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, eVar, new Integer(i)}, this, d, false, 21324).f1422a) {
            return;
        }
        if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.e.getListAdapter().c()) - 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.b, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.b, 0);
        }
        final Conversation b = eVar.b();
        if (this.e.getListAdapter().d() != null && b != null) {
            aVar.d(b);
            aVar.f10222a.setOnClickListener(new View.OnClickListener(this, aVar, b) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.s

                /* renamed from: a  reason: collision with root package name */
                private final r f10223a;
                private final r.a b;
                private final Conversation c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f10223a.h(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10223a = this;
                    this.b = aVar;
                    this.c = b;
                }
            });
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am.b().f10110a) && TextUtils.equals(com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am.b().f10110a, b.getUid())) {
                j(aVar.f10222a);
            } else {
                i(aVar.f10222a, b.isTop());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(a aVar, Conversation conversation, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        j(aVar.f10222a);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am.b().f10110a = conversation.getUid();
        this.e.getListAdapter().d().e(view, conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.e = homePageProps;
    }
}
