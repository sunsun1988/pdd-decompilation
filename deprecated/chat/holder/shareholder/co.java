package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichText;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatPureLegoView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class co extends BaseShareViewHolder {
    private LinearLayout R;
    private PDDRecyclerView S;
    private TextView T;
    private String U;
    private RecyclerView.ItemDecoration V;
    private RichText W;
    private ChatPureLegoView X;

    public void a(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, com.xunmeng.pinduoduo.chat.api.foundation.c<Event> cVar) {
        b(message, aVar, cVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject M(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void Y() {
        RecyclerView.ItemDecoration itemDecoration = this.V;
        if (itemDecoration != null) {
            this.S.removeItemDecoration(itemDecoration);
            this.V = null;
        }
        this.S.setAdapter(null);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void D() {
        RichText richText = this.W;
        if (richText != null && richText.containsCallPhone()) {
            NewEventTrackerUtils.with(this.S.getContext()).pageElSn(96811).impr().track();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0146, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.p.c((java.lang.Long) com.xunmeng.pinduoduo.chat.api.foundation.m.b.a(r11).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.de.f14151a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.df.f14152a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.dg.f14153a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.dh.f14154a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.di.f14155a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.dj.f14156a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.dk.f14157a).c(0L)) > com.xunmeng.pinduoduo.aop_defensor.p.c((java.lang.Long) com.xunmeng.pinduoduo.chat.api.foundation.m.b.a(r5).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.dl.f14158a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.dn.f14160a).g(com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.Cdo.f14161a).c(0L))) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0155, code lost:
        if (android.text.TextUtils.isEmpty(r4) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0157, code lost:
        r0 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r11, android.view.ViewGroup r12, int r13) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.co.c(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message, android.view.ViewGroup, int):void");
    }

    public void d(final String str, final Object obj) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.X, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, obj) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.du

            /* renamed from: a  reason: collision with root package name */
            private final String f14167a;
            private final Object b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj2) {
                ((ChatPureLegoView) obj2).e(this.f14167a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14167a = str;
                this.b = obj;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Z(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r4, com.xunmeng.pinduoduo.chat.api.entity.chat.RichText r5, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a r6, com.xunmeng.pinduoduo.chat.api.foundation.c<com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event> r7, boolean r8) {
        /*
            r3 = this;
            com.xunmeng.pinduoduo.deprecated.chat.d.al.b(r5)
            java.util.List r5 = r5.getContent()
            android.widget.LinearLayout r0 = r3.R
            android.content.Context r0 = r0.getContext()
            int r0 = com.xunmeng.pinduoduo.chat.foundation.utils.c.b(r0)
            if (r8 == 0) goto L1d
            android.widget.LinearLayout r8 = r3.R
            android.content.Context r8 = r8.getContext()
            int r0 = com.xunmeng.pinduoduo.chat.foundation.utils.c.e(r8)
        L1d:
            int r8 = com.xunmeng.pinduoduo.aop_defensor.l.u(r5)
            r1 = 1
            if (r8 != r1) goto L77
            r8 = 0
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r5, r8)
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r1 = (com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem) r1
            java.lang.String r1 = r1.getType()
            java.lang.String r2 = "text"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L77
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r5, r8)
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r1 = (com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem) r1
            com.xunmeng.pinduoduo.chat.api.entity.chat.EnrichBlock r1 = r1.getEnrich_block()
            if (r1 == 0) goto L57
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r5, r8)
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r1 = (com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem) r1
            com.xunmeng.pinduoduo.chat.api.entity.chat.EnrichBlock r1 = r1.getEnrich_block()
            java.util.List r1 = r1.getBlocks()
            boolean r1 = com.xunmeng.pinduoduo.chat.base.c.b.b(r1)
            if (r1 == 0) goto L77
        L57:
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.y(r5, r8)
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r5 = (com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem) r5
            java.lang.String r5 = r5.getText()
            int r8 = com.xunmeng.pinduoduo.aop_defensor.l.m(r5)
            r1 = 60
            if (r8 >= r1) goto L77
            android.widget.TextView r8 = r3.T
            int r5 = com.xunmeng.pinduoduo.deprecated.chat.b.e.a(r8, r5)
            r8 = 1105723392(0x41e80000, float:29.0)
            int r8 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.dip2px(r8)
            int r5 = r5 + r8
            goto L78
        L77:
            r5 = r0
        L78:
            if (r5 <= r0) goto L7b
            goto L7c
        L7b:
            r0 = r5
        L7c:
            android.widget.LinearLayout r5 = r3.R
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            r5.width = r0
            android.support.v7.widget.RecyclerView$ItemDecoration r5 = r3.V
            if (r5 == 0) goto L90
            com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView r8 = r3.S
            r8.removeItemDecoration(r5)
            r5 = 0
            r3.V = r5
        L90:
            com.xunmeng.pinduoduo.deprecated.chat.d.af r5 = new com.xunmeng.pinduoduo.deprecated.chat.d.af
            com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView r8 = r3.S
            android.content.Context r8 = r8.getContext()
            r5.<init>(r4, r6, r8, r7)
            float r4 = (float) r0
            int r4 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.px2dip(r4)
            r5.d = r4
            com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView r4 = r3.S
            r4.setAdapter(r5)
            com.xunmeng.pinduoduo.deprecated.chat.d.ak r4 = new com.xunmeng.pinduoduo.deprecated.chat.d.ak
            r4.<init>(r5)
            r3.V = r4
            com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView r5 = r3.S
            r5.addItemDecoration(r4)
            android.widget.TextView r4 = r3.T
            r5 = 8
            r4.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.co.Z(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message, com.xunmeng.pinduoduo.chat.api.entity.chat.RichText, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a, com.xunmeng.pinduoduo.chat.api.foundation.c, boolean):void");
    }

    public void b(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, com.xunmeng.pinduoduo.chat.api.foundation.c<Event> cVar, boolean z) {
        RichText rich_text;
        LstMessage lstMessage = message.getLstMessage();
        if (lstMessage.getType() == 56) {
            rich_text = (RichText) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), RichText.class);
        } else {
            rich_text = lstMessage.getRich_text();
        }
        RichText richText = rich_text;
        this.W = richText;
        if (richText != null) {
            if (!richText.isSupportVersion()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, this.U);
                this.T.setVisibility(0);
                Y();
            } else if (richText.isSupportTemplate()) {
                Z(message, richText, aVar, cVar, z);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, this.U);
                this.T.setVisibility(0);
                Y();
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, this.U);
            Y();
        }
        NewEventTrackerUtils.with(this.R.getContext()).pageElSn(783288).append("mall_id", message.getLstMessage().getMallId()).append("source_id", message.getLstMessage().getSourceId()).append("template_name", message.getLstMessage().getTemplateName()).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.R = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09100f);
        if (com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.a.b()) {
            this.R.setLayerType(2, null);
        }
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f091443);
        this.S = pDDRecyclerView;
        pDDRecyclerView.setLayoutManager(new LinearLayoutManager(pDDRecyclerView.getContext(), 1, false));
        this.S.setNestedScrollingEnabled(false);
        this.T = (TextView) view.findViewById(R.id.tv_title);
        this.U = ImString.get(R.string.app_chat_type_not_support);
    }
}
