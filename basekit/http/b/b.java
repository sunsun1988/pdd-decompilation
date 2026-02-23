package com.xunmeng.pinduoduo.basekit.http.b;

import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8743a = false;
    private static volatile b f = null;
    private static int g = -1;
    private static ConcurrentHashMap<String, ConcurrentHashMap<String, Integer>> h = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, ConcurrentHashMap<String, Integer>> i = new ConcurrentHashMap<>();
    private static CopyOnWriteArrayList<c> j = new CopyOnWriteArrayList<>();
    private MessageReceiver k;

    public static b c() {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    f = new b();
                }
            }
        }
        return f;
    }

    private static void l(List<InetAddress> list, String str, boolean z) {
        String str2;
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            if (z) {
                str2 = "StartFilter：";
            } else {
                str2 = "EndFilter：";
            }
            sb.append(str2);
            sb.append("(");
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            sb.append(")\n");
            Iterator V = l.V(list);
            while (V.hasNext()) {
                InetAddress inetAddress = (InetAddress) V.next();
                if (inetAddress != null) {
                    sb.append("\t");
                    sb.append(inetAddress.getHostAddress());
                }
            }
            Logger.logI("IpSelector.", sb.toString(), "0");
        }
    }

    public void b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Logger.logI("IpSelector.", "onIpScheduleListConfigUpdate:" + str, "0");
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("version");
                if (optInt < g) {
                    Logger.logW("IpSelector.", "version:" + str + " is smaller than  current Value:" + g, "0");
                    return;
                }
                g = optInt;
                h.clear();
                i.clear();
                JSONArray optJSONArray = jSONObject.optJSONArray(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                if (optJSONArray != null) {
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("host");
                            if (!TextUtils.isEmpty(optString)) {
                                JSONArray optJSONArray2 = optJSONObject.optJSONArray("blackIps");
                                if (optJSONArray2 != null) {
                                    for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                        JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                                        if (optJSONObject2 != null) {
                                            String optString2 = optJSONObject2.optString("ip");
                                            int optInt2 = optJSONObject2.optInt("rate");
                                            if (!TextUtils.isEmpty(optString2) && optInt2 >= 0 && optInt2 <= 100) {
                                                ConcurrentHashMap<String, Integer> concurrentHashMap = (ConcurrentHashMap) l.g(h, optString);
                                                if (concurrentHashMap == null) {
                                                    concurrentHashMap = new ConcurrentHashMap<>();
                                                    h.put(optString, concurrentHashMap);
                                                }
                                                concurrentHashMap.put(optString2, Integer.valueOf(optInt2));
                                            }
                                        }
                                    }
                                }
                                JSONArray optJSONArray3 = optJSONObject.optJSONArray("whiteIps");
                                if (optJSONArray3 != null) {
                                    for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                                        JSONObject optJSONObject3 = optJSONArray3.optJSONObject(i4);
                                        if (optJSONObject3 != null) {
                                            String optString3 = optJSONObject3.optString("ip");
                                            int optInt3 = optJSONObject3.optInt("rate");
                                            if (!TextUtils.isEmpty(optString3) && optInt3 >= 0 && optInt3 <= 100) {
                                                ConcurrentHashMap<String, Integer> concurrentHashMap2 = (ConcurrentHashMap) l.g(i, optString);
                                                if (concurrentHashMap2 == null) {
                                                    concurrentHashMap2 = new ConcurrentHashMap<>();
                                                    i.put(optString, concurrentHashMap2);
                                                }
                                                concurrentHashMap2.put(optString3, Integer.valueOf(optInt3));
                                            }
                                        }
                                    }
                                }
                            } else {
                                Logger.logW("IpSelector.", "parse host is null!，current Index:" + i2, "0");
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.logI("IpSelector.", l.s(e), "0");
        }
        Logger.logI("IpSelector.", "currentBlackIps:" + h.toString() + "\n currentWhiteIps:" + i.toString(), "0");
    }

    public void e(c cVar) {
        j.add(cVar);
        Logger.logI("IpSelector.", "registerIpStragegy:" + cVar.getClass().getName(), "0");
    }

    private b() {
        f8743a = AbTest.instance().isFlowControl("ab_ip_schedule_list_enable_4790", false);
        b(Configuration.getInstance().getConfiguration("Network.ip_schedule_list", null));
        AbTest.instance().addAbChangeListener(new e() { // from class: com.xunmeng.pinduoduo.basekit.http.b.b.1
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                b.f8743a = AbTest.instance().isFlowControl("ab_ip_schedule_list_enable_4790", false);
                Logger.logI("IpSelector.", "Update:enableScheduleIpList:" + b.f8743a, "0");
            }
        });
        Logger.logI("IpSelector.", "enableScheduleIpList:" + f8743a, "0");
        Configuration.getInstance().registerListener("Network.ip_schedule_list", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.basekit.http.b.b.2
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("Network.ip_schedule_list", str)) {
                    b.this.b(str3);
                }
            }
        });
        this.k = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.basekit.http.b.b.3
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                if (message0 != null && l.R("messsage_center_key_for_schedule_ip_config_from_titan", message0.name) && message0.payload != null) {
                    try {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072KO", "0");
                        String optString = message0.payload.optString("schedule_ip_config_json_from_titan");
                        Logger.logI("IpSelector.", "scheduleIpConfigFromTitan：" + optString, "0");
                        b.this.b(optString);
                    } catch (Exception e) {
                        Logger.logE("IpSelector.", l.s(e), "0");
                    }
                }
            }
        };
        MessageCenter.getInstance().register(this.k, "messsage_center_key_for_schedule_ip_config_from_titan");
        e(d.d());
    }

    public List<InetAddress> d(String str, List<InetAddress> list) {
        ConcurrentHashMap concurrentHashMap;
        long currentTimeMillis = System.currentTimeMillis();
        if (f8743a) {
            l(list, str, true);
            Logger.logD("IpSelector.", "enableScheduleIp:" + f8743a, "0");
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) l.g(i, str);
                if (concurrentHashMap2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : concurrentHashMap2.keySet()) {
                        if (!TextUtils.isEmpty(str2)) {
                            int i2 = (Integer) l.g(concurrentHashMap2, str2);
                            if (i2 == null) {
                                i2 = 100;
                            }
                            if (RandomUtils.getInstance().inSample(p.b(i2) / 100.0f)) {
                                try {
                                    arrayList.add(NetAopImpl.getByName(str2, "com.xunmeng.pinduoduo.basekit.http.ipstrategy.IpSelector"));
                                } catch (Exception e) {
                                    Logger.logI("IpSelector.", "getByName:" + l.s(e), "0");
                                }
                            }
                        }
                    }
                    if (l.u(arrayList) > 0) {
                        if (list != null) {
                            list.addAll(arrayList);
                        } else {
                            list = new ArrayList<>();
                            list.addAll(arrayList);
                        }
                    }
                }
                if (list != null && l.u(list) > 0 && (concurrentHashMap = (ConcurrentHashMap) l.g(h, str)) != null) {
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        InetAddress inetAddress = (InetAddress) V.next();
                        if (inetAddress != null && !TextUtils.isEmpty(inetAddress.getHostAddress()) && concurrentHashMap.containsKey(inetAddress.getHostAddress())) {
                            int i3 = (Integer) l.g(concurrentHashMap, inetAddress.getHostAddress());
                            if (i3 == null) {
                                i3 = 0;
                            }
                            if (RandomUtils.getInstance().inSample(p.b(i3) / 100.0f)) {
                                V.remove();
                            } else {
                                Logger.logD("IpSelector.", "ip not hit black rate:" + inetAddress.getHostAddress(), "0");
                            }
                        }
                    }
                }
            } else {
                Logger.logE("IpSelector.", "argus errors: host:" + str, "0");
            }
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList = j;
        if (copyOnWriteArrayList != null) {
            Iterator<c> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next != null) {
                    next.a(list);
                }
            }
        }
        if (f8743a) {
            l(list, str, false);
        }
        Logger.logI("IpSelector.", "cost:scheduleIps:" + (System.currentTimeMillis() - currentTimeMillis), "0");
        return list;
    }
}
