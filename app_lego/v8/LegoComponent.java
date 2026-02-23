package com.xunmeng.pinduoduo.app_lego.v8;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.lego.v8.core.al;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.m2.core.ah;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoComponent extends YogaLayoutV8 implements com.xunmeng.pinduoduo.lego.service.d {

    /* renamed from: a  reason: collision with root package name */
    static String f7511a = "LegoV8.LegoComponent";
    static String b = "__lego_p_new_component";
    static String c = "__lego_p_update_component";
    static String d = "__lego_p_did_mount";
    static String e = "__lego_p_did_unmount";
    static String f = "__lego_p_destory_component";
    static String g = "__lego_p_all_registered_compnent";
    static String h = "__lego_p_did_unbind";
    static String i = "componentID";
    static String j = "instanceID";
    static String k = "props";
    static String l = "key";
    private com.xunmeng.pinduoduo.lego.v8.component.a r;
    private int s;
    private int t;
    private Integer u;
    private com.xunmeng.pinduoduo.lego.v8.core.c w;
    private com.xunmeng.pinduoduo.lego.v8.utils.d x;
    private Context y;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LegoComponent(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, Context context, int i2, Object obj, Integer num) {
        this(cVar, dVar, context, i2, obj, num, false, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LegoComponent(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, Context context, int i2, Object obj, Integer num, boolean z, int i3, int i4) {
        this(cVar, dVar, context, i2, obj, num, z, i3, i4, null);
    }

    LegoComponent(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, Context context, int i2, Object obj, Integer num, boolean z, int i3, int i4, String str) {
        super(cVar.bI());
        String str2;
        this.u = null;
        this.w = cVar;
        this.x = dVar;
        this.y = context;
        this.t = i2;
        if (cVar.aQ()) {
            com.xunmeng.pinduoduo.lego.v8.utils.k.i(this, true);
        }
        String str3 = b;
        ah ahVar = (ah) cVar.cl(str3);
        if (ahVar != null && cVar.cf() != null) {
            ah[] ahVarArr = new ah[1];
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(i), new ah(i2));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(k), obj instanceof ah ? (ah) obj : com.xunmeng.el.v8.c.a.e(obj));
            if (str != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(l), new ah(str));
            }
            ahVarArr[0] = ah.ba(hashMap);
            String str4 = f7511a;
            dVar.c(str4, 111201, i2 + " start sendExprEvent: " + str3);
            try {
                ah x = cVar.cf().x(ahVar, ahVarArr);
                if (x == null || x.aF != 5 || x.aE == null || x.aJ != 2) {
                    return;
                }
                this.s = ((ah) x.aE[1]).bt();
                al alVar = new al();
                alVar.a(cVar);
                Node node = (Node) ((ah) x.aE[0]).az;
                if (z) {
                    node.getAttributeModel().ga(4, i3);
                    node.getAttributeModel().ga(10, i4);
                }
                com.xunmeng.pinduoduo.lego.v8.component.a d2 = alVar.d(node);
                this.r = d2;
                if (d2 != null && d2.getView() != null) {
                    this.r.getView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoComponent.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(View view) {
                            LegoComponent.this.A(LegoComponent.d);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(View view) {
                        }
                    });
                    addView(this.r.getView(), getDefaultParams());
                    setTag(num);
                    return;
                }
                String str5 = this.r == null ? " baseComponent null" : " baseComponent.getView() null";
                String str6 = f7511a;
                StringBuilder sb = new StringBuilder();
                sb.append(this.t);
                str2 = " ";
                try {
                    sb.append(str2);
                    sb.append(this.s);
                    sb.append(str5);
                    dVar.a(str6, 111203, sb.toString());
                } catch (Exception e2) {
                    e = e2;
                    String str7 = f7511a;
                    dVar.a(str7, 111202, this.t + str2 + this.s + " start sendExprEvent exception: " + str3);
                    B(cVar, dVar, context, str3, e, hashMap);
                }
            } catch (Exception e3) {
                e = e3;
                str2 = " ";
            }
        } else {
            String str8 = f7511a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i2);
            sb2.append(" ");
            sb2.append(str3);
            sb2.append(" function null ");
            sb2.append(ahVar == null);
            sb2.append(", expression null ");
            sb2.append(cVar.cf() == null);
            dVar.a(str8, 111201, sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str) {
        boolean z;
        ah ahVar = (ah) this.w.cl(str);
        boolean z2 = true;
        if (ahVar != null && this.w.cf() != null) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(j), new ah(this.s));
            ah[] ahVarArr = {ah.ba(hashMap)};
            com.xunmeng.pinduoduo.lego.v8.utils.d dVar = this.x;
            String str2 = f7511a;
            dVar.c(str2, 111201, this.t + " " + this.s + " start sendExprEvent: " + str);
            try {
                this.w.cf().x(ahVar, ahVarArr);
                return;
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = this.x;
                String str3 = f7511a;
                dVar2.a(str3, 111202, this.t + " " + this.s + " start sendExprEvent exception: " + str);
                B(this.w, this.x, this.y, str, e2, hashMap);
                return;
            }
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar3 = this.x;
        String str4 = f7511a;
        StringBuilder sb = new StringBuilder();
        sb.append(this.t);
        sb.append(" ");
        sb.append(this.s);
        sb.append(" ");
        sb.append(str);
        sb.append(" function null ");
        if (ahVar == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", expression null ");
        if (this.w.cf() != null) {
            z2 = false;
        }
        sb.append(z2);
        dVar3.a(str4, 111201, sb.toString());
    }

    private static void B(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, Context context, String str, Exception exc, Object obj) {
        String str2;
        String str3 = f7511a;
        dVar.b(str3, 111202, "sendExprEvent: " + str, exc);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "message", str);
        if (obj != null) {
            str2 = obj.toString();
        } else {
            str2 = "data is null";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "param", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
        String at = cVar.at();
        if (!TextUtils.isEmpty(at)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_version", at);
        }
        if (cVar.cf() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "expr_type", cVar.cf().c.t());
        }
        com.xunmeng.pinduoduo.lego.v8.core.a bz = cVar.bz();
        bz.g(cVar, context, 1003, "sendExprEvent Exception： " + str, hashMap);
    }

    private static YogaFlexLayout.a getDefaultParams() {
        YogaFlexLayout.a aVar = new YogaFlexLayout.a(-1, -1);
        z(aVar);
        return aVar;
    }

    public static List<com.xunmeng.pinduoduo.lego.service.d> p(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, Context context, ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        String str = g;
        ah ahVar = (ah) cVar.cl(str);
        if (ahVar != null && cVar.cf() != null) {
            String str2 = f7511a;
            dVar.c(str2, 111201, "start sendExprEvent: " + str);
            try {
                ah x = cVar.cf().x(ahVar, new ah[0]);
                if (x != null && x.aF == 5 && x.aE != null && x.aJ > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < x.aJ; i3++) {
                        LegoComponent legoComponent = new LegoComponent(cVar, dVar, context, ((ah) x.aE[i3]).bt(), null, Integer.valueOf(i2));
                        i2++;
                        arrayList.add(legoComponent);
                        viewGroup.addView(legoComponent.getView());
                    }
                }
            } catch (Exception e2) {
                B(cVar, dVar, context, str, e2, null);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.d
    public View getView() {
        String str;
        com.xunmeng.pinduoduo.lego.v8.component.a aVar = this.r;
        if (aVar != null && aVar.getView() != null) {
            com.xunmeng.pinduoduo.lego.v8.utils.d dVar = this.x;
            String str2 = f7511a;
            dVar.c(str2, 111202, this.t + " " + this.s + " getView success");
            return this;
        }
        if (this.r == null) {
            str = " getView baseComponent null";
        } else {
            str = " getView baseComponent.getView() null";
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = this.x;
        String str3 = f7511a;
        dVar2.a(str3, 111203, this.t + " " + this.s + str);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.d
    public void n() {
        A(e);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.d
    public void o() {
        boolean z;
        String str = f;
        ah ahVar = (ah) this.w.cl(str);
        boolean z2 = true;
        if (ahVar != null && this.w.cf() != null) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(j), new ah(this.s));
            ah[] ahVarArr = {ah.ba(hashMap)};
            com.xunmeng.pinduoduo.lego.v8.utils.d dVar = this.x;
            String str2 = f7511a;
            dVar.c(str2, 111201, this.t + " " + this.s + " start sendExprEvent: " + str);
            try {
                this.w.cf().x(ahVar, ahVarArr);
                return;
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = this.x;
                String str3 = f7511a;
                dVar2.a(str3, 111202, this.t + " " + this.s + " start sendExprEvent exception: " + str);
                B(this.w, this.x, this.y, str, e2, null);
                return;
            }
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar3 = this.x;
        String str4 = f7511a;
        StringBuilder sb = new StringBuilder();
        sb.append(this.t);
        sb.append(" ");
        sb.append(this.s);
        sb.append(" onDestroy function null ");
        if (ahVar == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", expression null ");
        if (this.w.cf() != null) {
            z2 = false;
        }
        sb.append(z2);
        dVar3.a(str4, 111201, sb.toString());
    }

    public LegoComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = null;
    }

    public LegoComponent(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.u = null;
    }

    private static void z(YogaFlexLayout.a aVar) {
        if (!aVar.g()) {
            aVar.e(55, "100%");
        }
        if (!aVar.h()) {
            aVar.e(20, "100%");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.lego.service.d m(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, Context context, int i2, Object obj, Integer num, boolean z, int i3, int i4, String str, com.xunmeng.pinduoduo.lego.service.d dVar2) {
        ah e2;
        if (dVar2 == null) {
            return new LegoComponent(cVar, dVar, context, i2, obj, num, z, i3, i4, str);
        }
        String str2 = b;
        String str3 = h;
        ah ahVar = (ah) cVar.cl(str2);
        ah ahVar2 = (ah) cVar.cl(str3);
        if (ahVar != null && ahVar2 != null && cVar.cf() != null) {
            ah[] ahVarArr = new ah[1];
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(i), new ah(i2));
            if (obj instanceof ah) {
                e2 = (ah) obj;
            } else {
                e2 = com.xunmeng.el.v8.c.a.e(obj);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(k), e2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new ah(l), new ah(str));
            ahVarArr[0] = ah.ba(hashMap);
            HashMap hashMap2 = new HashMap();
            int instanceID = dVar2.getInstanceID();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, new ah(j), new ah(instanceID));
            ah[] ahVarArr2 = {ah.ba(hashMap2)};
            try {
                String str4 = f7511a;
                dVar.c(str4, 111201, i2 + " start sendExprEvent: " + str3);
                cVar.cf().x(ahVar2, ahVarArr2);
                try {
                    String str5 = f7511a;
                    dVar.c(str5, 111201, i2 + " start sendExprEvent: " + str2);
                    ah x = cVar.cf().x(ahVar, ahVarArr);
                    if (x == null || x.aF != 5 || x.aE == null || x.aJ != 2) {
                        return null;
                    }
                    al alVar = new al();
                    alVar.a(cVar);
                    Node node = (Node) ((ah) x.aE[0]).az;
                    if (z) {
                        node.getAttributeModel().ga(4, i3);
                        node.getAttributeModel().ga(10, i4);
                    }
                    alVar.e(node, ((LegoComponent) dVar2).r, true);
                    ((LegoComponent) dVar2).s = ((ah) x.aE[1]).bt();
                    return dVar2;
                } catch (Exception e3) {
                    String str6 = f7511a;
                    dVar.a(str6, 111202, i2 + " " + instanceID + " start sendExprEvent exception: " + str2);
                    B(cVar, dVar, context, str2, e3, hashMap);
                    return null;
                }
            } catch (Exception e4) {
                String str7 = f7511a;
                dVar.a(str7, 111202, i2 + " " + instanceID + " start sendExprEvent exception: " + str3);
                B(cVar, dVar, context, str3, e4, hashMap2);
                return null;
            }
        }
        String str8 = f7511a;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(" ");
        sb.append(str2);
        sb.append(" function null ");
        sb.append(ahVar == null);
        sb.append(", expression null ");
        sb.append(cVar.cf() == null);
        sb.append(", key ");
        sb.append(str);
        dVar.a(str8, 111201, sb.toString());
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.d
    public int getInstanceID() {
        return this.s;
    }
}
