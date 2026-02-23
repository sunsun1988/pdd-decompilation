package com.xunmeng.pinduoduo.bridge;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static boolean a(Context context, boolean z) {
        if (!z) {
            Log.d("Pdd.SignatureChecker", "ignore signature validation");
            return true;
        }
        try {
            PackageInfo a2 = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), "com.xunmeng.hutaojie", 64);
            if (a2 != null && a2.signatures != null) {
                for (Signature signature : a2.signatures) {
                    String lowerCase = signature.toCharsString().toLowerCase();
                    Log.i("Pdd.SignatureChecker", "check " + a2.packageName + "  signature:" + lowerCase);
                    if (l.R(lowerCase, "3082037130820259a0030201020204796c943f300d06092a864886f70d01010b05003069310b300906035504061302434e3111300f060355040813087368616e676861693111300f060355040713087368616e676861693110300e060355040a130778756e6d656e673110300e060355040b130778756e6d656e673110300e0603550403130778756e6d656e67301e170d3135303931363033323732315a170d3430303930393033323732315a3069310b300906035504061302434e3111300f060355040813087368616e676861693111300f060355040713087368616e676861693110300e060355040a130778756e6d656e673110300e060355040b130778756e6d656e673110300e0603550403130778756e6d656e6730820122300d06092a864886f70d01010105000382010f003082010a02820101008aee5a990832ea80113e537ac4d4405320614a03657315b1b8de9cd4d2955556b49dc9851f0bb2f28f46ebb70519c4e3e81a93e44a2c613fd176dc135bc5c62d0380e16ace83960e5bbb412d79455d2ef4fdddff3aec56b138f6cdc7c1a4c798ff76cb8e276fa68735cf90e2a4f438cf526e8ae73e6a00f8a76181ae042a93b37f3858ca85b48ac49ca1c8a3b2a20667b76c6f4c442e2bfa8a12f2d37bd13218e63b396cc44baa55b2259a63965bc2516ba3880cf53851a9d362e09d985e008e45464d1415324acede64297c6d7e13d543adb67c62eabfdc527b03b715bdef78183c3bbb53201eb09f4ebaea1fe93bd64cee4c45b6a6f6e498fb0aaf95e1fb5d0203010001a321301f301d0603551d0e04160414d30b4b1dc75bd97fe9f3ca5a15a5ad050c30443d300d06092a864886f70d01010b0500038201010048f40e91cb21023d5fc9a6e3c25e93ee4ffbac75ccf338b72c64c50600b7ebb26a1f22b4d6c239afccd1ffdd31d43b5c62eba70d092f3cd0b62f533691a73eb0a4e56d071cd56b5bf3a9b42ddaa2fb2e5bc1a38cb8ceb00186b5b3313115183f579586b58e9eec9f6ce2bdff077dda8faeda7cb037af633504be9809bb84a3908bf93d61226ef1aa823e2a6dd1c4465a6251044054182221078d604f6b0f99ce9b4d5dcb4eea747b33cc62047363c1caa88343eee466dd04e6f3d9e140961facc11b842ef5abe71d45f806421e8677e9aaf17383f12875a2d6bf7c363acab265408615b6332e24a10323266b125f1249741efdfe6f610b515b4df72a2f99c3e7")) {
                        Log.i("Pdd.SignatureChecker", "pass");
                        return true;
                    }
                }
                Log.i("Pdd.SignatureChecker", "not pass");
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
