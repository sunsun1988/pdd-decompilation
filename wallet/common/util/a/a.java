package com.xunmeng.pinduoduo.wallet.common.util.a;

import android.os.Build;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.wallet.common.util.WalletSignatureException;
import com.xunmeng.pinduoduo.wallet.common.util.a.b;
import com.xunmeng.pinduoduo.wallet.common.util.g;
import com.xunmeng.pinduoduo.wallet.common.util.o;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.security.Key;
import javax.crypto.Cipher;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a<T extends b> implements MessageReceiver {
    protected final boolean k = o.e();
    protected final com.xunmeng.pinduoduo.mmkv.a l = g.a();

    protected abstract void b();

    public static boolean o() {
        if (Build.VERSION.SDK_INT >= 18) {
            return true;
        }
        return false;
    }

    public byte[] m(String str, Key key) throws Exception {
        Logger.logI("DDPay.BaseSignHelper", "[decryptData] with: " + str, "0");
        byte[] b = com.xunmeng.pinduoduo.basekit.commonutil.a.b(str);
        Cipher cipher = Cipher.getInstance(new String(com.xunmeng.pinduoduo.basekit.commonutil.a.b(n()), Charset.forName("UTF-8")));
        cipher.init(2, key);
        int outputSize = cipher.getOutputSize(b.length);
        if (outputSize % 2 != 0) {
            Logger.logE("DDPay.BaseSignHelper", "[decryptData] with wrong size: " + outputSize, "0");
            outputSize = cipher.getBlockSize();
        }
        if (outputSize <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ic", "0");
            outputSize = TDnsSourceType.kDSourceProxy;
        }
        if (this.k) {
            Logger.logI("DDPay.BaseSignHelper", "[decryptData] hit config with old: " + outputSize, "0");
            outputSize = p.m();
        }
        Logger.logI("DDPay.BaseSignHelper", "[decryptData] with valid blockSize: " + outputSize, "0");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < b.length; i += outputSize) {
            try {
                byteArrayOutputStream.write(cipher.doFinal(b, i, Math.min(b.length - i, outputSize)));
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw new WalletSignatureException(10, th);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a() {
        MessageCenter.getInstance().register(this, BotMessageConstants.LOGIN_STATUS_CHANGED);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public final void onReceive(Message0 message0) {
        b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String n() {
        return "UlNBL0VDQi9QS0NTMVBhZGRpbmc=";
    }
}
