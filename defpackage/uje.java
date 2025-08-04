package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public abstract class uje implements lt0 {
    public static final nje a = new nje();

    public int a(boolean z) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i, pje pjeVar, sje sjeVar, int i2, boolean z) {
        int i3 = g(i, pjeVar, false).c;
        if (n(i3, sjeVar, 0L).E0 != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return n(iE, sjeVar, 0L).D0;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uje)) {
            return false;
        }
        uje ujeVar = (uje) obj;
        if (ujeVar.p() != p() || ujeVar.i() != i()) {
            return false;
        }
        sje sjeVar = new sje();
        pje pjeVar = new pje();
        sje sjeVar2 = new sje();
        pje pjeVar2 = new pje();
        for (int i = 0; i < p(); i++) {
            if (!n(i, sjeVar, 0L).equals(ujeVar.n(i, sjeVar2, 0L))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < i(); i2++) {
            if (!g(i2, pjeVar, true).equals(ujeVar.g(i2, pjeVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public final pje f(int i, pje pjeVar) {
        return g(i, pjeVar, false);
    }

    public abstract pje g(int i, pje pjeVar, boolean z);

    public pje h(Object obj, pje pjeVar) {
        return g(b(obj), pjeVar, true);
    }

    public final int hashCode() {
        sje sjeVar = new sje();
        pje pjeVar = new pje();
        int iP = p() + 217;
        for (int i = 0; i < p(); i++) {
            iP = (iP * 31) + n(i, sjeVar, 0L).hashCode();
        }
        int i2 = i() + (iP * 31);
        for (int i3 = 0; i3 < i(); i3++) {
            i2 = (i2 * 31) + g(i3, pjeVar, true).hashCode();
        }
        return i2;
    }

    public abstract int i();

    public final Pair j(sje sjeVar, pje pjeVar, int i, long j) {
        Pair pairK = k(sjeVar, pjeVar, i, j, 0L);
        pairK.getClass();
        return pairK;
    }

    public final Pair k(sje sjeVar, pje pjeVar, int i, long j, long j2) {
        swb.g(i, p());
        n(i, sjeVar, j2);
        if (j == -9223372036854775807L) {
            j = sjeVar.B0;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = sjeVar.D0;
        g(i2, pjeVar, false);
        while (i2 < sjeVar.E0 && pjeVar.X != j) {
            int i3 = i2 + 1;
            if (g(i3, pjeVar, false).X > j) {
                break;
            }
            i2 = i3;
        }
        g(i2, pjeVar, true);
        long jMin = j - pjeVar.X;
        long j3 = pjeVar.o;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = pjeVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i);

    public abstract sje n(int i, sje sjeVar, long j);

    public final void o(int i, sje sjeVar) {
        n(i, sjeVar, 0L);
    }

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }
}
