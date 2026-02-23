package com.xunmeng.pinduoduo.wallet.common.util.a;

import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.wallet.common.util.WalletSignatureException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import javax.security.auth.x500.X500Principal;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class b {
    private KeyStore b;
    protected KeyPair g;

    protected abstract String a();

    protected abstract String d();

    protected abstract void e(Exception exc);

    public void l() {
        this.g = null;
    }

    private Map<String, String> f(Map<String, String> map) {
        TreeMap treeMap = new TreeMap(c.f25660a);
        if (map != null) {
            treeMap.putAll(map);
        }
        return treeMap;
    }

    public KeyPair k() {
        if (this.g != null) {
            Logger.logI(d(), "\u0005\u00075IH", "0");
            return this.g;
        }
        KeyPair n = n();
        this.g = n;
        return n;
    }

    public Map<String, String> m() {
        HashMap hashMap = new HashMap(2);
        if (this.b == null) {
            Logger.logE(d(), "\u0005\u00075II", "0");
            return hashMap;
        } else if (s()) {
            Logger.logI(d(), "\u0005\u00075J8", "0");
            return hashMap;
        } else {
            try {
                l.I(hashMap, "count", String.valueOf(this.b.size()));
                StringBuilder sb = new StringBuilder();
                Enumeration<String> aliases = this.b.aliases();
                while (aliases.hasMoreElements()) {
                    if (sb.length() != 0) {
                        sb.append(";\n");
                    }
                    sb.append(aliases.nextElement());
                }
                l.I(hashMap, "alias", sb.toString());
            } catch (KeyStoreException e) {
                Logger.e(d(), e);
            }
            return hashMap;
        }
    }

    public Signature p(PrivateKey privateKey, boolean z) throws WalletSignatureException {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            return signature;
        } catch (InvalidKeyException e) {
            Logger.e(d(), "[initSignature]", e);
            throw new WalletSignatureException(4, "InvalidKeyException");
        } catch (NoSuchAlgorithmException e2) {
            Logger.e(d(), "[initSignature]", e2);
            if (!z) {
                return null;
            }
            throw new WalletSignatureException(5, "NoSuchAlgorithmException");
        }
    }

    public b() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.b = keyStore;
            keyStore.load(null);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            Logger.e(d(), "[construct]", e);
        }
    }

    private String c(Map<String, String> map) {
        String str;
        Map<String, String> f = f(map);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str2 : f.keySet()) {
            Object h = l.h(f, str2.toString());
            if (h != null && !TextUtils.isEmpty(h.toString())) {
                if (i == 0) {
                    str = com.pushsdk.a.d;
                } else {
                    str = "&";
                }
                sb.append(str);
                sb.append((Object) str2);
                sb.append("=");
                sb.append(h);
                i++;
            }
        }
        return sb.toString();
    }

    public static String r(PublicKey publicKey) {
        return com.xunmeng.pinduoduo.basekit.commonutil.a.a(publicKey.getEncoded());
    }

    private static boolean s() {
        return AbTest.instance().isFlowControl("ab_wallet_forbid_keystore_status_5700", false);
    }

    public KeyPair h(boolean z, boolean z2) {
        try {
            return i(z, z2);
        } catch (Exception e) {
            Logger.e(d(), "[generateKeyPair]", e);
            e(e);
            return null;
        }
    }

    public KeyPair i(boolean z, boolean z2) throws Exception {
        int i;
        Logger.logI(d(), "\u0005\u00075Ia", "0");
        if (z) {
            i = 15;
        } else {
            i = 12;
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        KeyGenParameterSpec.Builder userAuthenticationRequired = new KeyGenParameterSpec.Builder(a(), i).setKeySize(2048).setDigests("SHA-256").setSignaturePaddings("PKCS1").setUserAuthenticationRequired(z2);
        if (z) {
            userAuthenticationRequired.setEncryptionPaddings("PKCS1Padding");
        }
        keyPairGenerator.initialize(userAuthenticationRequired.build());
        return keyPairGenerator.generateKeyPair();
    }

    public KeyPair j() throws Exception {
        Logger.logI(d(), "\u0005\u00075Ix", "0");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 3);
        KeyPairGeneratorSpec.Builder alias = new KeyPairGeneratorSpec.Builder(NewBaseApplication.getContext()).setAlias(a());
        KeyPairGeneratorSpec.Builder endDate = alias.setSubject(new X500Principal("CN=" + a())).setSerialNumber(BigInteger.valueOf(1337L)).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime());
        if (Build.VERSION.SDK_INT >= 19) {
            endDate.setKeySize(2048);
        }
        keyPairGenerator.initialize(endDate.build());
        return keyPairGenerator.generateKeyPair();
    }

    public KeyPair n() {
        Logger.logI(d(), "\u0005\u00075Jf", "0");
        try {
            if (!this.b.containsAlias(a())) {
                Logger.logI(d(), "\u0005\u00075Jg", "0");
                return null;
            }
            Certificate certificate = this.b.getCertificate(a());
            if (certificate == null) {
                Logger.logI(d(), "\u0005\u00075Jh", "0");
                return null;
            }
            PublicKey publicKey = certificate.getPublicKey();
            Logger.logI(d(), "\u0005\u00075Ji", "0");
            Logger.logI(d(), "\u0005\u00075Jj", "0");
            return new KeyPair(publicKey, (PrivateKey) this.b.getKey(a(), null));
        } catch (NullPointerException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException e) {
            Logger.e(d(), "[getCurrentKey]", e);
            return null;
        }
    }

    public void o() {
        Logger.logI(d(), "\u0005\u00075JH", "0");
        try {
            this.b.deleteEntry(a());
        } catch (Exception e) {
            Logger.e(d(), "[deleteCurrentKey]", e);
        }
    }

    public String q(Signature signature, Map<String, String> map) {
        try {
            signature.update(c(map).getBytes("utf-8"));
            return com.xunmeng.pinduoduo.basekit.commonutil.a.a(signature.sign());
        } catch (UnsupportedEncodingException | SignatureException e) {
            Logger.e(d(), "[getSign]", e);
            return null;
        }
    }
}
