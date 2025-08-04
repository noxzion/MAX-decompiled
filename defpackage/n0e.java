package defpackage;

/* loaded from: classes.dex */
public abstract class n0e extends m0e {
    public static Double F(String str) {
        try {
            if (xnc.a.a(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
