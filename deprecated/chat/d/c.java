package com.xunmeng.pinduoduo.deprecated.chat.d;

import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.EnrichBlock;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.aq;
import com.xunmeng.pinduoduo.deprecated.chat.dialog.i;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13946a;
    private static final int o;
    public LinearLayout b;
    public RelativeLayout c;
    public Message d;
    public com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a e;
    public boolean f;
    public i.a g;
    public com.xunmeng.pinduoduo.chat.api.foundation.c<Event> h;
    private TextView l;
    private TextView m;
    private FrameLayout n;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements com.xunmeng.pinduoduo.chat.foundation.utils.x<EnrichBlock.RichElement> {
        public a() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.utils.x
        /* renamed from: c */
        public void a(EnrichBlock.RichElement richElement, View view) {
            if (c.this.f && c.this.g != null && richElement != null) {
                c.this.g.b(richElement.getClick_action());
            }
            if (richElement != null && richElement.getClick_action() != null) {
                RichTextItem richTextItem = new RichTextItem();
                richTextItem.setClick_action(richElement.getClick_action());
                PLog.logI("ClickActionViewHolder", com.pushsdk.a.d + richTextItem.getClick_action().getName(), "0");
                if (c.this.e != null) {
                    c.this.e.b(c.this.d, richTextItem.getClick_action());
                    richTextItem.setCommentSelected(-1);
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(c.this.h, d.f13948a);
                    return;
                }
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073i2", "0");
        }
    }

    public static c j(ViewGroup viewGroup, Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, message, aVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f13946a, true, 5947);
        if (c.f1422a) {
            return (c) c.b;
        }
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c080f, viewGroup, false), message, aVar, z);
    }

    private void p(RichTextItem richTextItem) {
        int i;
        Pair<View, Integer> e;
        int b;
        if (com.android.efix.d.c(new Object[]{richTextItem}, this, f13946a, false, 5949).f1422a) {
            return;
        }
        List<List<EnrichBlock.RichElement>> blocks = richTextItem.getEnrich_block().getBlocks();
        q();
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_rich_text_height_5580", false);
        if (s) {
            i = this.b.getPaddingTop() + this.b.getPaddingBottom();
        } else {
            i = 0;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(blocks)) {
                break;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.y(blocks, i2) != null && com.xunmeng.pinduoduo.aop_defensor.l.u((List) com.xunmeng.pinduoduo.aop_defensor.l.y(blocks, i2)) > 0 && (e = aq.e((List) com.xunmeng.pinduoduo.aop_defensor.l.y(blocks, i2), this.b, new a(), this.f)) != null) {
                View view = (View) e.first;
                if (e.second == null) {
                    b = 0;
                } else {
                    b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) e.second);
                }
                if (view != null) {
                    this.b.addView(view);
                    if (this.f) {
                        continue;
                    } else {
                        if (s) {
                            i += b;
                        } else {
                            i = t(this.b);
                        }
                        int i3 = o;
                        if (i > i3) {
                            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = i3;
                            }
                            this.c.setVisibility(0);
                        }
                    }
                } else {
                    continue;
                }
            }
            i2++;
        }
        this.n.setVisibility(0);
    }

    private void q() {
        if (com.android.efix.d.c(new Object[0], this, f13946a, false, 5950).f1422a) {
            return;
        }
        if (this.f) {
            this.b.setPadding(ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(20.0f), 0);
        } else {
            this.b.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), 0);
        }
    }

    private boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13946a, false, 5951);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s(ImString.get(R.string.ab_chat_rich_text_switch_opened_4570), true);
    }

    private boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13946a, false, 5952);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s(ImString.get(R.string.ab_chat_rich_text_check_more_color_switch_4570), false);
    }

    private int t(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, f13946a, false, 5953);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    public void k(RichTextItem richTextItem) {
        Drawable drawable;
        if (com.android.efix.d.c(new Object[]{richTextItem}, this, f13946a, false, 5948).f1422a) {
            return;
        }
        String text = richTextItem.getText();
        if (text.endsWith("\n") && !com.xunmeng.pinduoduo.aop_defensor.l.R("\n", text)) {
            text = com.xunmeng.pinduoduo.aop_defensor.i.b(text, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text) - 1);
            richTextItem.setText(text);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, text);
        if (!r()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073i5", "0");
            return;
        }
        if (s()) {
            drawable = this.m.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f070566);
            this.m.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#9c9c9c"));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073i6", "0");
        } else {
            this.m.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#0076ff"));
            drawable = this.m.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f070565);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073i7", "0");
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.m.setCompoundDrawables(null, null, drawable, null);
        }
        this.m.setCompoundDrawablePadding(ScreenUtil.dip2px(4.0f));
        if (richTextItem.getEnrich_block() != null && richTextItem.getEnrich_block().getBlocks() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(richTextItem.getEnrich_block().getBlocks()) != 0) {
            this.l.setVisibility(8);
            p(richTextItem);
            return;
        }
        this.n.setVisibility(8);
    }

    static {
        double displayHeight = ScreenUtil.getDisplayHeight();
        Double.isNaN(displayHeight);
        o = (int) (displayHeight * 0.6d);
    }

    public c(View view, Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, boolean z) {
        super(view);
        this.f = false;
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ad);
        this.b = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0905b4);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091670);
        this.c = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091671);
        this.n = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0905b3);
        this.d = message;
        this.e = aVar;
        this.f = z;
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.d.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.deprecated.chat.dialog.i iVar = new com.xunmeng.pinduoduo.deprecated.chat.dialog.i(c.this.b.getContext(), R.style.pdd_res_0x7f110223, c.this.h);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.deprecated.chat.dialog.RichTextShowDialog");
                iVar.c = c.this.e;
                iVar.b = c.this.d;
                iVar.d();
                NewEventTrackerUtils.with(c.this.c.getContext()).pageElSn(516668).click().track();
            }
        });
    }

    public void i(com.xunmeng.pinduoduo.chat.api.foundation.c<Event> cVar) {
        this.h = cVar;
    }
}
