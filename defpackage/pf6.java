package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class pf6 extends lrf {
    @Override // defpackage.pe4
    public final void a(pe4 pe4Var) {
        jg0 jg0Var = (jg0) this.b;
        int i = jg0Var.s0;
        se4 se4Var = this.h;
        Iterator it = se4Var.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((se4) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            se4Var.d(i3 + jg0Var.u0);
        } else {
            se4Var.d(i2 + jg0Var.u0);
        }
    }

    @Override // defpackage.lrf
    public final void d() {
        ff3 ff3Var = this.b;
        if (ff3Var instanceof jg0) {
            se4 se4Var = this.h;
            se4Var.b = true;
            jg0 jg0Var = (jg0) ff3Var;
            int i = jg0Var.s0;
            boolean z = jg0Var.t0;
            int i2 = 0;
            if (i == 0) {
                se4Var.e = 4;
                while (i2 < jg0Var.r0) {
                    ff3 ff3Var2 = jg0Var.q0[i2];
                    if (z || ff3Var2.g0 != 8) {
                        se4 se4Var2 = ff3Var2.d.h;
                        se4Var2.k.add(se4Var);
                        se4Var.l.add(se4Var2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                se4Var.e = 5;
                while (i2 < jg0Var.r0) {
                    ff3 ff3Var3 = jg0Var.q0[i2];
                    if (z || ff3Var3.g0 != 8) {
                        se4 se4Var3 = ff3Var3.d.i;
                        se4Var3.k.add(se4Var);
                        se4Var.l.add(se4Var3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                se4Var.e = 6;
                while (i2 < jg0Var.r0) {
                    ff3 ff3Var4 = jg0Var.q0[i2];
                    if (z || ff3Var4.g0 != 8) {
                        se4 se4Var4 = ff3Var4.e.h;
                        se4Var4.k.add(se4Var);
                        se4Var.l.add(se4Var4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            se4Var.e = 7;
            while (i2 < jg0Var.r0) {
                ff3 ff3Var5 = jg0Var.q0[i2];
                if (z || ff3Var5.g0 != 8) {
                    se4 se4Var5 = ff3Var5.e.i;
                    se4Var5.k.add(se4Var);
                    se4Var.l.add(se4Var5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.lrf
    public final void e() {
        ff3 ff3Var = this.b;
        if (ff3Var instanceof jg0) {
            int i = ((jg0) ff3Var).s0;
            se4 se4Var = this.h;
            if (i == 0 || i == 1) {
                ff3Var.Y = se4Var.g;
            } else {
                ff3Var.Z = se4Var.g;
            }
        }
    }

    @Override // defpackage.lrf
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.lrf
    public final boolean k() {
        return false;
    }

    public final void m(se4 se4Var) {
        se4 se4Var2 = this.h;
        se4Var2.k.add(se4Var);
        se4Var.l.add(se4Var2);
    }
}
