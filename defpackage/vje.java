package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public abstract class vje {
    public static final oje a = new oje();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        int i = oze.a;
        b = Integer.toString(0, 36);
        c = Integer.toString(1, 36);
        d = Integer.toString(2, 36);
    }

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

    public final int d(int i, qje qjeVar, tje tjeVar, int i2, boolean z) {
        int i3 = g(i, qjeVar, false).c;
        if (n(i3, tjeVar, 0L).o != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return n(iE, tjeVar, 0L).n;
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

    public boolean equals(Object obj) {
        int iC;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vje)) {
            return false;
        }
        vje vjeVar = (vje) obj;
        if (vjeVar.p() != p() || vjeVar.i() != i()) {
            return false;
        }
        tje tjeVar = new tje();
        qje qjeVar = new qje();
        tje tjeVar2 = new tje();
        qje qjeVar2 = new qje();
        for (int i = 0; i < p(); i++) {
            if (!n(i, tjeVar, 0L).equals(vjeVar.n(i, tjeVar2, 0L))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < i(); i2++) {
            if (!g(i2, qjeVar, true).equals(vjeVar.g(i2, qjeVar2, true))) {
                return false;
            }
        }
        int iA = a(true);
        if (iA != vjeVar.a(true) || (iC = c(true)) != vjeVar.c(true)) {
            return false;
        }
        while (iA != iC) {
            int iE = e(iA, 0, true);
            if (iE != vjeVar.e(iA, 0, true)) {
                return false;
            }
            iA = iE;
        }
        return true;
    }

    public final qje f(int i, qje qjeVar) {
        return g(i, qjeVar, false);
    }

    public abstract qje g(int i, qje qjeVar, boolean z);

    public qje h(Object obj, qje qjeVar) {
        return g(b(obj), qjeVar, true);
    }

    public int hashCode() {
        tje tjeVar = new tje();
        qje qjeVar = new qje();
        int iP = p() + 217;
        for (int i = 0; i < p(); i++) {
            iP = (iP * 31) + n(i, tjeVar, 0L).hashCode();
        }
        int i2 = i() + (iP * 31);
        for (int i3 = 0; i3 < i(); i3++) {
            i2 = (i2 * 31) + g(i3, qjeVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i2 = (i2 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i2;
    }

    public abstract int i();

    public final Pair j(tje tjeVar, qje qjeVar, int i, long j) {
        Pair pairK = k(tjeVar, qjeVar, i, j, 0L);
        pairK.getClass();
        return pairK;
    }

    public final Pair k(tje tjeVar, qje qjeVar, int i, long j, long j2) {
        oyb.f(i, p());
        n(i, tjeVar, j2);
        if (j == -9223372036854775807L) {
            j = tjeVar.l;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = tjeVar.n;
        g(i2, qjeVar, false);
        while (i2 < tjeVar.o && qjeVar.e != j) {
            int i3 = i2 + 1;
            if (g(i3, qjeVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        g(i2, qjeVar, true);
        long jMin = j - qjeVar.e;
        long j3 = qjeVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = qjeVar.b;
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

    public abstract tje n(int i, tje tjeVar, long j);

    public final void o(int i, tje tjeVar) {
        n(i, tjeVar, 0L);
    }

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }
}
