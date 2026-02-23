package com.xunmeng.pinduoduo.bluetooth.jsapi;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSBluetooth extends c {
    private AdvertiseSettings mAdvertiseSettings;
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothLeAdvertiser mBluetoothLeAdvertiser;
    private BluetoothLeScanner mBluetoothLeScanner;
    private ICommonCallBack<JSONObject> mReceiverCallBack;
    private AdvertiseData mScanResponse;
    private final int CODE_CALL_IN_BACKGROUND = 61001;
    private b mScanCallback = null;
    private a mAdvertiseCallback = null;
    private long mScanStartTime = 0;
    private final Set<String> mUuidValidCount = Collections.synchronizedSet(new HashSet());
    private boolean mBleSupport = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends AdvertiseCallback {
        private ICommonCallBack<JSONObject> b;
        private JSBluetooth c;

        public void a() {
            this.b = null;
            this.c = null;
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int i) {
            Logger.logI("pdd.JSBluetooth", "BLE广播开启失败,错误码:" + i, "0");
            ICommonCallBack<JSONObject> iCommonCallBack = this.b;
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(60000, JSBluetooth.makeJsonObject("errorMsg", "errorCode:" + i));
            }
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings advertiseSettings) {
            Logger.logI("pdd.JSBluetooth", "BLE广播开启成功", "0");
            ICommonCallBack<JSONObject> iCommonCallBack = this.b;
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(0, null);
            }
        }

        public a(JSBluetooth jSBluetooth, ICommonCallBack<JSONObject> iCommonCallBack) {
            this.c = jSBluetooth;
            this.b = iCommonCallBack;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b extends ScanCallback {
        private JSBluetooth b;

        public void a() {
            this.b = null;
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            Logger.logI("pdd.JSBluetooth", "onScanResult", "0");
            super.onScanResult(i, scanResult);
            JSBluetooth jSBluetooth = this.b;
            if (jSBluetooth != null) {
                jSBluetooth.processSingleResult(scanResult);
            }
        }

        public b(JSBluetooth jSBluetooth) {
            this.b = jSBluetooth;
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
            Logger.logI("pdd.JSBluetooth", "onBatchScanResults", "0");
            JSBluetooth jSBluetooth = this.b;
            if (list != null && jSBluetooth != null) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    jSBluetooth.processSingleResult((ScanResult) V.next());
                }
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            super.onScanFailed(i);
            Logger.logI("pdd.JSBluetooth", "onScanFailed errorCode=" + i, "0");
        }
    }

    private boolean isHexNumeric(String str) {
        if (str == null) {
            return false;
        }
        for (int i = 0; i < l.m(str); i++) {
            char charAt = str.charAt(i);
            if (charAt < '0' || charAt > '9') {
                if (charAt >= 'a' && charAt <= 'f') {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    private boolean isTargetVersionBelow31() {
        try {
            return NewBaseApplication.c().getApplicationInfo().targetSdkVersion < 31;
        } catch (Exception e) {
            Logger.e("pdd.JSBluetooth", "catch exception in check targetVersion", e);
            reportErrorToRhino(e);
            return true;
        }
    }

    private int pow(int i, int i2) {
        int i3 = i;
        for (int i4 = 1; i4 < i2; i4++) {
            i3 *= i;
        }
        return i3;
    }

    private ScanSettings buildScanSettings() {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(2);
        if (Build.VERSION.SDK_INT >= 23) {
            builder.setMatchMode(1);
            builder.setCallbackType(1);
        }
        return builder.build();
    }

    private List<ParcelUuid> generateUUid(String str) {
        String str2 = l.m(str) + com.pushsdk.a.d;
        if (l.m(str2) == 1) {
            str2 = "0" + str2;
        }
        StringBuilder sb = new StringBuilder();
        for (int m = l.m(str); m < 38; m++) {
            sb.append("0");
        }
        sb.append(str);
        char[] p = l.p(str);
        int length = p.length;
        int i = 0;
        int i2 = 1;
        for (int i3 = 0; i3 < length; i3++) {
            i += pow(getHexNumber(l.f(p, i3)), ((i2 * i2) % 3) + 1);
            i2++;
        }
        String str3 = str2 + sb.substring(0, 29) + (i % 10);
        String str4 = "1" + sb.substring(29, 32);
        String str5 = "5" + sb.substring(32, 35);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ParcelUuid.fromString(i.b(str3, 0, 8) + "-" + i.b(str3, 8, 12) + "-" + i.b(str3, 12, 16) + "-" + i.b(str3, 16, 20) + "-" + i.a(str3, 20)));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0000");
        sb2.append(str4);
        sb2.append("-0000-1000-8000-00805f9b34fb");
        arrayList.add(ParcelUuid.fromString(sb2.toString()));
        StringBuilder sb3 = new StringBuilder();
        sb3.append("0000");
        sb3.append(str5);
        sb3.append("-0000-1000-8000-00805f9b34fb");
        arrayList.add(ParcelUuid.fromString(sb3.toString()));
        arrayList.add(ParcelUuid.fromString("0000" + ("9" + sb.substring(35, 38)) + "-0000-1000-8000-00805f9b34fb"));
        return arrayList;
    }

    private int getHexNumber(char c) {
        if (c > '9') {
            return (c - 'a') + 10;
        }
        return c - '0';
    }

    public static JSONObject makeJsonObject(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, obj);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private void reportErrorToRhino(Throwable th) {
        if (AbTest.isTrue("exp_operation_report_need_permission", true)) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
        }
    }

    private void stopBroadcast() {
        String str;
        String str2;
        Logger.logI("pdd.JSBluetooth", "stopBroadcast", "0");
        if (this.mBluetoothAdapter != null && this.mBluetoothLeAdvertiser != null && this.mAdvertiseCallback != null) {
            Logger.logI("pdd.JSBluetooth", "stopBroadcast start", "0");
            try {
                this.mBluetoothLeAdvertiser.stopAdvertising(this.mAdvertiseCallback);
                this.mAdvertiseCallback.a();
            } catch (Exception e) {
                Logger.w("pdd.JSBluetooth", "stop broadcast error:", e);
            }
            this.mAdvertiseCallback = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("stopBroadcast mBluetoothAdapter is ");
        String str3 = "null";
        if (this.mBluetoothAdapter == null) {
            str = "null";
        } else {
            str = "not null";
        }
        sb.append(str);
        sb.append(",mBluetoothLeAdvertiser is ");
        if (this.mBluetoothLeAdvertiser == null) {
            str2 = "null";
        } else {
            str2 = "not null";
        }
        sb.append(str2);
        sb.append(",mAdvertiseCallback is ");
        if (this.mAdvertiseCallback != null) {
            str3 = "not null";
        }
        sb.append(str3);
        Logger.logI("pdd.JSBluetooth", sb.toString(), "0");
    }

    private void stopScan() {
        String str;
        String str2;
        Logger.logI("pdd.JSBluetooth", "stopScan", "0");
        if (this.mBluetoothAdapter != null && this.mBluetoothLeScanner != null && this.mScanCallback != null) {
            Logger.logI("pdd.JSBluetooth", "stopScan start", "0");
            try {
                this.mBluetoothLeScanner.stopScan(this.mScanCallback);
                this.mScanCallback.a();
            } catch (Exception e) {
                Logger.w("pdd.JSBluetooth", "stop scan error:", e);
            }
            this.mScanCallback = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("stopBroadcast mBluetoothAdapter is ");
        String str3 = "null";
        if (this.mBluetoothAdapter == null) {
            str = "null";
        } else {
            str = "not null";
        }
        sb.append(str);
        sb.append(",mBluetoothLeScanner is ");
        if (this.mBluetoothLeScanner == null) {
            str2 = "null";
        } else {
            str2 = "not null";
        }
        sb.append(str2);
        sb.append(",mScanCallback is ");
        if (this.mScanCallback != null) {
            str3 = "not null";
        }
        sb.append(str3);
        Logger.logI("pdd.JSBluetooth", sb.toString(), "0");
        int size = this.mUuidValidCount.size();
        Logger.logI("pdd.JSBluetooth", "valid=" + size, "0");
        this.mUuidValidCount.clear();
    }

    private String verifyUuid(List<ParcelUuid> list) {
        if (list != null && l.u(list) == 4) {
            String str = null;
            ParcelUuid parcelUuid = null;
            int i = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                parcelUuid = (ParcelUuid) l.y(list, 0);
                if (((ParcelUuid) l.y(list, i2)).toString().endsWith("-0000-1000-8000-00805f9b34fb")) {
                    i++;
                } else {
                    ParcelUuid parcelUuid2 = (ParcelUuid) l.y(list, i2);
                    parcelUuid = parcelUuid2;
                    str = parcelUuid2.toString().replace("-", com.pushsdk.a.d);
                }
            }
            if (str != null && i == 3) {
                list.remove(parcelUuid);
                String b2 = i.b(((ParcelUuid) l.y(list, 0)).toString(), 4, 8);
                String b3 = i.b(((ParcelUuid) l.y(list, 1)).toString(), 4, 8);
                String b4 = i.b(((ParcelUuid) l.y(list, 2)).toString(), 4, 8);
                if (b2.charAt(0) == '1' && b3.charAt(0) == '5' && b4.charAt(0) == '9') {
                    int c = h.c(i.b(str, 0, 2));
                    int c2 = h.c(i.a(str, 31));
                    String str2 = i.b(str, 2, 31) + i.a(b2, 1) + i.a(b3, 1) + i.a(b4, 1);
                    if (l.m(str2) < c) {
                        Logger.logW("pdd.JSBluetooth", "data length isn't right", "0");
                        return com.pushsdk.a.d;
                    }
                    int i3 = 38 - c;
                    String a2 = i.a(str2, i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (str2.charAt(i4) != '0') {
                            Logger.logW("pdd.JSBluetooth", "invalid number", "0");
                            return com.pushsdk.a.d;
                        }
                    }
                    Logger.logI("pdd.JSBluetooth", "real content=" + a2, "0");
                    char[] p = l.p(a2);
                    int length = p.length;
                    int i5 = 0;
                    int i6 = 1;
                    for (int i7 = 0; i7 < length; i7++) {
                        i5 += pow(getHexNumber(l.f(p, i7)), ((i6 * i6) % 3) + 1);
                        i6++;
                    }
                    int i8 = i5 % 10;
                    if (i8 != c2) {
                        Logger.logW("pdd.JSBluetooth", "sum is not right, sum1=" + c2 + "  sum2=" + i8, "0");
                        return com.pushsdk.a.d;
                    }
                    return a2;
                }
                Logger.logW("pdd.JSBluetooth", "three 16bit first num isn't right", "0");
                return com.pushsdk.a.d;
            }
            Logger.logW("pdd.JSBluetooth", "there isn't a 128bit uuid or three 32bit uuid", "0");
            return com.pushsdk.a.d;
        }
        Logger.logW("pdd.JSBluetooth", "uuids size check isn't pass", "0");
        return com.pushsdk.a.d;
    }

    @JsInterface(interruptWhenDestroyed = true)
    public void broadcast(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        Logger.logI("pdd.JSBluetooth", "broadcast", "0");
        if (!isVisible()) {
            Logger.logI("pdd.JSBluetooth", "can not use bluetooth in the background", "0");
            iCommonCallBack.invoke(61001, makeJsonObject("errorMsg", "can not use bluetooth in the background"));
        } else if (Build.VERSION.SDK_INT >= 21 && this.mBleSupport) {
            BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
            if (bluetoothAdapter != null && bluetoothAdapter.getState() == 12) {
                String optString = bridgeRequest.optString(LiveChatRichSpan.CONTENT_TYPE_CONTENT, com.pushsdk.a.d);
                Logger.logI("pdd.JSBluetooth", "broadcast content:" + optString, "0");
                if (!TextUtils.isEmpty(optString) && isHexNumeric(optString) && l.m(optString) <= 38) {
                    if (this.mAdvertiseCallback != null) {
                        Logger.logI("pdd.JSBluetooth", "stop broadcast first, then reopen", "0");
                        stopBroadcast();
                    }
                    Logger.logI("pdd.JSBluetooth", "new mBluetoothLeAdvertiser", "0");
                    if (this.mBluetoothLeAdvertiser == null) {
                        this.mBluetoothLeAdvertiser = this.mBluetoothAdapter.getBluetoothLeAdvertiser();
                    }
                    if (this.mBluetoothLeAdvertiser == null) {
                        Logger.logI("pdd.JSBluetooth", "advertiser can't get, may be other apps use ble", "0");
                        iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "advertiser can't get, may be other apps use ble"));
                        return;
                    }
                    broadcastText(optString, iCommonCallBack);
                    return;
                }
                iCommonCallBack.invoke(60003, null);
                return;
            }
            Logger.logI("pdd.JSBluetooth", "bluetooth's state is not on", "0");
            iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "bluetooth's state is not on"));
        } else {
            Logger.logI("pdd.JSBluetooth", "bluetooth is not available", "0");
            iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "bluetooth is not available"));
        }
    }

    public void broadcastText(String str, ICommonCallBack<JSONObject> iCommonCallBack) {
        Logger.logI("pdd.JSBluetooth", "broadcastText", "0");
        if (this.mAdvertiseCallback != null) {
            Logger.logI("pdd.JSBluetooth", "close last broadcast", "0");
            stopBroadcast();
        }
        AdvertiseData.Builder includeTxPowerLevel = new AdvertiseData.Builder().setIncludeDeviceName(false).setIncludeTxPowerLevel(false);
        Iterator V = l.V(generateUUid(str));
        while (V.hasNext()) {
            includeTxPowerLevel.addServiceUuid((ParcelUuid) V.next());
        }
        AdvertiseData build = includeTxPowerLevel.build();
        Logger.logI("pdd.JSBluetooth", "new AdvertiseCallback", "0");
        this.mAdvertiseCallback = new a(this, iCommonCallBack);
        Logger.logI("pdd.JSBluetooth", "start advertising", "0");
        try {
            this.mBluetoothLeAdvertiser.startAdvertising(this.mAdvertiseSettings, build, this.mScanResponse, this.mAdvertiseCallback);
            Logger.logI("pdd.JSBluetooth", "start advertising end", "0");
        } catch (Exception e) {
            Logger.e("pdd.JSBluetooth", "catch exception in startAdvertising", e);
            iCommonCallBack.invoke(60000, null);
            stopBroadcast();
            reportErrorToRhino(e);
        }
    }

    @JsInterface
    public void check(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        int i;
        int i2;
        int i3 = 1;
        if (Build.VERSION.SDK_INT >= 21 && this.mBleSupport) {
            i = 1;
        } else {
            i = 0;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.getState() == 12) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("support", i);
        jSONObject.put("enable", i2);
        jSONObject.put("canUse", (i == 0 || i2 == 0) ? 0 : 0);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void disable(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        int i;
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.isEnabled()) {
            i = !this.mBluetoothAdapter.disable();
        } else {
            i = 0;
        }
        iCommonCallBack.invoke(0, makeJsonObject("enable", Integer.valueOf(i)));
    }

    @JsInterface
    public void enable(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        int i;
        int i2;
        int i3 = 1;
        if (Build.VERSION.SDK_INT >= 21 && this.mBleSupport) {
            i = 1;
        } else {
            i = 0;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.enable()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("support", i);
        jSONObject.put("enable", i2);
        jSONObject.put("canUse", (i == 0 || i2 == 0) ? 0 : 0);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        Logger.logI("pdd.JSBluetooth", "page destroy", "0");
        if (Build.VERSION.SDK_INT >= 21) {
            stopScan();
            stopBroadcast();
        }
    }

    @Override // com.aimi.android.hybrid.f.c
    public void onInvisible() {
        Logger.logI("pdd.JSBluetooth", "page come to invisible", "0");
        if (Build.VERSION.SDK_INT >= 21) {
            stopScan();
            stopBroadcast();
        }
    }

    @Override // com.aimi.android.hybrid.f.c
    public void onPageReload() {
        Logger.logI("pdd.JSBluetooth", "page reload", "0");
        if (Build.VERSION.SDK_INT >= 21) {
            stopScan();
            stopBroadcast();
        }
    }

    public void processSingleResult(ScanResult scanResult) {
        BluetoothDevice device;
        List<ParcelUuid> serviceUuids;
        Logger.logI("pdd.JSBluetooth", "processSingleResult", "0");
        if (scanResult == null || Build.VERSION.SDK_INT < 21 || (device = scanResult.getDevice()) == null) {
            return;
        }
        String name = device.getName();
        String address = device.getAddress();
        int rssi = scanResult.getRssi();
        Logger.logI("pdd.JSBluetooth", "name=[%s] address=[%s] rssi=[%d] costTime=%d", "0", name, address, Integer.valueOf(rssi), Long.valueOf(System.currentTimeMillis() - this.mScanStartTime));
        ScanRecord scanRecord = scanResult.getScanRecord();
        if (scanRecord != null && (serviceUuids = scanRecord.getServiceUuids()) != null) {
            try {
                String verifyUuid = verifyUuid(serviceUuids);
                if (TextUtils.isEmpty(verifyUuid)) {
                    Logger.logI("pdd.JSBluetooth", "content not found", "0");
                    return;
                }
                Logger.logI("pdd.JSBluetooth", "content=" + verifyUuid, "0");
                this.mUuidValidCount.add(address);
                if (this.mReceiverCallBack != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("rssi", rssi);
                        jSONObject2.put("id", verifyUuid);
                        jSONArray.put(jSONObject2);
                        jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONArray);
                        Logger.logI("pdd.JSBluetooth", "send content to h5:" + verifyUuid, "0");
                        this.mReceiverCallBack.invoke(0, jSONObject);
                    } catch (Exception e) {
                        Logger.w("pdd.JSBluetooth", e);
                    }
                }
            } catch (Exception e2) {
                Logger.w("pdd.JSBluetooth", "valid failed", e2);
            }
        }
    }

    @JsInterface(interruptWhenDestroyed = true)
    public void scan(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        Logger.logI("pdd.JSBluetooth", "scan", "0");
        if (!isVisible()) {
            Logger.logI("pdd.JSBluetooth", "can not use bluetooth in the background", "0");
            iCommonCallBack.invoke(61001, makeJsonObject("errorMsg", "can not use bluetooth in the background"));
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 21 && this.mBleSupport) {
            BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
            if (bluetoothAdapter != null && bluetoothAdapter.getState() == 12) {
                if (this.mBluetoothLeScanner == null) {
                    this.mBluetoothLeScanner = this.mBluetoothAdapter.getBluetoothLeScanner();
                }
                if (this.mBluetoothLeScanner == null) {
                    Logger.logI("pdd.JSBluetooth", "scanner can't get, may be other apps use ble", "0");
                    iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "scanner can't get, may be other apps use ble"));
                    return;
                }
                ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("scan_receiver");
                this.mReceiverCallBack = optBridgeCallback;
                if (optBridgeCallback == null) {
                    iCommonCallBack.invoke(60003, null);
                    Logger.logI("pdd.JSBluetooth", "scan_receiver is empty", "0");
                    return;
                }
                if (this.mScanCallback != null) {
                    Logger.logI("pdd.JSBluetooth", "stop scan first, then reopen", "0");
                    stopScan();
                }
                if (i >= 21) {
                    this.mScanStartTime = System.currentTimeMillis();
                    this.mScanCallback = new b(this);
                    this.mUuidValidCount.clear();
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        this.mBluetoothLeScanner.startScan(new ArrayList(), buildScanSettings(), this.mScanCallback);
                        Logger.logI("pdd.JSBluetooth", "bluetooth start scan time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms", "0");
                        iCommonCallBack.invoke(0, null);
                        return;
                    } catch (Exception e) {
                        Logger.e("pdd.JSBluetooth", "catch exception in scan", e);
                        iCommonCallBack.invoke(60000, null);
                        stopScan();
                        reportErrorToRhino(e);
                        return;
                    }
                }
                return;
            }
            Logger.logI("pdd.JSBluetooth", "bluetooth's state is not on", "0");
            iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "bluetooth's state is not on"));
            return;
        }
        Logger.logI("pdd.JSBluetooth", "bluetooth is not available", "0");
        iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "bluetooth is not available"));
    }

    @JsInterface
    public void stopBroadcast(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (Build.VERSION.SDK_INT < 21) {
            Logger.logI("pdd.JSBluetooth", "bluetooth is not available", "0");
            iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "bluetooth is not available"));
            return;
        }
        stopBroadcast();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void stopScan(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (Build.VERSION.SDK_INT < 21) {
            Logger.logI("pdd.JSBluetooth", "bluetooth is not available", "0");
            iCommonCallBack.invoke(60000, makeJsonObject("errorMsg", "bluetooth is not available"));
            return;
        }
        stopScan();
        this.mReceiverCallBack = null;
        Logger.logI("pdd.JSBluetooth", "set mReceiverCallBack null", "0");
        iCommonCallBack.invoke(0, null);
    }

    @Override // com.aimi.android.hybrid.f.c
    protected void onInit() {
        PackageManager packageManager;
        boolean z;
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (Build.VERSION.SDK_INT >= 21) {
            Activity activity = getActivity();
            if (activity != null && (packageManager = activity.getPackageManager()) != null) {
                if (packageManager.hasSystemFeature("android.hardware.bluetooth_le") && isTargetVersionBelow31()) {
                    z = true;
                } else {
                    z = false;
                }
                this.mBleSupport = z;
            }
            Logger.logI("pdd.JSBluetooth", "ble support=" + this.mBleSupport, "0");
            this.mAdvertiseSettings = new AdvertiseSettings.Builder().setAdvertiseMode(2).setTxPowerLevel(3).setConnectable(false).build();
            this.mScanResponse = new AdvertiseData.Builder().build();
        }
    }
}
