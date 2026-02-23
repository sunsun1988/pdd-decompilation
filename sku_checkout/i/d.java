package com.xunmeng.pinduoduo.sku_checkout.i;

import android.text.TextUtils;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static String a(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        String str = ImString.get(R.string.app_sku_checkout_window_default_bottom);
        String aw = bVar.aw("system_language", com.pushsdk.a.d);
        if (a.bO() && !TextUtils.isEmpty(aw)) {
            char c = 65535;
            int i = l.i(aw);
            if (i != 3241) {
                if (i != 3383) {
                    if (i != 3424) {
                        if (i != 3428) {
                            if (i != 3494) {
                                if (i == 3651 && l.R(aw, "ru")) {
                                    c = 3;
                                }
                            } else if (l.R(aw, "ms")) {
                                c = 2;
                            }
                        } else if (l.R(aw, "ko")) {
                            c = 1;
                        }
                    } else if (l.R(aw, "kk")) {
                        c = 4;
                    }
                } else if (l.R(aw, "ja")) {
                    c = 0;
                }
            } else if (l.R(aw, "en")) {
                c = 5;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c != 4) {
                                if (c == 5) {
                                    return "Pay now";
                                }
                                return str;
                            }
                            return "Қазір төлем жасау";
                        }
                        return "Оплатить сейчас";
                    }
                    return "Bayar segera";
                }
                return "바로 결제합니다";
            }
            return "即時支払い";
        }
        return str;
    }

    public static String b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        String str = ImString.get(R.string.app_sku_checkout_pay_channel_windows_title);
        String aw = bVar.aw("system_language", com.pushsdk.a.d);
        if (a.bO() && !TextUtils.isEmpty(aw)) {
            char c = 65535;
            int i = l.i(aw);
            if (i != 3241) {
                if (i != 3383) {
                    if (i != 3424) {
                        if (i != 3428) {
                            if (i != 3494) {
                                if (i == 3651 && l.R(aw, "ru")) {
                                    c = 3;
                                }
                            } else if (l.R(aw, "ms")) {
                                c = 2;
                            }
                        } else if (l.R(aw, "ko")) {
                            c = 1;
                        }
                    } else if (l.R(aw, "kk")) {
                        c = 4;
                    }
                } else if (l.R(aw, "ja")) {
                    c = 0;
                }
            } else if (l.R(aw, "en")) {
                c = 5;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c != 4) {
                                if (c == 5) {
                                    return "Select payment method";
                                }
                                return str;
                            }
                            return "Төлем тәсілін таңдаңыз";
                        }
                        return "Выберите способ оплаты";
                    }
                    return "Pilih kaedah pembayaran";
                }
                return "결제방법 선택합니다";
            }
            return "支払方法の選択";
        }
        return str;
    }

    public static void c(TextView textView, TextView textView2, String str) {
        if (a.bO() && !TextUtils.isEmpty(str) && textView != null && textView2 != null) {
            String str2 = ImString.get(R.string.app_sku_checkout_payment_time_tip1);
            String str3 = ImString.get(R.string.app_sku_checkout_payment_time_tip2);
            char c = 65535;
            int i = l.i(str);
            if (i != 3241) {
                if (i != 3383) {
                    if (i != 3424) {
                        if (i != 3428) {
                            if (i != 3494) {
                                if (i == 3651 && l.R(str, "ru")) {
                                    c = 3;
                                }
                            } else if (l.R(str, "ms")) {
                                c = 2;
                            }
                        } else if (l.R(str, "ko")) {
                            c = 1;
                        }
                    } else if (l.R(str, "kk")) {
                        c = 4;
                    }
                } else if (l.R(str, "ja")) {
                    c = 0;
                }
            } else if (l.R(str, "en")) {
                c = 5;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c != 4) {
                                if (c == 5) {
                                    str2 = "Please pay within ";
                                }
                            } else {
                                str2 = "Күтілуде, ";
                                str3 = "ішінде төлеңіз";
                            }
                            l.O(textView, str2);
                            l.O(textView2, str3);
                        }
                        str2 = "Оплатите в течение ";
                    } else {
                        str2 = "Sila bayar dalam masa ";
                    }
                    str3 = com.pushsdk.a.d;
                    l.O(textView, str2);
                    l.O(textView2, str3);
                }
                str3 = " 이내에 결제해 주세요";
            } else {
                str3 = "以内にお支払い下さい";
            }
            str2 = com.pushsdk.a.d;
            l.O(textView, str2);
            l.O(textView2, str3);
        }
    }
}
