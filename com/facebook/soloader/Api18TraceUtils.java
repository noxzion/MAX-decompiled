package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;
import defpackage.hr1;
import defpackage.kj4;
import defpackage.me4;

@TargetApi(18)
@kj4
/* loaded from: classes.dex */
class Api18TraceUtils {
    public static void a(String str, String str2, String str3) {
        String strI = me4.i(str, str2, str3);
        if (strI.length() > 127 && str2 != null) {
            int length = (127 - str.length()) - str3.length();
            StringBuilder sbL = hr1.l(str);
            sbL.append(str2.substring(0, length));
            sbL.append(str3);
            strI = sbL.toString();
        }
        Trace.beginSection(strI);
    }
}
