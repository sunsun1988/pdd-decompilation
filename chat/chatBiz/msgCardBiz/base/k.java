package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import android.app.PddActivityThread;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.deprecated.chat.dialog.g;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatOrderInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class k extends TViewHolder {
    private static final String TAG = "k";
    protected View bubbleLayout;
    public ChatEntity chat;
    public com.xunmeng.pinduoduo.deprecated.chat.holder.message.d eventListener;
    protected View mMsgContentContainer;
    public MsgPageProps mProps;
    public Message messageListItem;
    protected TextView timeTextView;
    protected int bubbleBottomMargin = ScreenUtil.dip2px(16.0f);
    protected int timeTopMargin = ScreenUtil.dip2px(10.0f);
    protected int timeTopNonePreMargin = ScreenUtil.dip2px(16.0f);
    protected int timeBottomMargin = ScreenUtil.dip2px(20.0f);
    protected int systemBottomMargin = ScreenUtil.dip2px(20.0f);

    private void justCopy(Message message) {
        copyDelete(message, true);
    }

    private void copyDelete(final Message message, boolean z) {
        com.xunmeng.pinduoduo.deprecated.chat.dialog.g gVar = new com.xunmeng.pinduoduo.deprecated.chat.dialog.g(this.mProps.fragment.getContext());
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.deprecated.chat.dialog.FloatMenuDialog");
        gVar.a("复制", new g.a(this, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.m
            private final k b;
            private final Message c;

            @Override // com.xunmeng.pinduoduo.deprecated.chat.dialog.g.a
            public void a() {
                this.b.lambda$copyDelete$1$MessageViewHolder(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = message;
            }
        });
        if (!z) {
            gVar.a("删除", new g.a(this, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.n
                private final k b;
                private final Message c;

                @Override // com.xunmeng.pinduoduo.deprecated.chat.dialog.g.a
                public void a() {
                    this.b.lambda$copyDelete$3$MessageViewHolder(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = message;
                }
            });
        }
        gVar.show();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public void inflate() {
        this.timeTextView = (TextView) this.view.findViewById(R.id.pdd_res_0x7f091988);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$setLongClickListener$0$MessageViewHolder(Message message, View view) {
        if (this.eventListener != null) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 82, 1);
            showLongClickAction(message);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setOnClickListener$4$MessageViewHolder(Message message, View view) {
        com.xunmeng.pinduoduo.deprecated.chat.holder.message.d dVar = this.eventListener;
        if (dVar != null) {
            dVar.aD(this.view, message);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public void refresh(Message message) {
        this.messageListItem = message;
        if (message == null) {
            return;
        }
        setTimeTextView(message);
        setLongClickListener(this.messageListItem);
        setOnClickListener(this.messageListItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLongClickListener(final Message message) {
        View view = this.bubbleLayout;
        if (view != null) {
            view.setOnLongClickListener(new View.OnLongClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.l

                /* renamed from: a  reason: collision with root package name */
                private final k f10399a;
                private final Message b;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    return this.f10399a.lambda$setLongClickListener$0$MessageViewHolder(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10399a = this;
                    this.b = message;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setMargin() {
        int i;
        if (this.mMsgContentContainer != null && this.timeTextView != null) {
            View view = (ViewGroup) this.view.findViewById(R.id.pdd_res_0x7f0915b1);
            if (view == null) {
                view = this.mMsgContentContainer;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.timeTextView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
            if (this.preHolderItem == null) {
                i = this.timeTopNonePreMargin;
            } else {
                i = this.timeTopMargin;
            }
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = this.timeBottomMargin;
            layoutParams2.bottomMargin = getBubbleBottomMargin();
            this.timeTextView.setLayoutParams(layoutParams);
            view.setLayoutParams(layoutParams2);
            return;
        }
        PLog.logE(TAG, "\u0005\u00072VK", "0");
    }

    protected void setOnClickListener(final Message message) {
        View view = this.bubbleLayout;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.o

                /* renamed from: a  reason: collision with root package name */
                private final k f10400a;
                private final Message b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f10400a.lambda$setOnClickListener$4$MessageViewHolder(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10400a = this;
                    this.b = message;
                }
            });
        }
    }

    protected void setTimeTextView(Message message) {
        Message message2;
        if (this.timeTextView == null) {
            return;
        }
        if (this.preHolderItem != null && (this.preHolderItem instanceof Message)) {
            message2 = (Message) this.preHolderItem;
        } else {
            message2 = null;
        }
        if (this.preHolderItem == null) {
            ((LinearLayout.LayoutParams) this.timeTextView.getLayoutParams()).topMargin = this.timeTopNonePreMargin;
        } else {
            ((LinearLayout.LayoutParams) this.timeTextView.getLayoutParams()).topMargin = this.timeTopMargin;
        }
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(message.getLstMessage().getTs());
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        MMessage mMessage = (MMessage) message;
        if (mMessage.isNeedShowTime()) {
            this.timeTextView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.timeTextView, DateUtil.getDescriptionTimeFromTimestamp(b, c, new com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a.a()));
            return;
        }
        com.xunmeng.pinduoduo.deprecated.chat.b.b.d(message, message2);
        if (mMessage.isNeedShowTime()) {
            this.timeTextView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.timeTextView, DateUtil.getDescriptionTimeFromTimestamp(b, c, new com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a.a()));
            return;
        }
        this.timeTextView.setVisibility(8);
    }

    private void showLongClickAction(Message message) {
        if (message.getLstMessage().getType() == 0) {
            int sub_type = message.getLstMessage().getSub_type();
            if (!com.xunmeng.pinduoduo.chat.foundation.utils.d.b(message.getLstMessage()) && !message.getLstMessage().isRichText() && sub_type != 2 && sub_type != 4 && sub_type != 9 && sub_type != 3) {
                justCopy(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$copyDelete$1$MessageViewHolder(Message message) {
        ContextMenuHelper.G(message.getLstMessage().getContent());
        ToastUtil.showToast(PddActivityThread.getApplication(), "已复制");
        if (message.getLstMessage().getType() == 0 && message.getLstMessage().getSub_type() == 1) {
            NewEventTrackerUtils.with(this.mProps.fragment.getContext()).pageElSn(1823143).append("order_sn", ((ChatOrderInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), ChatOrderInfo.class)).getOrderSequenceNo()).click().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$copyDelete$2$MessageViewHolder(Message message) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.mProps.identifier).v(message, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$copyDelete$3$MessageViewHolder(final Message message) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "AbsMallChatFragment deleteOneRecord", new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.p

            /* renamed from: a  reason: collision with root package name */
            private final k f10401a;
            private final Message b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10401a.lambda$copyDelete$2$MessageViewHolder(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10401a = this;
                this.b = message;
            }
        });
    }

    public void setCommonViewHolderEventListener(com.xunmeng.pinduoduo.deprecated.chat.holder.message.d dVar) {
        this.eventListener = dVar;
    }

    protected int getBubbleBottomMargin() {
        return this.bubbleBottomMargin;
    }

    public void trackImpr() {
    }
}
