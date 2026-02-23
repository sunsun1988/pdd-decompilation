package com.xunmeng.pinduoduo.market_ad_common.scheduler.channel;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.market_ad_common.util.e;
import com.xunmeng.pinduoduo.market_common_interface.b;
import com.xunmeng.pinduoduo.sa.aop.c;
import com.xunmeng.router.ModuleService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MarketMessageReceiver implements b, ModuleService {
    public Messenger messenger;
    public String TAG = "MRS.MarketMessageReceiver";
    private List<String> waitList = new CopyOnWriteArrayList();
    public AtomicBoolean connecting = new AtomicBoolean(false);
    private String WAITING_TIMING_KEY = "waiting_timing";
    private String NOTIFICATION_KEY = "notification";
    private ServiceConnection connection = new ServiceConnection() { // from class: com.xunmeng.pinduoduo.market_ad_common.scheduler.channel.MarketMessageReceiver.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Logger.logI(MarketMessageReceiver.this.TAG, "\u0005\u00073Xq", "0");
            MarketMessageReceiver.this.connecting.set(false);
            MarketMessageReceiver.this.messenger = new Messenger(iBinder);
            MarketMessageReceiver marketMessageReceiver = MarketMessageReceiver.this;
            marketMessageReceiver.dispatchWaiting(marketMessageReceiver.messenger);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Logger.logI(MarketMessageReceiver.this.TAG, "\u0005\u00073Xr", "0");
            MarketMessageReceiver.this.messenger = null;
        }
    };

    private synchronized void connect() {
        this.connecting.set(true);
        Logger.logI(this.TAG, "\u0005\u00073Y5", "0");
        Application application = PddActivityThread.getApplication();
        try {
            c.c(application, new Intent(application, MarketMsgCenterService.class), this.connection, 1, "com.xunmeng.pinduoduo.market_ad_common.scheduler.channel.MarketMessageReceiver#connect");
        } catch (Exception e) {
            Logger.e(this.TAG, e);
        }
    }

    private synchronized void dispatchNonTitan(JSONObject jSONObject) {
        Logger.logI(this.TAG, "\u0005\u00073Xz\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
        if (this.messenger == null) {
            this.waitList.add(jSONObject.toString());
            if (!this.connecting.get()) {
                connect();
            }
        } else {
            Message obtain = Message.obtain((Handler) null, 100);
            Bundle bundle = new Bundle();
            bundle.putString("key_market_rece_msg", jSONObject.toString());
            obtain.setData(bundle);
            try {
                this.messenger.send(obtain);
            } catch (RemoteException e) {
                Logger.e(this.TAG, e);
            }
        }
    }

    private boolean timingMsg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        int optInt = jSONObject.optInt(this.WAITING_TIMING_KEY);
        Logger.logI(this.TAG, "\u0005\u00073Xw\u0005\u0007%s", "0", Integer.valueOf(optInt));
        if (optInt == 1) {
            return true;
        }
        if (jSONObject.optJSONObject(this.NOTIFICATION_KEY) == null || jSONObject.optInt(this.WAITING_TIMING_KEY) != 1) {
            return false;
        }
        Logger.logI(this.TAG, "\u0005\u00073Xy", "0");
        return true;
    }

    private void receiveMsg(final JSONObject jSONObject) {
        Logger.logI(this.TAG, "\u0005\u00073Xv\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
        if (!com.aimi.android.common.build.b.k() && timingMsg(jSONObject)) {
            dispatchNonTitan(jSONObject);
        } else {
            e.b(new Runnable(jSONObject) { // from class: com.xunmeng.pinduoduo.market_ad_common.scheduler.channel.a

                /* renamed from: a  reason: collision with root package name */
                private final JSONObject f18060a;

                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.market_ad_common.scheduler.b.b.b(true).a(this.f18060a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18060a = jSONObject;
                }
            }, "MarketMessageReceiver#receiveMsg");
        }
    }

    public void dispatchWaiting(Messenger messenger) {
        List<String> list = this.waitList;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.waitList);
            while (V.hasNext()) {
                Message obtain = Message.obtain((Handler) null, 100);
                Bundle bundle = new Bundle();
                bundle.putString("key_market_rece_msg", (String) V.next());
                obtain.setData(bundle);
                try {
                    messenger.send(obtain);
                } catch (RemoteException e) {
                    Logger.e(this.TAG, e);
                }
            }
            this.waitList.clear();
            return;
        }
        Logger.logE(this.TAG, "\u0005\u00073Y4", "0");
    }

    @Override // com.xunmeng.pinduoduo.market_common_interface.b
    public void onMessageReceive(String str, Object obj) {
        String str2 = this.TAG;
        Logger.logI(str2, " on receive " + str, "0");
        try {
            JSONObject a2 = k.a(str);
            if (obj instanceof HashMap) {
                String str3 = this.TAG;
                Logger.logI(str3, " extra hash map " + obj, "0");
                try {
                    HashMap hashMap = (HashMap) obj;
                    String str4 = this.TAG;
                    Logger.logI(str4, " on extra " + hashMap, "0");
                    for (String str5 : hashMap.keySet()) {
                        a2.put(str5, hashMap.get(str5));
                    }
                } catch (Exception e) {
                    Logger.e(this.TAG, e);
                }
            }
            receiveMsg(a2);
        } catch (JSONException e2) {
            Logger.e(this.TAG, e2);
        }
    }

    @Override // com.xunmeng.pinduoduo.market_common_interface.b
    public boolean dispatchMarketChannel() {
        return false;
    }
}
