package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class hb2 {
    public final pk a;
    public final t52 b;
    public final to8 c;
    public final g2b d;
    public final ed3 e;
    public final rp8 f;

    public hb2(pk pkVar, t52 t52Var, to8 to8Var, g2b g2bVar, ed3 ed3Var, rp8 rp8Var) {
        this.a = pkVar;
        this.b = t52Var;
        this.c = to8Var;
        this.d = g2bVar;
        this.e = ed3Var;
        this.f = rp8Var;
    }

    public final long a(i22 i22Var, vo8 vo8Var, boolean z, Set set) {
        int i;
        hb2 hb2Var;
        long j = i22Var.b.a;
        long j2 = vo8Var != null ? vo8Var.b : 0L;
        long j3 = vo8Var != null ? vo8Var.c : 0L;
        int i2 = z ? 100 : 0;
        if (z) {
            hb2Var = this;
            i = 0;
        } else {
            i = 100;
            hb2Var = this;
        }
        gy9 gy9Var = (gy9) hb2Var.a;
        long j4 = i22Var.a;
        if (gy9Var.o(j4)) {
            return gy9.v(gy9Var, new sa2(((j2b) gy9Var.z()).a.n(), j4, j, j2, j3, i2, i, set));
        }
        return 0L;
    }

    public final boolean b(boolean z) {
        int i = ((j2b) this.d).c.g.getInt("app.media.load.gif", 0);
        return z ? c(i) : i != -1;
    }

    public final boolean c(int i) {
        ed3 ed3Var = this.e;
        boolean zG = ed3Var.g();
        wd3 wd3VarB = ed3Var.b();
        if (i != -1) {
            return i != 0 ? wd3VarB == wd3.c : wd3VarB == wd3.c || ((j2b) this.d).c.m() || !zG;
        }
        return false;
    }

    public final boolean d() {
        return c(((j2b) this.d).c.g.getInt("app.media.load.photo", 0));
    }

    public final boolean e(boolean z) {
        int i = ((j2b) this.d).c.g.getInt("app.media.load.stickers", 0);
        return z ? c(i) : i != -1;
    }
}
