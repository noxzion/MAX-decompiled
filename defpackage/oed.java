package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class oed {
    public static final oed a = new oed();
    public static wia b;

    public static void a() {
        gba gbaVar;
        wia wiaVar = b;
        if (wiaVar != null && (gbaVar = (gba) wiaVar.b) != null) {
            k40 k40Var = gbaVar.a;
            k40Var.getClass();
            Handler handler = nba.a;
            nba.b((kba) k40Var.w0, jba.o);
        }
        b = null;
    }

    public static void b(fh1 fh1Var, s16 s16Var) {
        wia wiaVar = b;
        if (wiaVar == null || ((fh1) wiaVar.a).compareTo(fh1Var) <= 0) {
            a();
            gba gbaVar = (gba) s16Var.invoke();
            if (gbaVar != null) {
                b = new wia(fh1Var, gbaVar);
            }
        }
    }
}
