package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.MallLotteryInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.timeline.view.MallLotteryView;
import java.util.ArrayList;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class fo extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.m> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24018a;
    private static final int n = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(94.0f);
    private final TextWrapperView o;
    private final MallLotteryView p;

    private void q() {
        Moment moment;
        if (com.android.efix.d.c(new Object[0], this, f24018a, false, 23687).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iF", "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.m) this.i).f22316a) != null && !TextUtils.isEmpty(moment.getRouteUrl())) {
            RouterService.getInstance().builder(this.itemView.getContext(), moment.getRouteUrl()).t(com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment).pageElSn(8258365).click().track()).r();
        }
    }

    private void r(Moment moment) {
        UniversalDetailConDef mallBroadcastText;
        if (com.android.efix.d.c(new Object[]{moment}, this, f24018a, false, 23690).f1422a) {
            return;
        }
        UniversalDetailConDef universalDetailConDef = new UniversalDetailConDef();
        universalDetailConDef.setType("text_area");
        universalDetailConDef.setDisplayBgColor(true);
        universalDetailConDef.setBgColor("#F8F8F8");
        Moment.Mall mall = moment.getMall();
        MallLotteryInfo mallLotteryInfo = moment.getMallLotteryInfo();
        if (mall != null && mallLotteryInfo != null && (mallBroadcastText = mallLotteryInfo.getMallBroadcastText()) != null) {
            ArrayList arrayList = new ArrayList();
            String mallName = mall.getMallName();
            if (!TextUtils.isEmpty(mallName)) {
                UniversalElementDef universalElementDef = new UniversalElementDef();
                universalElementDef.setType(PayChannel.IconContentVO.TYPE_TEXT);
                universalElementDef.setText(mallName);
                universalElementDef.setFontSize(15);
                universalElementDef.setFontColor("#5F7296");
                universalElementDef.setFontWeight("medium");
                universalElementDef.setHighLightFontColor("#536483");
                universalElementDef.setJumpType(2);
                universalElementDef.setLinkUrl(mall.getRouteUrl());
                arrayList.add(universalElementDef);
                String mallIcon = mallLotteryInfo.getMallIcon();
                if (!TextUtils.isEmpty(mallIcon)) {
                    UniversalElementDef universalElementDef2 = new UniversalElementDef();
                    universalElementDef2.setType(PayChannel.IconContentVO.TYPE_TEXT);
                    universalElementDef2.setText(" ");
                    universalElementDef2.setFontSize(2);
                    universalElementDef2.setLinkSameAsAbove(true);
                    arrayList.add(universalElementDef2);
                    UniversalElementDef universalElementDef3 = new UniversalElementDef();
                    universalElementDef3.setType("image");
                    universalElementDef3.setImgUrl(mallIcon);
                    universalElementDef3.setImgHeight(15);
                    universalElementDef3.setImgWidth(15);
                    universalElementDef3.setLinkSameAsAbove(true);
                    arrayList.add(universalElementDef3);
                }
            }
            UniversalElementDef universalElementDef4 = new UniversalElementDef();
            universalElementDef4.setType("space");
            universalElementDef4.setWidth(2);
            arrayList.add(universalElementDef4);
            String mallBroadcastTitle = mallLotteryInfo.getMallBroadcastTitle();
            if (!TextUtils.isEmpty(mallBroadcastTitle)) {
                UniversalElementDef universalElementDef5 = new UniversalElementDef();
                universalElementDef5.setType(PayChannel.IconContentVO.TYPE_TEXT);
                universalElementDef5.setText(mallBroadcastTitle);
                universalElementDef5.setFontSize(15);
                universalElementDef5.setFontColor("#58595B");
                universalElementDef5.setFontWeight("regular");
                arrayList.add(universalElementDef5);
            }
            arrayList.addAll(mallBroadcastText.getContent());
            universalDetailConDef.setContent(arrayList);
        }
        this.o.d(universalDetailConDef, com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(fq.f24019a).j(null));
        this.o.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fo.1
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void a(int i) {
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 23711).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.a(this, i);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void b(Object obj, boolean z) {
                if (!com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23689).f1422a && fo.this.x != null) {
                    fo.this.x.m(obj);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void c(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23712).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void d(TextView textView, String str) {
                if (com.android.efix.d.c(new Object[]{textView, str}, this, f, false, 23713).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public boolean e(String str, int i, Map map) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), map}, this, f, false, 23715);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str, i, map);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, f24018a, false, 23688).f1422a) {
            return;
        }
        Moment moment = mVar.f22316a;
        if (moment != null && moment.getGoods() != null) {
            z(true);
            this.p.a(moment.getGoods(), n);
            r(moment);
            return;
        }
        z(false);
    }

    public void g() {
        MallLotteryView mallLotteryView;
        if (!com.android.efix.d.c(new Object[0], this, f24018a, false, 23709).f1422a && (mallLotteryView = this.p) != null) {
            mallLotteryView.b();
        }
    }

    public fo(View view) {
        super(view);
        TextWrapperView textWrapperView = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f091c83);
        this.o = textWrapperView;
        MallLotteryView mallLotteryView = (MallLotteryView) view.findViewById(R.id.pdd_res_0x7f091022);
        this.p = mallLotteryView;
        mallLotteryView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fp
            private final fo b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
        textWrapperView.g(ScreenUtil.dip2px(4.0f), 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        q();
    }
}
