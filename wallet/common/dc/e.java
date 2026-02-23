package com.xunmeng.pinduoduo.wallet.common.dc;

import com.xunmeng.pinduoduo.wallet.common.util.WalletSignatureException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.spec.RSAKeyGenParameterSpec;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends com.xunmeng.pinduoduo.wallet.common.util.a.b {
    public KeyPair f() throws WalletSignatureException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            try {
                keyPairGenerator.initialize(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4));
                return keyPairGenerator.generateKeyPair();
            } catch (InvalidAlgorithmParameterException e) {
                throw new WalletSignatureException(4, e);
            }
        } catch (NoSuchAlgorithmException e2) {
            throw new WalletSignatureException(4, e2);
        }
    }

    public static String b() {
        return "PDD_WALLET_DIGITAL_CERT_KEY_" + com.aimi.android.common.auth.b.g();
    }

    public static String c() {
        return "PDD_WALLET_DIGITAL_CERT_INDEX_KEY_" + com.aimi.android.common.auth.b.g();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.util.a.b
    protected String a() {
        return b();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.util.a.b
    protected void e(Exception exc) {
        f.a().d(exc);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.util.a.b
    protected String d() {
        return "DDPay.DigitalCertSignatureUtils";
    }
}
