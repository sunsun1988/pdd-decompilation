package com.xunmeng.pinduoduo.timeline.new_moments.d;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.r.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class b extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    protected final boolean s = com.xunmeng.pinduoduo.timeline.b.ap.J();
    protected final boolean t = com.xunmeng.pinduoduo.social.common.util.y.C();
    public Moment u;

    private boolean p(Moment.AtInfo atInfo) {
        UniversalDetailConDef atText;
        return (atInfo == null || atInfo.getAtText() == null || (atText = atInfo.getAtText()) == null || com.xunmeng.pinduoduo.social.common.util.a.c(atText.getContent())) ? false : true;
    }

    private boolean q() {
        Moment moment = this.u;
        if (moment != null && (!com.xunmeng.pinduoduo.social.common.util.a.c(moment.getRemindList()) || this.u.getRemindText() != null)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> v() {
        ArrayList arrayList = new ArrayList(0);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V((List) a.C0881a.a(this.u).g(c.f24291a).c(Collections.emptyList()));
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null) {
                com.xunmeng.pinduoduo.social.new_moments.a.a aVar = null;
                String type = universalDetailConDef.getType();
                if (!TextUtils.equals(type, "text_area") && !TextUtils.equals(type, "text_link_area")) {
                    if (TextUtils.equals(type, "image_area")) {
                        aVar = new com.xunmeng.pinduoduo.social.new_moments.a.ag();
                    } else if (TextUtils.equals(type, "video_area")) {
                        aVar = new com.xunmeng.pinduoduo.social.new_moments.a.al();
                    } else if (TextUtils.equals(type, "card")) {
                        aVar = new com.xunmeng.pinduoduo.social.new_moments.a.ad();
                    } else if (TextUtils.equals(type, "refer_friends")) {
                        aVar = new com.xunmeng.pinduoduo.social.new_moments.a.ai();
                    } else if (TextUtils.equals(type, "score_area")) {
                        aVar = new com.xunmeng.pinduoduo.social.new_moments.a.aj();
                    } else if (TextUtils.equals(type, "line_area")) {
                        aVar = new com.xunmeng.pinduoduo.social.new_moments.a.ah();
                    }
                } else {
                    aVar = new com.xunmeng.pinduoduo.social.new_moments.a.ak();
                }
                if (aVar != null) {
                    aVar.e(universalDetailConDef);
                    aVar.c(this.u);
                    arrayList.add(aVar);
                }
                if (TextUtils.equals(type, "card")) {
                    arrayList.addAll(x());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> w() {
        Moment.AtGuide atGuide;
        ArrayList arrayList = new ArrayList(0);
        Moment.AtInfo atInfo = (Moment.AtInfo) a.C0881a.a(this.u).g(d.f24297a).b();
        if (p(atInfo)) {
            com.xunmeng.pinduoduo.social.new_moments.a.bd bdVar = new com.xunmeng.pinduoduo.social.new_moments.a.bd();
            bdVar.c(this.u);
            bdVar.e(atInfo.getAtText());
            arrayList.add(bdVar);
        } else if (q()) {
            com.xunmeng.pinduoduo.social.new_moments.a.bc bcVar = new com.xunmeng.pinduoduo.social.new_moments.a.bc();
            bcVar.c(this.u);
            bcVar.f = (String) a.C0881a.a(this.u).g(e.f24298a).b();
            bcVar.j((List) a.C0881a.a(this.u).g(f.f24299a).b());
            arrayList.add(bcVar);
        }
        if (atInfo != null && (atGuide = atInfo.getAtGuide()) != null) {
            com.xunmeng.pinduoduo.social.new_moments.a.bb bbVar = new com.xunmeng.pinduoduo.social.new_moments.a.bb();
            bbVar.c(this.u);
            bbVar.f = atGuide;
            arrayList.add(bbVar);
        }
        if (a.C0881a.a(this.u).g(g.f24300a).b() != null) {
            com.xunmeng.pinduoduo.social.new_moments.a.bh bhVar = new com.xunmeng.pinduoduo.social.new_moments.a.bh();
            bhVar.c(this.u);
            arrayList.add(bhVar);
        }
        List<User> list = (List) a.C0881a.a(this.u).g(h.f24301a).b();
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(list) && !this.t) {
            com.xunmeng.pinduoduo.social.new_moments.a.b bVar = new com.xunmeng.pinduoduo.social.new_moments.a.b();
            bVar.c(this.u);
            bVar.g(list);
            arrayList.add(bVar);
        }
        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) a.C0881a.a(this.u).g(i.f24302a).b();
        if (universalDetailConDef != null) {
            com.xunmeng.pinduoduo.social.new_moments.a.bi biVar = new com.xunmeng.pinduoduo.social.new_moments.a.bi();
            biVar.c(this.u);
            biVar.e(universalDetailConDef);
            arrayList.add(biVar);
        }
        com.xunmeng.pinduoduo.social.new_moments.a.bg bgVar = new com.xunmeng.pinduoduo.social.new_moments.a.bg();
        bgVar.c(this.u);
        arrayList.add(bgVar);
        UniversalDetailConDef universalDetailConDef2 = (UniversalDetailConDef) a.C0881a.a(this.u).g(j.f24303a).b();
        if (universalDetailConDef2 != null) {
            com.xunmeng.pinduoduo.social.new_moments.a.bf bfVar = new com.xunmeng.pinduoduo.social.new_moments.a.bf();
            bfVar.c(this.u);
            bfVar.e(universalDetailConDef2);
            arrayList.add(bfVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> x() {
        ArrayList arrayList = new ArrayList(0);
        Moment moment = this.u;
        if (moment == null || TextUtils.isEmpty(moment.getBroadcastSn())) {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void y(String str) {
        if (this.s && !TextUtils.isEmpty(str) && this.u != null) {
            UniversalDetailConDef universalDetailConDef = new UniversalDetailConDef();
            universalDetailConDef.setType("text_area");
            universalDetailConDef.setMarginTop(10);
            ArrayList arrayList = new ArrayList(0);
            UniversalElementDef universalElementDef = new UniversalElementDef();
            universalElementDef.setType(PayChannel.IconContentVO.TYPE_TEXT);
            universalElementDef.setText(str);
            universalElementDef.setFontSize(16);
            universalElementDef.setFontColor("#151516");
            arrayList.add(universalElementDef);
            universalDetailConDef.setContent(arrayList);
            this.u.setTopText(universalDetailConDef);
        }
    }
}
