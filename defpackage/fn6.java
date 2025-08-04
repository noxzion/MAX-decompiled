package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes2.dex */
public interface fn6 {
    default void a(tn7 tn7Var, String str, String str2, Object[] objArr, Throwable th) {
        String strConcat;
        String strG = str2 == null ? "" : str2;
        if (str2 != null && objArr != null) {
            try {
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                strConcat = String.format(locale, str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            } catch (Throwable unused) {
                strConcat = str2.concat(cs.d0(objArr, null, 63));
            }
            strG = strConcat;
        }
        if (th != null) {
            strG = hr1.g(strG, dr9.j(th));
        }
        if (strG.length() > 0) {
            d(tn7Var, str, strG, th);
        }
    }

    boolean c();

    void d(tn7 tn7Var, String str, String str2, Throwable th);
}
