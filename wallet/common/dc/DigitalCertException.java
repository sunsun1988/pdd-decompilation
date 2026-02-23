package com.xunmeng.pinduoduo.wallet.common.dc;

import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.util.WalletSignatureException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DigitalCertException extends WalletSignatureException {
    public static DigitalCertException createLibException(int i) {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = WalletMarmot.MarmotError.DIGITAL_CERT_SIGNATURE_ERROR.getErrorMsg();
                    } else {
                        str = ImString.get(R.string.wallet_common_digital_cert_crypto_white_box_error);
                    }
                } else {
                    str = ImString.get(R.string.wallet_common_digital_cert_crypto_base64_decode_error);
                }
            } else {
                str = ImString.get(R.string.wallet_common_digital_cert_crypto_lib_not_loaded);
            }
        } else {
            str = ImString.get(R.string.wallet_common_digital_cert_crypto_input_empty);
        }
        return new DigitalCertException(103, str);
    }

    public DigitalCertException(int i, String str) {
        super(i, str);
    }

    public DigitalCertException(int i, Throwable th) {
        super(i, th);
    }

    public DigitalCertException(int i) {
        super(i);
    }
}
