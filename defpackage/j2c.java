package defpackage;

import java.util.Locale;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public abstract class j2c {
    public static final /* synthetic */ int a = 0;

    public static c2c a(f2c f2cVar, long j) {
        c2c c2cVar = new c2c();
        r2c r2cVar = f2cVar.a;
        c2cVar.b = r2cVar;
        c2cVar.d = f2cVar.b;
        c2cVar.c = j;
        int iOrdinal = r2cVar.ordinal();
        if (iOrdinal == 1) {
            wu4 wu4Var = new wu4();
            wu4Var.a = ((vu4) f2cVar).c;
            c2cVar.f = wu4Var;
        } else if (iOrdinal == 2) {
            le4 le4Var = new le4();
            le4Var.a = ((utd) f2cVar).c;
            c2cVar.e = le4Var;
        } else if (iOrdinal == 3) {
            a10 a10Var = ((c96) f2cVar).c;
            byte[] byteArray = gr8.toByteArray(b.n(a10Var));
            xw2 xw2Var = new xw2(6);
            xw2Var.c = byteArray;
            xw2Var.b = a10Var.w0;
            c2cVar.g = xw2Var;
        } else if (iOrdinal != 4) {
            Locale locale = Locale.ENGLISH;
            throw new IllegalStateException("Unexpected value: " + f2cVar.a);
        }
        return c2cVar;
    }
}
