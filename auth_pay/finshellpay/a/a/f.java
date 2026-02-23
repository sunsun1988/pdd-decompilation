package com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends a {
    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public boolean f(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public boolean g(Context context) {
        if (TextUtils.equals(Build.MODEL, "PEUM00")) {
            if (e(context) >= 509000) {
                return true;
            }
            return false;
        } else if (e(context) >= 504000) {
            return true;
        } else {
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public boolean h(Context context) {
        if (!com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b.a.a() && !com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b.a.b() && !com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b.a.c()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public String i() {
        return "com.finshell.wallet";
    }

    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public String j() {
        return "308203fb308202e3a003020102020900cffa1afdf2edb15c300d06092a864886f70d0101050500308193310b300906035504061302434e3112301006035504080c094775616e67446f6e673111300f06035504070c085368656e5a68656e310d300b060355040a0c044c65626f3111300f060355040b0c0846696e5368656c6c3115301306035504030c0c46696e5368656c6c5465616d3124302206092a864886f70d010901161566696e7368656c6c4066696e7368656c6c2e636f6d301e170d3139303832373036323232325a170d3437303131323036323232325a308193310b300906035504061302434e3112301006035504080c094775616e67446f6e673111300f06035504070c085368656e5a68656e310d300b060355040a0c044c65626f3111300f060355040b0c0846696e5368656c6c3115301306035504030c0c46696e5368656c6c5465616d3124302206092a864886f70d010901161566696e7368656c6c4066696e7368656c6c2e636f6d30820122300d06092a864886f70d01010105000382010f003082010a0282010100ab41e6522b41ebdcd636e3f190d2a8c4c4533b82bed8092f3d73f868dc342f6c8a1a84e92ec50b2fd836c22bfe94f6e444315599a4935bca120562e5cf65544326ec9dea464280135b42244b9608c630e7edb38a442395ca5b7fb56d017cfa00c961022b60f75b2bd40958ee8c372089916b55bfa0fd2a2512396816d1963aeeb4ce6f305e2c5fcd34160b45621196d36867342f88cdcba12e582477402eb317d230aa77cb9ed2ed02e62cbd3492bc4fa5bcc133bc3c6884e0f14e88273eac6ae73f3a1214f83d4c5a88c363d137b7a19f5d63e12314308180ce6fc2109efe24e6717e7675e1386ffea5b90f9cd12114f95729357a5a8dde296df3971207616d0203010001a350304e301d0603551d0e04160414c0f97daaf0fbb9fe4a52736781d2e8ad44ef6aee301f0603551d23041830168014c0f97daaf0fbb9fe4a52736781d2e8ad44ef6aee300c0603551d13040530030101ff300d06092a864886f70d01010505000382010100785c5e2bd6e87721c67fc5270a9f43d94917a5914df2467fd05c2e2b81624af37c3a45e674b0e6504cdc9b276dbac699ab68c1255e0c2388acc9e1a1c5441633d56210fcd650198a7a1a9295ee13c1c897ef7eacd19ea0e5854e9454f99611dafdf91433fa0cc07d1c9d90acc07322d990b5dd7df82f88f7cc09e130e447122f5b63e9a0cc386f59cb4106415324246f6667a7b5778e97f5f0f52a001b6d7d9fb3f83f1b8ea32dfdfb05a63073f3cda1697707adf75a9a838fc1ff4773c004e9d43b44ab9b2b83ca2b09ae28424de3ef897a2733d74c9fcb50f32a9b0c943d8e435d243a152073f3d2ac4d1ab31e32e1453560320c4b9aad19901f63efd6dee2";
    }
}
