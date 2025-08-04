package defpackage;

import android.os.Handler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class yf {
    public static final AtomicInteger a = new AtomicInteger(0);
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final r7e e;
    public static final lc f;
    public static final lc g;

    static {
        r7e r7eVar = new r7e(new m(4));
        e = r7eVar;
        lc lcVar = new lc(1);
        f = lcVar;
        lc lcVar2 = new lc(2);
        g = lcVar2;
        ((Handler) r7eVar.getValue()).post(lcVar);
        ((Handler) r7eVar.getValue()).post(lcVar2);
    }

    public static void a(dz5 dz5Var, int i) {
        int iG = (int) gwf.g(dz5Var.a * 0.5f, 1.0f);
        bfe bfeVar = dz5Var.b;
        int iJ = gwf.j(bfeVar.g + i, iG, dz5Var.a);
        int i2 = bfeVar.g;
        if (iJ == i2 || iJ == i2) {
            return;
        }
        bfeVar.g = gwf.j(iJ, 1, bfeVar.f);
        cs0 cs0VarL = bfeVar.l();
        if (cs0VarL != null) {
            cs0VarL.a(bfeVar.g);
        }
    }
}
