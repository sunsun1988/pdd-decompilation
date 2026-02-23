package com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.scheduler;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PluginReadyImprResult {
    public String ackId;
    public String bizType;
    public int code;
    public MWidgetState mWidgetState;
    public List<MsgState> msgList;
    public int occasion;
    public String reason;
    public String requestId;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ImprParam {
        public MsgState msgState;
        public JSONObject trackJson;
        public JSONObject trackParam;

        public void appendParam(JSONObject jSONObject) {
            if (this.trackParam == null) {
                this.trackParam = jSONObject;
            } else if (jSONObject == null) {
            } else {
                try {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        this.trackParam.put(next, jSONObject.opt(next));
                    }
                } catch (Exception e) {
                    Logger.e("MRS.ImprParam", e);
                }
            }
        }

        public g.b convert() {
            g.d convert;
            MsgState msgState = this.msgState;
            if (msgState == null) {
                convert = null;
            } else {
                convert = msgState.convert();
            }
            g.b bVar = new g.b(convert, this.trackJson);
            bVar.c(this.trackParam);
            return bVar;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class MWidgetState {
        public String firstShowElementSn;

        public g.c convert() {
            return new g.c(this.firstShowElementSn);
        }

        public String toString() {
            return "MWidgetState{firstShowElementSn='" + this.firstShowElementSn + "'}";
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class MsgState {
        public Object extra;
        public String msgId;
        public boolean quotaCount;

        public g.d convert() {
            g.d dVar = new g.d();
            dVar.f(this.msgId);
            dVar.d(this.extra);
            dVar.b("local");
            dVar.h(this.quotaCount);
            return dVar;
        }
    }

    private List<g.d> convertMsgList(List<MsgState> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            MsgState msgState = (MsgState) V.next();
            if (msgState != null) {
                arrayList.add(msgState.convert());
            }
        }
        return arrayList;
    }

    public g convert() {
        g.c convert;
        g.a q = g.q();
        g.a c = q.b(this.code).h("local_notification").d(this.reason).c(convertMsgList(this.msgList));
        MWidgetState mWidgetState = this.mWidgetState;
        if (mWidgetState == null) {
            convert = null;
        } else {
            convert = mWidgetState.convert();
        }
        c.e(convert).f(this.ackId).g(this.bizType).i(this.requestId).j(this.occasion);
        return q.a();
    }
}
