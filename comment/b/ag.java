package com.xunmeng.pinduoduo.comment.b;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public CommentGoodsEntity.c f13421a;
    public Context b;
    private TextView e;
    private ViewGroup f;
    private View g;

    public void c(CommentGoodsEntity.c cVar) {
        if (cVar != null && cVar.g()) {
            this.f13421a = cVar;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, d());
        }
    }

    public String d() {
        String str;
        CommentGoodsEntity.c cVar = this.f13421a;
        if (cVar != null) {
            if (!TextUtils.isEmpty(cVar.f)) {
                str = this.f13421a.f;
            } else {
                str = ImString.getString(R.string.app_comment_cloth_size_phrase, Integer.valueOf(this.f13421a.h().f13774a), Integer.valueOf(this.f13421a.h().b));
                if (!TextUtils.isEmpty(this.f13421a.f13773a)) {
                    str = this.f13421a.f13773a;
                }
            }
        } else {
            str = com.pushsdk.a.d;
        }
        Logger.logI("SizePhraseItemHolder", "getPhraseText text:" + str, "0");
        return str;
    }

    public ag(View view, final com.xunmeng.pinduoduo.comment.interfaces.a aVar) {
        super(view);
        this.b = view.getContext();
        this.f = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f0906b8);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0917cf);
        this.g = view.findViewById(R.id.pdd_res_0x7f090a38);
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.comment.b.ag.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    boolean z;
                    String str;
                    boolean a2 = com.xunmeng.pinduoduo.util.aa.a();
                    String str2 = com.pushsdk.a.d;
                    if (a2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000737C", "0");
                        return;
                    }
                    if (ag.this.f13421a != null && (TextUtils.isEmpty(ag.this.f13421a.f13773a) || !TextUtils.isEmpty(ag.this.f13421a.f))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("onClick.comment size phrase text, sizePhraseText:");
                    if (ag.this.f13421a != null) {
                        str = ag.this.f13421a.f;
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    sb.append(str);
                    sb.append(", tagText:");
                    if (ag.this.f13421a != null) {
                        str2 = ag.this.f13421a.f13773a;
                    }
                    sb.append(str2);
                    sb.append(", addPhraseType:");
                    sb.append(z);
                    Logger.logI("SizePhraseItemHolder", sb.toString(), "0");
                    String d = ag.this.d();
                    if (z) {
                        aVar.M(d, ag.this.f13421a, 1);
                        ITracker.event().with(ag.this.b).pageElSn(5573038).click().track();
                    } else if (ag.this.f13421a != null) {
                        aVar.M(d, ag.this.f13421a, 0);
                    }
                }
            });
        }
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.comment.b.ag.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000737w", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000737x", "0");
                aVar.M(ag.this.d(), ag.this.f13421a, 0);
            }
        });
    }
}
