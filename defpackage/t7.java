package defpackage;

import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class t7 {
    public final w4g a;
    public final String b;

    public t7(w4g w4gVar) {
        String lowerCase;
        List list = u7.d;
        lowerCase = "null";
        if (w4gVar != null) {
            String str = (String) w4gVar.c;
            lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "null";
            if (u7.d.contains(lowerCase)) {
                lowerCase = ((String) w4gVar.b) + ":" + lowerCase;
            }
        }
        this.a = w4gVar;
        this.b = lowerCase;
    }
}
