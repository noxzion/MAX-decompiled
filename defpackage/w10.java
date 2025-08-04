package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class w10 {
    public static final /* synthetic */ int d = 0;
    public final nj4 a;
    public final tt0 b;
    public final nj4 c;

    public w10(nj4 nj4Var, tt0 tt0Var, nj4 nj4Var2) {
        this.a = nj4Var;
        this.b = tt0Var;
        this.c = nj4Var2;
    }

    public static boolean a(jj7 jj7Var) {
        i10 i10Var;
        v00 v00Var;
        l00 l00Var;
        n10 n10Var;
        a10 a10Var;
        if (jj7Var == null) {
            return true;
        }
        for (o10 o10Var : (List) jj7Var.a) {
            if (o10Var.a == j10.c && (a10Var = o10Var.b) != null && r1g.p(a10Var.Z)) {
                return false;
            }
            j10 j10Var = j10.o;
            j10 j10Var2 = o10Var.a;
            if (j10Var2 == j10Var && (n10Var = o10Var.d) != null && n10Var.a == 0) {
                return false;
            }
            if (j10Var2 == j10.X && (l00Var = o10Var.e) != null && l00Var.a == 0) {
                return false;
            }
            if (j10Var2 == j10.y0 && (v00Var = o10Var.j) != null && v00Var.a == 0) {
                return false;
            }
            if (j10Var2 == j10.Y && (i10Var = o10Var.f) != null && i10Var.a == 0) {
                return false;
            }
            if (o10Var.w == c10.b) {
                return false;
            }
        }
        return true;
    }

    public final void b(vo8 vo8Var) {
        if (vo8Var.m()) {
            Iterator it = ((List) vo8Var.D0.a).iterator();
            while (it.hasNext()) {
                d(vo8Var.b, ((o10) it.next()).q, c10.b);
            }
        }
    }

    public final void c() {
        to8 to8Var = (to8) this.a.get();
        s59 s59Var = bp8.b;
        Iterator it = to8Var.s().iterator();
        while (it.hasNext()) {
            vo8 vo8Var = (vo8) it.next();
            if (vo8Var.m()) {
                Iterator it2 = ((List) vo8Var.D0.a).iterator();
                while (it2.hasNext()) {
                    d(vo8Var.b, ((o10) it2.next()).q, c10.a);
                }
            }
        }
    }

    public final void d(long j, String str, c10 c10Var) {
        ((to8) this.a.get()).v(j, str, new rgc(7, c10Var));
    }
}
