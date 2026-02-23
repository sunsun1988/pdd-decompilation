package com.xunmeng.pinduoduo.social.common.view.template;

import android.content.Context;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.entity.LinkTag;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TextAreaTypeView extends FlexibleTextView {
    private int A;
    private boolean B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private JsonObject K;
    private String L;
    private int M;
    private String N;
    private com.xunmeng.pinduoduo.rich.span.o O;
    private a P;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final com.xunmeng.pinduoduo.social.common.view.template.b.a p;
    private Map<String, LinkedList<LinkTag>> q;
    private Map<String, JSONObject> r;
    private EventTrackSafetyUtils.Builder s;
    private String t;
    private String u;
    private int v;
    private String w;
    private String x;
    private String y;
    private String z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(String str, int i, boolean z, Map<String, String> map);

        void b(int i);

        void c(TextView textView, String str);
    }

    public TextAreaTypeView(Context context) {
        this(context, null);
    }

    public TextAreaTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void Q() {
        setHighlightColor(0);
        setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.l

            /* renamed from: a  reason: collision with root package name */
            private final TextAreaTypeView f22239a;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return this.f22239a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22239a = this;
            }
        });
    }

    private void U(g.a aVar, int i, int i2, int i3, int i4, UniversalTemplateTrackInfo universalTemplateTrackInfo) {
        V(aVar, i, i2, 0, 0, i3, i4, universalTemplateTrackInfo);
    }

    private void W(g.a aVar, int i, int i2, int i3, int i4, String str, UniversalTemplateTrackInfo universalTemplateTrackInfo) {
        aa(aVar, i, i2, 0, 0, 0, i3, i4, str, universalTemplateTrackInfo);
    }

    private void aa(g.a aVar, int i, int i2, int i3, int i4, int i5, int i6, final int i7, final String str, final UniversalTemplateTrackInfo universalTemplateTrackInfo) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(this.z)) {
            if (ab(this.A)) {
                V(aVar, i, i2, i3, i4, i6, this.A, universalTemplateTrackInfo);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.rich.span.r rVar = new com.xunmeng.pinduoduo.rich.span.r(i3, i4, i5, new View.OnClickListener(this, str, universalTemplateTrackInfo, i7) { // from class: com.xunmeng.pinduoduo.social.common.view.template.r

            /* renamed from: a  reason: collision with root package name */
            private final TextAreaTypeView f22244a;
            private final String b;
            private final UniversalTemplateTrackInfo c;
            private final int d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22244a.e(this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22244a = this;
                this.b = str;
                this.c = universalTemplateTrackInfo;
                this.d = i7;
            }
        });
        rVar.a(i6);
        aVar.n(i, i2, rVar);
    }

    private void ac() {
        setLongClickable(false);
        Map<String, LinkedList<LinkTag>> map = this.q;
        if (map == null) {
            this.q = new LinkedHashMap();
        } else if (!map.isEmpty()) {
            this.q.clear();
        }
        Map<String, JSONObject> map2 = this.r;
        if (map2 == null) {
            this.r = new LinkedHashMap();
        } else if (!map2.isEmpty()) {
            this.r.clear();
        }
        this.s = null;
        this.t = null;
        this.z = null;
        this.A = -1;
        this.x = null;
        this.y = null;
        this.B = false;
        this.C = false;
        this.D = 0;
        this.E = 10;
        this.F = 10;
        this.G = 10;
        this.H = 10;
        this.I = 10;
        this.J = 10;
        this.u = null;
        this.v = -1;
        this.K = null;
        this.L = null;
        this.M = 2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:29|30|(1:32)(10:148|(2:150|(1:152))|34|35|36|37|(3:39|(6:43|44|45|(1:47)(1:50)|48|49)|54)(2:59|(6:61|(1:65)|66|(1:92)(1:72)|73|(8:75|(1:91)(1:79)|80|(1:83)|84|85|86|87))(2:93|(2:95|(4:97|98|99|100))(2:104|(4:106|(1:122)(1:112)|113|(4:115|116|117|118))(2:123|(2:125|(4:127|128|129|130))(2:134|(2:136|(6:138|139|140|141|56|57)))))))|55|56|57)|33|34|35|36|37|(0)(0)|55|56|57) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d8, code lost:
        if (r23.x != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0127, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0128, code lost:
        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void R(com.xunmeng.pinduoduo.social.common.view.expand.e r24, final java.util.List<com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef> r25, int r26, final int r27, int r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1155
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.R(com.xunmeng.pinduoduo.social.common.view.expand.e, java.util.List, int, int, int, boolean):void");
    }

    private void S(String str, String str2, String str3, JSONObject jSONObject, boolean z) {
        int optInt;
        String str4 = str2;
        String str5 = str3;
        LinkedList linkedList = new LinkedList();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752g\u0005\u0007%s\u0005\u0007%s", "0", str4, str5);
        if (z) {
            int o = com.xunmeng.pinduoduo.aop_defensor.l.o(str4, "text_area_desc_") + com.xunmeng.pinduoduo.aop_defensor.l.m(String.valueOf(10));
            Matcher matcher = com.xunmeng.pinduoduo.social.common.util.x.a().matcher(str5);
            int i = 0;
            while (matcher.find()) {
                String group = matcher.group();
                LinkTag linkTag = new LinkTag();
                linkTag.setUrl(group);
                if (jSONObject != null && -1 != (optInt = jSONObject.optInt("font_size", -1))) {
                    linkTag.setFontSize(optInt);
                }
                String str6 = "#" + i + ImString.get(R.string.app_social_common_comment_link_image_placeholder);
                linkTag.setLink(str6);
                str5 = str5.replaceFirst(group.replace("?", "\\?"), str6);
                int indexOf = str5.indexOf(str6);
                linkTag.setStart(indexOf);
                linkTag.setEnd(indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m(str6));
                linkTag.setHostStart(this.D);
                linkedList.add(linkTag);
                i++;
                str4 = com.xunmeng.pinduoduo.aop_defensor.i.b(str4, 0, com.xunmeng.pinduoduo.aop_defensor.l.m("text_area_desc_") + o) + str5;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.q, str4, linkedList);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.r, str4, jSONObject);
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(str, "text_area_desc_") && !TextUtils.equals(str, "text_area_tag_")) {
                if (TextUtils.equals(str, "text_area_img_") || TextUtils.equals(str, "text_area_icon_font_") || TextUtils.equals(str, "text_area_fake_space_") || TextUtils.equals(str, "text_area_avatar_list_")) {
                    this.D += com.xunmeng.pinduoduo.aop_defensor.l.m(this.w);
                    return;
                }
                return;
            }
            this.D += com.xunmeng.pinduoduo.aop_defensor.l.m(str5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0848, code lost:
        if ((-1) != r11.A) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x041e, code lost:
        if (r0 >= 0.0f) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x081c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0831  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void T(java.lang.StringBuilder r51, com.xunmeng.pinduoduo.social.common.view.expand.e r52) {
        /*
            Method dump skipped, instructions count: 2548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.T(java.lang.StringBuilder, com.xunmeng.pinduoduo.social.common.view.expand.e):void");
    }

    private void V(g.a aVar, int i, int i2, int i3, int i4, int i5, final int i6, final UniversalTemplateTrackInfo universalTemplateTrackInfo) {
        com.xunmeng.pinduoduo.rich.span.r rVar = new com.xunmeng.pinduoduo.rich.span.r(i3, i4, 0, new View.OnClickListener(this, universalTemplateTrackInfo, i6) { // from class: com.xunmeng.pinduoduo.social.common.view.template.q

            /* renamed from: a  reason: collision with root package name */
            private final TextAreaTypeView f22243a;
            private final UniversalTemplateTrackInfo b;
            private final int c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22243a.f(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22243a = this;
                this.b = universalTemplateTrackInfo;
                this.c = i6;
            }
        });
        rVar.a(i5);
        aVar.n(i, i2, rVar);
    }

    private boolean ab(int i) {
        if (9 != i && 11 != i) {
            return false;
        }
        return true;
    }

    private boolean ad() {
        if (this.J > 10 && 10 == this.E && 10 == this.G && 10 == this.F && 10 == this.I) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ae */
    public void h(List<UniversalElementDef> list, int i) {
        TextPaint textPaint = new TextPaint();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (z) {
                V.remove();
            } else if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type)) {
                    if (TextUtils.equals(type, "avatar_list")) {
                        int imgWidth = universalElementDef.getImgWidth();
                        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(universalElementDef.getAvatarList());
                        for (int i4 = 0; i4 < u; i4++) {
                            if (i4 == 0) {
                                i3 += ScreenUtil.dip2px(imgWidth);
                            } else {
                                i3 = (int) (i3 + (ScreenUtil.dip2px(imgWidth) * 0.65f));
                            }
                        }
                        if (!af(i3, i)) {
                            i2 = universalElementDef.getGroupId();
                            V.remove();
                            z = true;
                        }
                    } else if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                        String text = universalElementDef.getText();
                        int ag = ag(universalElementDef);
                        if (!TextUtils.isEmpty(text)) {
                            textPaint.setTextSize(ScreenUtil.dip2px(ag));
                            i3 = (int) (i3 + textPaint.measureText(text));
                            if (!af(i3, i)) {
                                i2 = universalElementDef.getGroupId();
                                V.remove();
                                z = true;
                            }
                        }
                    } else if (TextUtils.equals(type, "image")) {
                        String imgUrl = universalElementDef.getImgUrl();
                        int imgWidth2 = universalElementDef.getImgWidth();
                        if (!TextUtils.isEmpty(imgUrl)) {
                            i3 += ScreenUtil.dip2px(imgWidth2);
                            if (!af(i3, i)) {
                                i2 = universalElementDef.getGroupId();
                                V.remove();
                                z = true;
                            }
                        }
                    } else if (TextUtils.equals(type, "iconfont")) {
                        String iconValue = universalElementDef.getIconValue();
                        int ag2 = ag(universalElementDef);
                        if (!TextUtils.isEmpty(iconValue)) {
                            i3 += ScreenUtil.dip2px(ag2);
                            if (!af(i3, i)) {
                                i2 = universalElementDef.getGroupId();
                                V.remove();
                                z = true;
                            }
                        }
                    } else if (TextUtils.equals(type, "space")) {
                        int width = universalElementDef.getWidth();
                        if (width > 0) {
                            i3 += ScreenUtil.dip2px(width);
                            if (!af(i3, i)) {
                                i2 = universalElementDef.getGroupId();
                                V.remove();
                                z = true;
                            }
                        }
                    } else if (TextUtils.equals(type, "tag")) {
                        String text2 = universalElementDef.getText();
                        int ag3 = ag(universalElementDef);
                        if (!TextUtils.isEmpty(text2)) {
                            textPaint.setTextSize(ScreenUtil.dip2px(ag3));
                            i3 = (int) (i3 + textPaint.measureText(text2));
                            if (!af(i3, i)) {
                                i2 = universalElementDef.getGroupId();
                                V.remove();
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        if (i2 > 0) {
            for (int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u2 >= 0; u2--) {
                if (((UniversalElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u2)).getGroupId() == i2) {
                    list.remove(u2);
                }
            }
        }
    }

    private boolean af(int i, int i2) {
        if (i + 3 < i2) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m && getMovementMethod() != null) {
            getMovementMethod().onTouchEvent(this, (Spannable) getText(), motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public TextAreaTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = ci.J();
        this.k = ci.ak();
        this.l = ci.at();
        this.m = ci.aw();
        this.n = ci.aU();
        this.o = ci.ba();
        this.v = -1;
        this.p = new com.xunmeng.pinduoduo.social.common.view.template.b.a(this);
        Q();
    }

    private int ag(UniversalElementDef universalElementDef) {
        int fontSize = universalElementDef.getFontSize();
        int smallFontSize = universalElementDef.getSmallFontSize();
        if (ah() && smallFontSize > 0) {
            return smallFontSize;
        }
        return fontSize;
    }

    private boolean ah() {
        if (ScreenUtil.getDisplayWidth(getContext()) < ScreenUtil.dip2px(360.0f)) {
            return true;
        }
        return false;
    }

    public void a(com.xunmeng.pinduoduo.social.common.view.expand.e eVar, ComplexElementDef complexElementDef, EventTrackSafetyUtils.Builder builder, String str, int i, int i2, int i3) {
        ac();
        if (complexElementDef == null) {
            setVisibility(8);
            return;
        }
        List<UniversalElementDef> content = complexElementDef.getContent();
        if (com.xunmeng.pinduoduo.social.common.util.a.c(content)) {
            setVisibility(8);
            return;
        }
        if (builder == null) {
            builder = EventTrackSafetyUtils.with(getContext());
        }
        this.s = builder;
        this.t = str;
        this.w = "#";
        this.C = com.xunmeng.pinduoduo.social.common.util.ag.g(complexElementDef.getContent());
        this.z = complexElementDef.getLinkUrl();
        this.A = complexElementDef.getJumpType();
        this.x = complexElementDef.getHighLightFontColor();
        this.y = complexElementDef.getHighlightBgColor();
        R(eVar, content, i, i2, i3, false);
    }

    public void b(com.xunmeng.pinduoduo.social.common.view.expand.e eVar, UniversalDetailConDef universalDetailConDef, EventTrackSafetyUtils.Builder builder, String str, int i, int i2, int i3) {
        ac();
        if (universalDetailConDef == null) {
            setVisibility(8);
            return;
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (com.xunmeng.pinduoduo.social.common.util.a.c(content)) {
            setVisibility(8);
            return;
        }
        if (builder == null) {
            builder = EventTrackSafetyUtils.with(getContext());
        }
        this.s = builder;
        this.t = str;
        this.w = "#";
        this.B = universalDetailConDef.isCanCopy();
        this.C = com.xunmeng.pinduoduo.social.common.util.ag.g(universalDetailConDef.getContent());
        this.z = universalDetailConDef.getLinkUrl();
        this.A = universalDetailConDef.getJumpType();
        this.x = universalDetailConDef.getHighLightFontColor();
        this.y = universalDetailConDef.getHighlightBgColor();
        R(eVar, content, i, i2, i3, universalDetailConDef.isUgcTail());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str, UniversalTemplateTrackInfo universalTemplateTrackInfo, int i, View view) {
        a aVar;
        EventTrackSafetyUtils.Builder builder;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Map<String, String> map = null;
        if (!TextUtils.isEmpty(str)) {
            if (universalTemplateTrackInfo != null && universalTemplateTrackInfo.clickTrackRequired() && (builder = this.s) != null) {
                map = builder.pageElSn(universalTemplateTrackInfo.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(universalTemplateTrackInfo.getParams())).click().track();
            }
            a aVar2 = this.P;
            if (aVar2 != null) {
                aVar2.a(str, i, false, map);
            }
        } else if (!TextUtils.isEmpty(this.z) && (aVar = this.P) != null) {
            aVar.a(null, -1, true, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(UniversalTemplateTrackInfo universalTemplateTrackInfo, int i, View view) {
        EventTrackSafetyUtils.Builder builder;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (universalTemplateTrackInfo != null && universalTemplateTrackInfo.clickTrackRequired() && (builder = this.s) != null) {
            builder.pageElSn(universalTemplateTrackInfo.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(universalTemplateTrackInfo.getParams())).click().track();
        }
        a aVar = this.P;
        if (aVar != null) {
            aVar.b(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(String str, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        RouterService.getInstance().go(getContext(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.P != null && this.B && !TextUtils.isEmpty(this.u)) {
            this.P.c(this, this.u);
            return true;
        }
        return true;
    }

    public void setTextAreaLinkTouchCallback(com.xunmeng.pinduoduo.rich.span.o oVar) {
        this.O = oVar;
    }

    public void setTextAreaTypeCallback(a aVar) {
        this.P = aVar;
    }

    public boolean d() {
        return this.C;
    }

    public com.xunmeng.pinduoduo.social.common.view.template.b.a getTextViewRender() {
        return this.p;
    }
}
