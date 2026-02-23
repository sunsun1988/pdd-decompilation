package com.xunmeng.pinduoduo.social.common.media_browser;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.timeline.big_image.BigPageExtraResp;
import com.xunmeng.pinduoduo.timeline.view.ExpandTextView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ExpandTextComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> {
    private ExpandTextView expandTextView;
    private boolean isExpand = false;
    private boolean isPsychoInflate = false;
    private int lastInnerJumpType;
    private String lastInnerLinkUrl;
    private LinearLayout llPsycho;
    private BigPageExtraResp.PsychoQuizBean psychoQuizBean;
    private View rootView;
    private CharSequence showText;
    private ViewStub vsPsycho;

    private void callElementClickAction(g.a aVar, int i, int i2, int i3, final String str) {
        if (i3 == 2 && !TextUtils.isEmpty(str)) {
            aVar.n(i, i2, new com.xunmeng.pinduoduo.rich.span.r(-1, -1, 0, new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.by

                /* renamed from: a  reason: collision with root package name */
                private final ExpandTextComponent f21909a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21909a.lambda$callElementClickAction$4$ExpandTextComponent(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21909a = this;
                    this.b = str;
                }
            }));
        }
    }

    private void inflatePsychoView() {
        if (!this.isPsychoInflate) {
            this.isPsychoInflate = true;
            LinearLayout linearLayout = (LinearLayout) this.vsPsycho.inflate().findViewById(R.id.pdd_res_0x7f090f24);
            this.llPsycho = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.cc

                /* renamed from: a  reason: collision with root package name */
                private final ExpandTextComponent f21914a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21914a.lambda$inflatePsychoView$5$ExpandTextComponent(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21914a = this;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void initPsychoQuizView(com.xunmeng.pinduoduo.timeline.big_image.BigPageExtraResp.PsychoQuizBean r11) {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r11.getResultExtraText()
            r0.append(r1)
            java.lang.String r11 = r11.getResultText()
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 2131757335(0x7f100917, float:1.9145603E38)
            java.lang.String r1 = com.xunmeng.pinduoduo.util.ImString.get(r1)
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            java.lang.String r3 = ""
            if (r2 != 0) goto L4e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r11)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.xunmeng.pinduoduo.timeline.view.ExpandTextView r2 = r10.expandTextView
            android.text.Layout r2 = r2.f(r1)
            r6 = r1
            goto L50
        L4e:
            r2 = 0
            r6 = r3
        L50:
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto Lb8
            if (r2 == 0) goto Lb8
            int r11 = r2.getLineCount()
            r1 = 2
            r2 = 0
            r4 = 1
            if (r11 > r1) goto L7f
            com.xunmeng.pinduoduo.timeline.view.ExpandTextView r11 = r10.expandTextView
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            android.text.Layout r11 = r11.f(r0)
            int r11 = r11.getLineCount()
            if (r11 > r1) goto L7f
            r11 = 0
            r2 = 1
            goto L80
        L7f:
            r11 = 1
        L80:
            if (r2 == 0) goto La6
            com.xunmeng.pinduoduo.social.common.component.a.a r0 = r10.getProps()
            com.xunmeng.pinduoduo.social.common.media_browser.b.a r0 = (com.xunmeng.pinduoduo.social.common.media_browser.b.a) r0
            com.xunmeng.pinduoduo.social.common.media_browser.b.b r0 = r0.f
            com.xunmeng.pinduoduo.arch.foundation.b.f r0 = com.xunmeng.pinduoduo.arch.foundation.b.f.c(r0)
            com.xunmeng.pinduoduo.arch.foundation.a.c r1 = com.xunmeng.pinduoduo.social.common.media_browser.bz.f21910a
            com.xunmeng.pinduoduo.arch.foundation.b.f r0 = r0.h(r1)
            com.xunmeng.pinduoduo.arch.foundation.a.c r1 = com.xunmeng.pinduoduo.social.common.media_browser.ca.f21913a
            com.xunmeng.pinduoduo.arch.foundation.b.f r0 = r0.h(r1)
            java.lang.Object r0 = r0.j(r3)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = com.xunmeng.pinduoduo.timeline.extension.b.b.a(r0)
            r8 = r0
            goto La7
        La6:
            r8 = r2
        La7:
            com.xunmeng.pinduoduo.timeline.view.ExpandTextView r4 = r10.expandTextView
            r5 = 2
            r7 = 0
            com.xunmeng.pinduoduo.social.common.media_browser.cb r9 = new com.xunmeng.pinduoduo.social.common.media_browser.cb
            r9.<init>(r10)
            r4.b(r5, r6, r7, r8, r9)
            if (r11 == 0) goto Lb8
            r10.inflatePsychoView()
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.media_browser.ExpandTextComponent.initPsychoQuizView(com.xunmeng.pinduoduo.timeline.big_image.BigPageExtraResp$PsychoQuizBean):void");
    }

    private CharSequence parseMallTopText() {
        Bundle bundle = (Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.social.common.media_browser.b.a) getProps()).k).h(cq.f21928a).h(bw.f21907a).h(bx.f21908a).j(null);
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.mContext);
        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) JSONFormatUtils.fromJson(bundle.getString("top_text", com.pushsdk.a.d), UniversalDetailConDef.class);
        if (universalDetailConDef == null) {
            return null;
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (com.xunmeng.pinduoduo.social.common.util.a.c(content)) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type)) {
                    if (universalElementDef.isLinkSameAsAbove()) {
                        universalElementDef.setJumpType(this.lastInnerJumpType);
                        universalElementDef.setLinkUrl(this.lastInnerLinkUrl);
                    }
                    this.lastInnerJumpType = universalElementDef.getJumpType();
                    this.lastInnerLinkUrl = universalElementDef.getLinkUrl();
                    int jumpType = universalElementDef.getJumpType();
                    String linkUrl = universalElementDef.getLinkUrl();
                    if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                        String text = universalElementDef.getText();
                        if (text != null && !TextUtils.isEmpty(text)) {
                            sb.append(text);
                            int length = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(text);
                            int length2 = sb.length();
                            if (jumpType == 2 && !TextUtils.isEmpty(linkUrl)) {
                                d.n(length, length2, new com.xunmeng.pinduoduo.rich.span.k());
                            }
                            callElementClickAction(d, length, length2, jumpType, linkUrl);
                        }
                    } else if (TextUtils.equals(type, "image")) {
                        Object eVar = new com.xunmeng.pinduoduo.rich.span.e(this.expandTextView, universalElementDef.getImgUrl(), ScreenUtil.dip2px(universalElementDef.getImgWidth()), ScreenUtil.dip2px(universalElementDef.getImgHeight()), null);
                        sb.append("#");
                        int length3 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                        int length4 = sb.length();
                        d.n(length3, length4, eVar);
                        callElementClickAction(d, length3, length4, jumpType, linkUrl);
                    } else if (TextUtils.equals(type, "space")) {
                        int width = universalElementDef.getWidth();
                        sb.append("#");
                        int length5 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                        int length6 = sb.length();
                        d.n(length5, length6, new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(width)));
                        callElementClickAction(d, length5, length6, jumpType, linkUrl);
                    } else if (TextUtils.equals(type, "iconfont")) {
                        String iconValue = universalElementDef.getIconValue();
                        float fontSize = universalElementDef.getFontSize();
                        com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(-1).o(ScreenUtil.dip2px(fontSize)).n(com.xunmeng.pinduoduo.social.common.util.by.a(this.mContext)).q().r().s(iconValue, 0);
                        int dip2px = ScreenUtil.dip2px(1.0f);
                        int dip2px2 = ScreenUtil.dip2px(fontSize);
                        s.setBounds(0, 0, dip2px2, dip2px2);
                        sb.append("#");
                        int length7 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                        int length8 = sb.length();
                        com.xunmeng.pinduoduo.rich.span.q qVar = new com.xunmeng.pinduoduo.rich.span.q(s, s);
                        qVar.a(0, dip2px);
                        d.n(length7, length8, qVar);
                        callElementClickAction(d, length7, length8, jumpType, linkUrl);
                    }
                }
            }
        }
        d.d(sb.toString());
        return d.r();
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    protected void handleBroadcastEvent(Event event) {
        if (TextUtils.equals(event.name, "event_big_page_extra")) {
            this.psychoQuizBean = (BigPageExtraResp.PsychoQuizBean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(bu.f21905a).h(bv.f21906a).h(cg.f21918a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.ck

                /* renamed from: a  reason: collision with root package name */
                private final ExpandTextComponent f21922a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f21922a.lambda$handleBroadcastEvent$2$ExpandTextComponent((Map) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21922a = this;
                }
            }).j(null);
            PLog.logI("ExpandTextComponent", "handleSingleEvent: psychoQuizBean = " + this.psychoQuizBean, "0");
            BigPageExtraResp.PsychoQuizBean psychoQuizBean = this.psychoQuizBean;
            if (psychoQuizBean != null) {
                initPsychoQuizView(psychoQuizBean);
            } else {
                initExpandText();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initExpandText$3$ExpandTextComponent(View view) {
        int i;
        if (!TextUtils.isEmpty(this.showText) && this.expandTextView.g()) {
            boolean z = !this.isExpand;
            this.isExpand = z;
            ExpandTextView expandTextView = this.expandTextView;
            if (z) {
                i = 10;
            } else {
                i = 2;
            }
            expandTextView.b(i, this.showText, z, false, null);
            broadcastEvent(Event.obtain("event_expand_text_click", Boolean.valueOf(this.isExpand)));
        }
    }

    private CharSequence getTextContent() {
        Bundle bundle = (Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(cd.f21915a).h(ce.f21916a).h(cf.f21917a).j(null);
        if (bundle != null) {
            String string = bundle.getString("text_content", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        return null;
    }

    private void initExpandText() {
        CharSequence parseTopText;
        CharSequence textContent = getTextContent();
        this.showText = textContent;
        if (TextUtils.isEmpty(textContent)) {
            if (isMall()) {
                parseTopText = parseMallTopText();
            } else {
                parseTopText = parseTopText();
            }
            this.showText = parseTopText;
        }
        if (TextUtils.isEmpty(this.showText)) {
            this.showText = parseTextUniversalDetail();
        }
        if (TextUtils.isEmpty(this.showText)) {
            this.showText = (CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(cl.f21923a).j(null);
        }
        PLog.logI("ExpandTextComponent", "initView: showText = " + ((Object) this.showText), "0");
        if (!TextUtils.isEmpty(this.showText)) {
            this.expandTextView.setVisibility(0);
            this.expandTextView.b(2, this.showText, this.isExpand, false, null);
        } else {
            this.expandTextView.setVisibility(8);
        }
        this.expandTextView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.cm

            /* renamed from: a  reason: collision with root package name */
            private final ExpandTextComponent f21924a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21924a.lambda$initExpandText$3$ExpandTextComponent(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21924a = this;
            }
        });
    }

    private void initView(View view) {
        this.expandTextView = (ExpandTextView) view.findViewById(R.id.pdd_res_0x7f09185a);
        this.vsPsycho = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ea9);
        this.expandTextView.c(ScreenUtil.getDisplayWidth(this.mContext) - ScreenUtil.dip2px(98.0f));
        this.expandTextView.setShadowLayer(ScreenUtil.dip2px(1.0f), 0.0f, ScreenUtil.dip2px(1.0f), 1694498816);
    }

    private boolean isMall() {
        return TextUtils.equals(getProps().b, "pxq_mall_update");
    }

    private CharSequence parseTextUniversalDetail() {
        Bundle bundle = (Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(ch.f21919a).h(ci.f21920a).h(cj.f21921a).j(null);
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.mContext);
        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) JSONFormatUtils.fromJson(bundle.getString("text_area_universal_detail", com.pushsdk.a.d), UniversalDetailConDef.class);
        if (universalDetailConDef == null) {
            return null;
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (com.xunmeng.pinduoduo.social.common.util.a.c(content)) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type)) {
                    if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                        String text = universalElementDef.getText();
                        if (!TextUtils.isEmpty(text)) {
                            sb.append(text);
                        }
                    } else if (TextUtils.equals(type, "image")) {
                        com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(this.expandTextView, universalElementDef.getImgUrl(), ScreenUtil.dip2px(universalElementDef.getImgWidth()), ScreenUtil.dip2px(universalElementDef.getImgHeight()), null);
                        sb.append("#");
                        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), eVar);
                    } else if (TextUtils.equals(type, "space")) {
                        int width = universalElementDef.getWidth();
                        sb.append("#");
                        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(width)));
                    }
                }
            }
        }
        d.d(sb.toString());
        return d.r();
    }

    private CharSequence parseTopText() {
        Bundle bundle = (Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(cn.f21925a).h(co.f21926a).h(cp.f21927a).j(null);
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.mContext);
        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) JSONFormatUtils.fromJson(bundle.getString("top_text", com.pushsdk.a.d), UniversalDetailConDef.class);
        if (universalDetailConDef == null) {
            return null;
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (com.xunmeng.pinduoduo.social.common.util.a.c(content)) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type)) {
                    if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                        String text = universalElementDef.getText();
                        if (!TextUtils.isEmpty(text)) {
                            sb.append(text);
                        }
                    } else if (TextUtils.equals(type, "image")) {
                        com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(this.expandTextView, universalElementDef.getImgUrl(), ScreenUtil.dip2px(universalElementDef.getImgWidth()), ScreenUtil.dip2px(universalElementDef.getImgHeight()), null);
                        sb.append("#");
                        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), eVar);
                    } else if (TextUtils.equals(type, "space")) {
                        int width = universalElementDef.getWidth();
                        sb.append("#");
                        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(width)));
                    }
                }
            }
        }
        d.d(sb.toString());
        return d.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showPsyChoDialog */
    public void bridge$lambda$0$ExpandTextComponent() {
        if (getActivity() != null && this.psychoQuizBean != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result_extra_text", this.psychoQuizBean.getResultExtraText());
                jSONObject.put("result_text", this.psychoQuizBean.getResultText());
                jSONObject.put("result_detail_text", this.psychoQuizBean.getResultDetailText());
                jSONObject.put("can_one_click_publish", false);
                jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, 1);
            } catch (JSONException e) {
                PLog.e("ExpandTextComponent", "showPsyChoDialog", e);
            }
            com.xunmeng.pinduoduo.popup.j.w().b("magic_camera_qa_result.html?lego_type=v8&lego_ssr_api=/api/social_lego_b/get_config/magic_camera_qa_result&lego_minversion=5.57.0&minversion=5.57.0&pageName=magic_camera_qa_result&lego_cache_enable=1").e(jSONObject).o(500).A(getActivity());
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074YN", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$callElementClickAction$4$ExpandTextComponent(String str, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        PLog.logI("ExpandTextComponent", "callElementClickAction onClick linkUrl = " + str, "0");
        if (!TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(this.mContext, str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ BigPageExtraResp.PsychoQuizBean lambda$handleBroadcastEvent$2$ExpandTextComponent(Map map) {
        return (BigPageExtraResp.PsychoQuizBean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, getProps().c);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, (View) aVar);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0569, (ViewGroup) view);
        this.rootView = N;
        initView(N);
        this.mUiView = this.rootView;
        if (TextUtils.equals(getProps().f21888a, "xqq_media_browser")) {
            initExpandText();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$0$ExpandTextComponent(Object obj) {
        return obj instanceof BigPageExtraResp;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ BigPageExtraResp lambda$handleBroadcastEvent$1$ExpandTextComponent(Object obj) {
        return (BigPageExtraResp) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$inflatePsychoView$5$ExpandTextComponent(View view) {
        bridge$lambda$0$ExpandTextComponent();
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "ExpandTextComponent";
    }
}
