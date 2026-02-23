package com.xunmeng.pinduoduo.deprecated.chat.d;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichText;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.deprecated.chat.dialog.i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class af extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public Message f13936a;
    public boolean b = false;
    public i.a c;
    public int d;
    private Context j;
    private com.xunmeng.pinduoduo.chat.api.foundation.c<Event> k;
    private List<RichTextItem> l;
    private com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a m;

    public void e(Message message, RichTextItem richTextItem, int i) {
        if (this.m == null) {
            return;
        }
        long expireTime = richTextItem.getExpireTime();
        if (expireTime > 0 && TimeStamp.getRealLocalTimeV2() / 1000 >= expireTime) {
            AlertDialogHelper.build(this.j).content("此历史消息无法操作，您可以重新咨询，多多会尽力解答~").confirm("重新咨询").onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.d.aj

                /* renamed from: a  reason: collision with root package name */
                private final af f13942a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13942a.f(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13942a = this;
                }
            }).cancel("取消").showCloseBtn(true).show();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073i0\u0005\u0007%s", "0", message.getLstMessage().getMsg_id());
        this.m.b(message, richTextItem.getClick_action());
        richTextItem.setCommentSelected(i);
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.k, ai.f13941a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        com.xunmeng.pinduoduo.chat.api.foundation.c<Event> cVar = this.k;
        if (cVar != null) {
            cVar.accept(Event.obtain("input_panel_toggle_keyboard", null));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RichTextItem> list = this.l;
        if (list != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        RichTextItem richTextItem = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i);
        String type = richTextItem.getType();
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("comment_item", type) && !com.xunmeng.pinduoduo.aop_defensor.l.R("robot_comment_item", type)) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("menu_item", type)) {
                if (richTextItem.getComplex_ver()) {
                    return 717;
                }
                return 715;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("menu_style_one", type)) {
                return 718;
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("lego_style", type)) {
                    return 719;
                }
                return 714;
            }
        }
        return 716;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(RichTextItem richTextItem, int i, View view) {
        e(this.f13936a, richTextItem, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        if (viewHolder instanceof b) {
            b bVar = (b) viewHolder;
            final RichTextItem richTextItem = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i);
            bVar.c(richTextItem);
            bVar.itemView.setOnClickListener(new View.OnClickListener(this, richTextItem, i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.d.ag

                /* renamed from: a  reason: collision with root package name */
                private final af f13939a;
                private final RichTextItem b;
                private final int c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13939a.i(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13939a = this;
                    this.b = richTextItem;
                    this.c = i;
                }
            });
            if (this.b) {
                bVar.f13945a.setPadding(ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(12.0f));
            } else {
                bVar.f13945a.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(8.0f));
            }
        } else if (viewHolder instanceof c) {
            c cVar = (c) viewHolder;
            final RichTextItem richTextItem2 = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i);
            cVar.k(richTextItem2);
            cVar.g = this.c;
            cVar.i(this.k);
            cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.d.af.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (af.this.c != null && richTextItem2 != null) {
                        af.this.c.b(richTextItem2.getClick_action());
                    }
                    af afVar = af.this;
                    afVar.e(afVar.f13936a, richTextItem2, i);
                }
            });
        } else if (viewHolder instanceof e) {
            e eVar = (e) viewHolder;
            eVar.g = this.b;
            eVar.h = this.c;
            eVar.k(this.f13936a, (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i), this.m);
        } else if (viewHolder instanceof a) {
            a aVar = (a) viewHolder;
            final RichTextItem richTextItem3 = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i);
            aVar.c(richTextItem3);
            if (this.b) {
                aVar.f13930a.setPadding(ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(12.0f));
            } else {
                aVar.f13930a.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f));
            }
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.d.af.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (af.this.c != null && richTextItem3 != null) {
                        af.this.c.b(richTextItem3.getClick_action());
                    }
                    af afVar = af.this;
                    afVar.e(afVar.f13936a, richTextItem3, i);
                }
            });
        } else if (viewHolder instanceof ae) {
            ae aeVar = (ae) viewHolder;
            final RichTextItem richTextItem4 = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i);
            aeVar.c(richTextItem4);
            aeVar.itemView.setOnClickListener(new View.OnClickListener(this, richTextItem4, i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.d.ah

                /* renamed from: a  reason: collision with root package name */
                private final af f13940a;
                private final RichTextItem b;
                private final int c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13940a.h(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13940a = this;
                    this.b = richTextItem4;
                    this.c = i;
                }
            });
        } else if (viewHolder instanceof g) {
            ((g) viewHolder).c(this.f13936a.getLstMessage().getInfo(), (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i), this.d);
        }
    }

    public af(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, Context context, com.xunmeng.pinduoduo.chat.api.foundation.c<Event> cVar) {
        this.f13936a = message;
        this.m = aVar;
        this.j = context;
        this.k = cVar;
        n(message);
    }

    private void n(Message message) {
        RichText rich_text = message.getLstMessage().getRich_text();
        this.l = new ArrayList();
        if (rich_text != null) {
            this.l.addAll(rich_text.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(RichTextItem richTextItem, int i, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Message message = this.f13936a;
        if (message != null && message.getLstMessage() != null) {
            NewEventTrackerUtils.with(view.getContext()).pageElSn(783289).append("mall_id", this.f13936a.getLstMessage().getMallId()).append("source_id", this.f13936a.getLstMessage().getSourceId()).append("button_text", richTextItem.getText()).append("template_name", this.f13936a.getLstMessage().getTemplateName()).click().track();
        }
        i.a aVar = this.c;
        if (aVar != null && richTextItem != null) {
            aVar.b(richTextItem.getClick_action());
        }
        e(this.f13936a, richTextItem, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 715:
                return b.b(viewGroup);
            case 716:
                return e.j(viewGroup, this.k);
            case 717:
                return a.b(viewGroup);
            case 718:
                return ae.b(viewGroup);
            case 719:
                return g.b(viewGroup);
            default:
                return c.j(viewGroup, this.f13936a, this.m, this.b);
        }
    }
}
