package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.LongClickItem;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseShareViewHolder {

    /* renamed from: a  reason: collision with root package name */
    private View f14039a;
    public a n;
    public b o;
    public c.a q;
    public String s;
    public LongClickShowControl l = new LongClickShowControl();
    public LongClickShowControl m = new LongClickShowControl();
    protected boolean p = true;
    public boolean r = false;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        boolean b();

        boolean c();

        boolean d();

        boolean e();

        boolean g();

        boolean h();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void b(int i);

        void c();
    }

    private void b(int i, Message message) {
        View view = this.f14039a;
        if (view != null) {
            NewEventTrackerUtils.with(view.getContext()).pageElSn(i).append("messege_id", message.getMsgId()).append("msg_type", message.getType()).impr().track();
        }
    }

    private boolean e(Message message) {
        return d(message, "can_copy", this.l.isShowCopy());
    }

    private boolean f(Message message) {
        return d(message, "can_forward", this.l.isShowForward());
    }

    private boolean g(Message message) {
        return this.l.isShowMultiSelect();
    }

    private boolean h(Message message) {
        return d(message, "can_withdraw", this.l.isShowRevoke());
    }

    private boolean i(Message message) {
        return d(message, "can_reply", this.l.isShowReply());
    }

    private void j(View view, View.OnLongClickListener onLongClickListener) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                j(viewGroup.getChildAt(i), onLongClickListener);
            }
            if (view.hasOnClickListeners()) {
                view.setOnLongClickListener(onLongClickListener);
            }
        } else if (view != null && view.hasOnClickListeners()) {
            view.setOnLongClickListener(onLongClickListener);
        }
    }

    protected void A(View view, final Message message, final int i) {
        view.setOnLongClickListener(new View.OnLongClickListener(this, message, i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.m

            /* renamed from: a  reason: collision with root package name */
            private final BaseShareViewHolder f14300a;
            private final Message b;
            private final int c;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                return this.f14300a.J(this.b, this.c, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14300a = this;
                this.b = message;
                this.c = i;
            }
        });
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_recurse_set_long_click_5540", true)) {
            j(view, new View.OnLongClickListener(this, message, i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.n

                /* renamed from: a  reason: collision with root package name */
                private final BaseShareViewHolder f14301a;
                private final Message b;
                private final int c;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    return this.f14301a.I(this.b, this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14301a = this;
                    this.b = message;
                    this.c = i;
                }
            });
        }
    }

    public void C(View view, Message message, Boolean bool) {
        String str;
        if (view instanceof NewBubbleConstraintLayout) {
            NewBubbleConstraintLayout newBubbleConstraintLayout = (NewBubbleConstraintLayout) view;
            if (this.r) {
                newBubbleConstraintLayout.setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#4d000000"));
                newBubbleConstraintLayout.setEdgeColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#4cffffff"));
                newBubbleConstraintLayout.setEdgeWidth(ScreenUtil.dip2px(0.5f));
                return;
            }
            if (bool != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    str = (String) m.a.a(message).g(o.f14302a).g(p.f14303a).g(q.f14304a).g(r.f14305a).g(c.f14120a).g(d.f14146a).b();
                } else {
                    str = (String) m.a.a(message).g(e.f14173a).g(f.f14198a).g(g.f14206a).g(h.f14207a).g(i.f14208a).g(j.f14209a).b();
                }
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                newBubbleConstraintLayout.setBubbleColor(-1);
            } else {
                newBubbleConstraintLayout.setBubbleColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
            }
            newBubbleConstraintLayout.setEdgeWidth(0);
        }
    }

    public List<LongClickItem> w(Message message, int i) {
        a aVar;
        a aVar2;
        b bVar;
        a aVar3;
        a aVar4;
        a aVar5;
        b bVar2;
        a aVar6;
        ArrayList arrayList = new ArrayList();
        if (this.m.isShowSwitchPlayMode() && this.l.isShowSwitchPlayMode()) {
            if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().c == 2) {
                arrayList.add(new LongClickItem(6, ImString.get(R.string.app_chat_loudspeaker_play)));
            } else {
                arrayList.add(new LongClickItem(7, ImString.get(R.string.app_chat_earphone_play)));
            }
        }
        if (this.m.isShowCopy() && this.l.isShowCopy() && e(message)) {
            arrayList.add(new LongClickItem(0, ImString.get(R.string.app_chat_copy_label)));
            b(5823725, message);
        }
        if (this.m.isShowReply() && (aVar6 = this.n) != null && aVar6.b() && i(message) && (message.getLstMessage().getSendStatus() == 1 || message.getStatus() == 1)) {
            arrayList.add(new LongClickItem(1, ImString.get(R.string.app_chat_reply_label)));
            b(2183544, message);
        }
        if (this.m.isShowForward() && (aVar5 = this.n) != null && aVar5.d() && f(message) && (message.getLstMessage().getSendStatus() == 1 || message.getStatus() == 1)) {
            arrayList.add(new LongClickItem(3, ImString.get(R.string.app_chat_forward_label)));
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_old_exposure_5910", false) && (bVar2 = this.o) != null) {
                bVar2.b(message.getType());
            }
            b(4584853, message);
        }
        if (this.m.isShowDelete() && (aVar4 = this.n) != null && aVar4.g() && this.l.isShowDelete() && !c(message, i)) {
            arrayList.add(new LongClickItem(2, ImString.get(R.string.app_chat_delete_label)));
        }
        if (this.m.isShowRevoke() && (aVar3 = this.n) != null && aVar3.c() && c(message, i)) {
            arrayList.add(new LongClickItem(5, ImString.get(R.string.app_chat_revoke_label)));
            b(5823746, message);
        }
        if (this.m.isShowMultiSelect() && (aVar2 = this.n) != null && aVar2.e() && g(message)) {
            arrayList.add(new LongClickItem(4, ImString.get(R.string.app_chat_multi_select_label)));
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_old_exposure_5910", false) && (bVar = this.o) != null) {
                bVar.c();
            }
            b(5030171, message);
        }
        if (this.m.isShowReport() && this.l.isShowReport() && (aVar = this.n) != null && aVar.h()) {
            arrayList.add(new LongClickItem(9, ImString.get(R.string.app_chat_report_label)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void x(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 23) {
            viewGroup.setForeground(viewGroup.getContext().getDrawable(R.drawable.pdd_res_0x7f070162));
        }
    }

    private boolean c(Message message, int i) {
        boolean z;
        if (!TextUtils.equals(com.aimi.android.common.auth.b.g(), message.getLstMessage().getFrom().getUid()) && i != 1) {
            z = false;
        } else {
            z = true;
        }
        if (!h(message)) {
            return false;
        }
        if ((message.getLstMessage().getSendStatus() != 1 && message.getStatus() != 1) || TextUtils.isEmpty(message.getLstMessage().getTs()) || !z) {
            return false;
        }
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        long d = com.xunmeng.pinduoduo.aop_defensor.h.d(message.getLstMessage().getTs()) * 1000;
        if (!DefaultMessage.noLimitRevokeMessage(message.getLstMessage()) && c >= d + 120000) {
            return false;
        }
        return true;
    }

    private boolean d(Message message, final String str, boolean z) {
        int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.a.a(message).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.f14042a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.f14069a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.k

            /* renamed from: a  reason: collision with root package name */
            private final String f14210a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                JsonElement jsonElement;
                jsonElement = ((JsonObject) obj).get(this.f14210a);
                return jsonElement;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14210a = str;
            }
        }).g(l.f14211a).c(0));
        if (b2 == 1) {
            return true;
        }
        if (b2 == 2) {
            return false;
        }
        return z;
    }

    /* renamed from: B */
    public boolean J(View view, Message message, int i) {
        List<LongClickItem> w = w(message, i);
        v(!com.xunmeng.pinduoduo.chat.base.c.b.b(w));
        if (this.p) {
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.c(view, w, this.q, this.s);
        }
        view.setHapticFeedbackEnabled(this.p);
        return this.p;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class LongClickShowControl {
        private boolean mShowCopy = false;
        private boolean mShowReply = false;
        private boolean mShowDelete = false;
        private boolean mShowForward = false;
        private boolean mShowMultiSelect = false;
        private boolean mShowRevoke = false;
        private boolean mShowSwitchPlayMode = false;
        private boolean mShowReport = false;

        public LongClickShowControl setShowCopy(boolean z) {
            this.mShowCopy = z;
            return this;
        }

        public LongClickShowControl setShowDelete(boolean z) {
            this.mShowDelete = z;
            return this;
        }

        public LongClickShowControl setShowEarPhonePlay(boolean z) {
            this.mShowSwitchPlayMode = z;
            return this;
        }

        public LongClickShowControl setShowForward(boolean z) {
            this.mShowForward = z;
            return this;
        }

        public LongClickShowControl setShowMultiSelect(boolean z) {
            this.mShowMultiSelect = z;
            return this;
        }

        public LongClickShowControl setShowReply(boolean z) {
            this.mShowReply = z;
            return this;
        }

        public LongClickShowControl setShowReport(boolean z) {
            this.mShowReport = z;
            return this;
        }

        public LongClickShowControl setShowRevoke(boolean z) {
            this.mShowRevoke = z;
            return this;
        }

        public boolean isShowCopy() {
            return this.mShowCopy;
        }

        public boolean isShowDelete() {
            return this.mShowDelete;
        }

        public boolean isShowForward() {
            return this.mShowForward;
        }

        public boolean isShowMultiSelect() {
            return this.mShowMultiSelect;
        }

        public boolean isShowReply() {
            return this.mShowReply;
        }

        public boolean isShowReport() {
            return this.mShowReport;
        }

        public boolean isShowRevoke() {
            return this.mShowRevoke;
        }

        public boolean isShowSwitchPlayMode() {
            return this.mShowSwitchPlayMode;
        }
    }

    public void t(View view) {
        this.f14039a = view;
    }

    public BaseShareViewHolder v(boolean z) {
        this.p = z;
        return this;
    }

    public void D() {
    }

    public void u(View view, int i) {
        this.f14039a = view;
    }

    public void y(View view, Message message, int i) {
        A(view, message, i);
    }

    public void z(View view, Message message, int i) {
        A(view, message, i);
    }
}
