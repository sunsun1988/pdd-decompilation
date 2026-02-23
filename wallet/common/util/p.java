package com.xunmeng.pinduoduo.wallet.common.util;

import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdTypeItem;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    public static String o() {
        return a.a("real_name_popup");
    }

    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("wallet.card_not_support_code", "2000048"), 2000048L);
    }

    public static String b() {
        return Configuration.getInstance().getConfiguration("wallet.card_not_support_link", "sub_supported_ginkoh.html");
    }

    public static String c() {
        return Configuration.getInstance().getConfiguration("wallet.bank_auto_bind_link", "sub_bank_one_click_bind.html");
    }

    public static String d() {
        return Configuration.getInstance().getConfiguration("wallet.fast_bind_link_registry", "{\"1\": \"sub_bank_one_click_bind_jump.html\"}");
    }

    public static String e() {
        return Configuration.getInstance().getConfiguration("wallet.fast_bind_page_name", "sub_bank_one_click_bind");
    }

    public static String f() {
        return Configuration.getInstance().getConfiguration("wallet.foreign_card_info_input_link", "sub_bank_foreign_card_info.html");
    }

    public static long g() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("wallet.ocr_preparation_timeout", "10000"), VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    }

    public static String h() {
        return Configuration.getInstance().getConfiguration("wallet.pay_bind_popup_link", "txpopup_pay_bind_inspire.html");
    }

    public static int i() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("wallet.pay_popup_time", "30000"), StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT);
    }

    public static String j() {
        return Configuration.getInstance().getConfiguration("wallet.real_name_cert_page_link", "sub_ddpay_real_name_cert.html");
    }

    public static String k() {
        return Configuration.getInstance().getConfiguration("wallet.web_wallet_home_link", "sub_wallet_home.html");
    }

    public static IdTypeItem l() {
        IdTypeItem idTypeItem = null;
        String configuration = Configuration.getInstance().getConfiguration("wallet.id_type_default_select", null);
        if (configuration != null) {
            idTypeItem = (IdTypeItem) JSONFormatUtils.fromJson(configuration, IdTypeItem.class);
        }
        if (idTypeItem == null) {
            return new IdTypeItem(1, "居民身份证", "身份证号");
        }
        return idTypeItem;
    }

    public static int m() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("wallet.crypto_out_block_size", "256"), TDnsSourceType.kDSourceProxy);
    }

    public static int n() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("wallet.crypto_in_block_size", "245"), 245);
    }
}
