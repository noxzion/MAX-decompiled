package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ka7 {
    public static String a(Date date) {
        String str;
        synchronized (xs7.v) {
            if (xs7.u == null) {
                xs7.u = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH);
            }
            str = xs7.u.format(date);
        }
        return str;
    }
}
