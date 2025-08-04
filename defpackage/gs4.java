package defpackage;

/* loaded from: classes.dex */
public final class gs4 {
    public final l68 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final int f;
    public final qs4 g;

    public gs4(l68 l68Var, boolean z, boolean z2, boolean z3, long j, int i, qs4 qs4Var) {
        oyb.j("Audio and video cannot both be removed", (z && z2) ? false : true);
        this.a = l68Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = j;
        this.f = i;
        this.g = qs4Var;
    }

    public final fs4 a() {
        fs4 fs4Var = new fs4();
        fs4Var.a = this.a;
        fs4Var.b = this.b;
        fs4Var.c = this.c;
        fs4Var.d = this.d;
        fs4Var.e = this.e;
        fs4Var.f = this.f;
        fs4Var.g = this.g;
        return fs4Var;
    }

    public final long b(long j) {
        long jF;
        boolean z = this.b;
        qs4 qs4Var = this.g;
        if (z) {
            jF = -9223372036854775807L;
        } else {
            po5 po5VarListIterator = qs4Var.a.listIterator(0);
            jF = j;
            while (po5VarListIterator.hasNext()) {
                jF = ((k50) po5VarListIterator.next()).f(jF);
            }
        }
        if (this.c) {
            j = -9223372036854775807L;
        } else {
            po5 po5VarListIterator2 = qs4Var.b.listIterator(0);
            while (po5VarListIterator2.hasNext()) {
                ((uw7) po5VarListIterator2.next()).getClass();
            }
        }
        return Math.max(jF, j);
    }
}
