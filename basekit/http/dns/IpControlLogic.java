package com.xunmeng.pinduoduo.basekit.http.dns;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class IpControlLogic {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8751a = null;
    public static String b = "Network.ip_control_logic_config_key_66100";
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final ConcurrentHashMap<String, Integer> e = new ConcurrentHashMap<>();
    private static volatile IpControlLogic s;
    volatile HashMap<String, IpControlItem> f = new HashMap<>();
    volatile int g = 5;
    volatile int h = 3;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class IpControlConfig {
        public static com.android.efix.a efixTag;
        @SerializedName("globalFailCountLimit")
        int globalFailCountLimit;
        @SerializedName("hostFailCountLimit")
        int hostFailCountLimit;
        @SerializedName("ipControlItemArrayList")
        ArrayList<IpControlItem> ipControlItemArrayList;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class IpControlItem {
        public static com.android.efix.a efixTag;
        @SerializedName("allowExpiredForHttpDns")
        public boolean allowExpiredForHttpDns;
        @SerializedName("forceIpv6First")
        public boolean forceIpv6First;
        @SerializedName("host")
        public String host;
        @SerializedName("ignoreDowngrade")
        public boolean ignoreDowngrade;
        @SerializedName("ipv6FirstAbKey")
        public String ipv6FirstAbKey;
        @SerializedName("mergeModeWhenNotIpv6First")
        public int mergeModeWhenNotIpv6First;
        @SerializedName("shuffle")
        public boolean shuffle;
        @SerializedName("syncForHttpDns")
        public boolean syncForHttpDns;
    }

    public static IpControlLogic j() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f8751a, true, 21257);
        if (c2.f1422a) {
            return (IpControlLogic) c2.b;
        }
        if (s == null) {
            synchronized (IpControlLogic.class) {
                if (s == null) {
                    s = new IpControlLogic();
                }
            }
        }
        return s;
    }

    public boolean k(String str) {
        IpControlItem ipControlItem;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f8751a, false, 21259);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) || (ipControlItem = this.f.get(str)) == null) {
            return false;
        }
        return ipControlItem.allowExpiredForHttpDns;
    }

    public boolean l(String str) {
        IpControlItem ipControlItem;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f8751a, false, 21262);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) || (ipControlItem = this.f.get(str)) == null) {
            return false;
        }
        return ipControlItem.syncForHttpDns;
    }

    public boolean m(String str) {
        IpControlItem ipControlItem;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f8751a, false, 21263);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!TextUtils.isEmpty(str) && (ipControlItem = this.f.get(str)) != null) {
            boolean z = ipControlItem.ignoreDowngrade;
            if (c.get() && !z) {
                return false;
            }
            if (ipControlItem.forceIpv6First) {
                return true;
            }
            if (!TextUtils.isEmpty(ipControlItem.ipv6FirstAbKey)) {
                return AbTest.isTrue(ipControlItem.ipv6FirstAbKey, false);
            }
        }
        return false;
    }

    public int n(String str) {
        IpControlItem ipControlItem;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f8751a, false, 21267);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        if (!TextUtils.isEmpty(str) && (ipControlItem = this.f.get(str)) != null) {
            return ipControlItem.mergeModeWhenNotIpv6First;
        }
        return MergeMode.DEFAULT.value;
    }

    public void o(final String str, final String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f8751a, false, 21270).f1422a && !c.get() && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.net_interface.hera.c.a().post("IpControlLogic#recordUseIpv6Fail", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8753a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8753a, false, 21244).f1422a) {
                        return;
                    }
                    try {
                        if (!IpControlLogic.c.get() && !TextUtils.isEmpty(str)) {
                            Object[] objArr = new Object[2];
                            objArr[0] = str;
                            String str3 = str2;
                            if (str3 == null) {
                                str3 = com.pushsdk.a.d;
                            }
                            objArr[1] = str3;
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00072JQ\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                            if (IpControlLogic.d.incrementAndGet() >= IpControlLogic.this.g) {
                                IpControlLogic.c.set(true);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072JR", "0");
                                IpControlLogic ipControlLogic = IpControlLogic.this;
                                String str4 = str;
                                String str5 = str2;
                                if (str5 == null) {
                                    str5 = com.pushsdk.a.d;
                                }
                                ipControlLogic.q("1", str4, str5);
                                return;
                            }
                            Integer num = IpControlLogic.e.get(str);
                            if (num == null) {
                                num = 0;
                            }
                            if (num.intValue() + 1 >= IpControlLogic.this.h) {
                                IpControlLogic.c.set(true);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kf", "0");
                                IpControlLogic ipControlLogic2 = IpControlLogic.this;
                                String str6 = str;
                                String str7 = str2;
                                if (str7 == null) {
                                    str7 = com.pushsdk.a.d;
                                }
                                ipControlLogic2.q("2", str6, str7);
                                return;
                            }
                            IpControlLogic.e.put(str, Integer.valueOf(num.intValue() + 1));
                        }
                    } catch (Throwable th) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072Kl\u0005\u0007%s", "0", th.getMessage());
                    }
                }
            });
        }
    }

    public void p(final String str, final String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f8751a, false, 21276).f1422a && !c.get() && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.net_interface.hera.c.a().post("IpControlLogic#recordUseIpv6Success", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8754a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8754a, false, 21242).f1422a) {
                        return;
                    }
                    try {
                        if (!IpControlLogic.c.get()) {
                            if (IpControlLogic.d.get() != 0) {
                                IpControlLogic.d.set(0);
                                Object[] objArr = new Object[2];
                                objArr[0] = str;
                                String str3 = str2;
                                if (str3 == null) {
                                    str3 = com.pushsdk.a.d;
                                }
                                objArr[1] = str3;
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kb\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                            }
                            if (IpControlLogic.e.get(str) != null) {
                                IpControlLogic.e.remove(str);
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = str;
                                String str4 = str2;
                                if (str4 == null) {
                                    str4 = com.pushsdk.a.d;
                                }
                                objArr2[1] = str4;
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kc\u0005\u0007%s\u0005\u0007%s", "0", objArr2);
                            }
                        }
                    } catch (Throwable th) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ko\u0005\u0007%s", "0", th.getMessage());
                    }
                }
            });
        }
    }

    public void q(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f8751a, false, 21278).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(BaseFragment.EXTRA_KEY_SCENE, str);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("host", str2);
        if (str3 == null) {
            str3 = com.pushsdk.a.d;
        }
        hashMap2.put("ip", str3);
        hashMap2.put("globalFailCountLimit", String.valueOf(this.g));
        hashMap2.put("hostFailCountLimit", String.valueOf(this.h));
        HashMap hashMap3 = new HashMap();
        hashMap3.put("processAlive", Long.valueOf(c.b().i()));
        ITracker.PMMReport().customReport(new c.a().q(91176L).l(hashMap).n(hashMap2).o(hashMap3).v());
    }

    public boolean r(String str) {
        IpControlItem ipControlItem;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f8751a, false, 21280);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) || (ipControlItem = this.f.get(str)) == null) {
            return false;
        }
        return ipControlItem.shuffle;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum MergeMode {
        DEFAULT(0),
        IPV4IPV6IPV4IPV6(1),
        IPV4IPV4IPV4IPV6(2);
        
        public static com.android.efix.a efixTag;
        private int value;

        public static MergeMode valueOf(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, efixTag, true, 21246);
            if (c.f1422a) {
                return (MergeMode) c.b;
            }
            return (MergeMode) Enum.valueOf(MergeMode.class, str);
        }

        /* renamed from: values  reason: to resolve conflict with enum method */
        public static MergeMode[] valuesCustom() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], null, efixTag, true, 21243);
            if (c.f1422a) {
                return (MergeMode[]) c.b;
            }
            return (MergeMode[]) values().clone();
        }

        MergeMode(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    private IpControlConfig t(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f8751a, false, 21254);
        if (c2.f1422a) {
            return (IpControlConfig) c2.b;
        }
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("ipControlItemArrayList");
            IpControlConfig ipControlConfig = new IpControlConfig();
            ipControlConfig.globalFailCountLimit = jSONObject.optInt("globalFailCountLimit", 5);
            ipControlConfig.hostFailCountLimit = jSONObject.optInt("hostFailCountLimit", 3);
            int optInt = jSONObject.optInt("version", 0);
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                ArrayList<IpControlItem> arrayList = new ArrayList<>();
                for (int i = 0; i < length; i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        IpControlItem ipControlItem = new IpControlItem();
                        ipControlItem.host = optJSONObject.optString("host");
                        ipControlItem.ignoreDowngrade = optJSONObject.optBoolean("ignoreDowngrade", false);
                        ipControlItem.allowExpiredForHttpDns = optJSONObject.optBoolean("allowExpiredForHttpDns", false);
                        ipControlItem.syncForHttpDns = optJSONObject.optBoolean("syncForHttpDns", false);
                        ipControlItem.forceIpv6First = optJSONObject.optBoolean("forceIpv6First", false);
                        ipControlItem.ipv6FirstAbKey = optJSONObject.optString("ipv6FirstAbKey", com.pushsdk.a.d);
                        ipControlItem.mergeModeWhenNotIpv6First = optJSONObject.optInt("mergeModeWhenNotIpv6First", 0);
                        ipControlItem.shuffle = optJSONObject.optBoolean("shuffle", false);
                        arrayList.add(ipControlItem);
                    }
                }
                ipControlConfig.ipControlItemArrayList = arrayList;
                Logger.logI("IpControlLogic", "use new parse ,version:" + optInt + "   cost:" + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
                return ipControlConfig;
            }
            return null;
        } catch (Throwable th) {
            Logger.logE("IpControlLogic", "parse occur error:" + th.getMessage(), "0");
            return null;
        }
    }

    public void i(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8751a, false, 21251).f1422a) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                IpControlConfig t = t(str);
                if (t != null && t.ipControlItemArrayList != null) {
                    HashMap<String, IpControlItem> hashMap = new HashMap<>();
                    Iterator<IpControlItem> it = t.ipControlItemArrayList.iterator();
                    while (it.hasNext()) {
                        IpControlItem next = it.next();
                        if (next != null && !TextUtils.isEmpty(next.host)) {
                            hashMap.put(next.host, next);
                        }
                    }
                    this.f = hashMap;
                    if (t.globalFailCountLimit >= 0) {
                        this.g = t.globalFailCountLimit;
                    }
                    if (t.hostFailCountLimit >= 0) {
                        this.h = t.hostFailCountLimit;
                        return;
                    }
                    return;
                }
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072JS", "0");
        } catch (Throwable th) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ke\u0005\u0007%s", "0", th.getMessage());
        }
    }

    public IpControlLogic() {
        String l = c.b().l();
        if (!TextUtils.isEmpty(l) && !TextUtils.equals(b, l)) {
            b = l;
            Logger.logI("IpControlLogic", "use configKey:" + l, "0");
        }
        i(Configuration.getInstance().getConfiguration(b, "{\n    \"ipControlItemArrayList\": [\n        {\n            \"host\": \"dl.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"dl-1.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"dl-2.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"dl-cnc.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"static.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"static-1.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"static-2.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"static-cnc.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cfg.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cfg-1.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cfg-2.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cfg-cnc.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cdl.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cdl-1.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cdl-2.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cdl-cnc.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cd.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cd-1.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cd-2.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"cd-cnc.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"funimg.pddpic.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": true,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": true,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"api-ipv6.pinduoduo.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": false,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": false,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"m-ipv6.pinduoduo.net\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": false,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": false,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"file-ipv6.pinduoduo.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": false,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": false,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"file-b-ipv6.pinduoduo.com\",\n            \"allowExpiredForHttpDns\": false,\n            \"syncForHttpDns\": false,\n            \"forceIpv6First\": true,\n            \"mergeModeWhenNotIpv6First\": 1,\n            \"ignoreDowngrade\": false,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"api.pinduoduo.com\",\n            \"allowExpiredForHttpDns\": true,\n            \"syncForHttpDns\": false,\n            \"forceIpv6First\": false,\n            \"ipv6FirstAbKey\": \"api_pinduoduo_com_enable_ipv6first_new\",\n            \"ignoreDowngrade\": false,\n            \"mergeModeWhenNotIpv6First\": 0,\n            \"shuffle\": false\n        },\n        {\n            \"host\": \"m.pinduoduo.net\",\n            \"allowExpiredForHttpDns\": true,\n            \"syncForHttpDns\": false,\n            \"forceIpv6First\": false,\n            \"ipv6FirstAbKey\": \"m_pinduoduo_net_enable_ipv6first_new\",\n            \"mergeModeWhenNotIpv6First\": 0,\n            \"ignoreDowngrade\": false,\n            \"shuffle\": false\n        }\n    ],\n    \"globalFailCountLimit\": 5,\n    \"hostFailCountLimit\": 3\n}"), true);
        Configuration.getInstance().registerListener(b, new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8752a;

            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, f8752a, false, 21241).f1422a && IpControlLogic.b.equals(str)) {
                    IpControlLogic.this.i(str3, false);
                }
            }
        });
    }
}
