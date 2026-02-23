package com.xunmeng.pinduoduo.lego.v8.component;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class af {
    private final a<?> e;

    public void a() {
        m parent = this.e.getParent();
        if (parent != null) {
            parent.onBubbleClick();
        }
    }

    public void b() {
        com.xunmeng.pinduoduo.lego.v8.parser.a attribute = this.e.getAttribute();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.e.legoContext;
        if (attribute.fO.d(35) && attribute.N.t != 7) {
            try {
                if (!attribute.dD) {
                    cVar.by().J();
                }
                if (!TextUtils.isEmpty(attribute.dc)) {
                    com.xunmeng.pinduoduo.lego.dependency.a.g().k(cVar, attribute.dc);
                } else if (cVar.cf() != null) {
                    cVar.cf().k(attribute.N, null);
                }
                this.e.trackClick();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                com.xunmeng.pinduoduo.lego.v8.core.a bz = cVar.bz();
                Context bI = cVar.bI();
                bz.f(cVar, bI, 1002, "BaseComponent handleOnClick, onClick callback exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        }
    }

    public void c(MotionEvent motionEvent) {
        float f;
        float f2;
        m parent = this.e.getParent();
        if (parent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Matrix matrix = this.e.getTouchHostView().getMatrix();
            if (!matrix.isIdentity()) {
                float[] fArr = {x, y};
                matrix.mapPoints(fArr);
                f = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0);
                f2 = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1);
            } else {
                f = x;
                f2 = y;
            }
            motionEvent.setLocation((f + this.e.getTouchHostView().getLeft()) - parent.getTouchHostView().getScrollX(), (f2 + this.e.getTouchHostView().getTop()) - parent.getTouchHostView().getScrollY());
            parent.onBubbleTouchEvent(motionEvent);
            motionEvent.setLocation(x, y);
        }
    }

    public void d(MotionEvent motionEvent) {
        Parser.Node node;
        Parser.Node node2;
        Parser.Node node3;
        int i;
        int i2;
        com.xunmeng.pinduoduo.lego.v8.parser.a attribute = this.e.getAttribute();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.e.legoContext;
        Parser.Node node4 = null;
        if (attribute.fO.d(93)) {
            node = attribute.aT;
        } else {
            node = null;
        }
        if (attribute.fO.d(96)) {
            node2 = attribute.aW;
        } else {
            node2 = null;
        }
        if (attribute.fO.d(94)) {
            node3 = attribute.aU;
        } else {
            node3 = null;
        }
        if (attribute.fO.d(95)) {
            node4 = attribute.aV;
        }
        if (node == null && node2 == null && node3 == null && node4 == null) {
            return;
        }
        View touchHostView = this.e.getTouchHostView();
        Rect rect = new Rect();
        Point point = new Point();
        JSONArray jSONArray = new JSONArray();
        rect.set(0, 0, 0, 0);
        point.set(0, 0);
        touchHostView.getGlobalVisibleRect(rect, point);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", motionEvent.getPointerId(i3));
                float x = motionEvent.getX(i3) + point.x;
                if (cVar.S != null) {
                    i = cVar.S.f16840a;
                } else {
                    i = 0;
                }
                jSONObject.put("pageX", com.xunmeng.pinduoduo.lego.v8.utils.b.x(cVar, (int) (x - i)));
                float y = motionEvent.getY(i3) + point.y;
                if (cVar.S != null) {
                    i2 = cVar.S.b;
                } else {
                    i2 = 0;
                }
                jSONObject.put("pageY", com.xunmeng.pinduoduo.lego.v8.utils.b.x(cVar, (int) (y - i2)));
                jSONObject.put("locationX", com.xunmeng.pinduoduo.lego.v8.utils.b.x(cVar, (int) motionEvent.getX(i3)));
                jSONObject.put("locationY", com.xunmeng.pinduoduo.lego.v8.utils.b.x(cVar, (int) motionEvent.getY(i3)));
                jSONArray.put(jSONObject);
            } catch (Exception unused) {
                cVar.bw().e("OnTouchListener", "lego OnTouch Error");
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("targetTouches", jSONArray);
        arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject2));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked != 6) {
                                return;
                            }
                        }
                    } else if (node4 != null) {
                        cVar.cf().s(node4, arrayList);
                        return;
                    } else {
                        return;
                    }
                } else if (node3 != null) {
                    cVar.cf().s(node3, arrayList);
                    return;
                } else {
                    return;
                }
            }
            if (node2 != null) {
                cVar.cf().s(node2, arrayList);
                return;
            }
            return;
        }
        if (node != null) {
            cVar.cf().s(node, arrayList);
        }
    }

    public af(a<?> aVar) {
        this.e = aVar;
    }
}
