package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ie8 implements hc8 {
    public final hn6 a;

    public ie8(hn6 hn6Var) {
        this.a = hn6Var;
    }

    @Override // defpackage.hc8
    public final void b(int i) {
        this.a.b(i);
    }

    @Override // defpackage.hc8
    public final void d(int i, fza fzaVar, eya eyaVar, boolean z, boolean z2, int i2) {
        Bundle bundleT;
        oyb.k(i2 != 0);
        boolean z3 = z || !eyaVar.a(17);
        boolean z4 = z2 || !eyaVar.a(30);
        hn6 hn6Var = this.a;
        if (i2 < 2) {
            hn6Var.q0(i, fzaVar.q(eyaVar, z, true).t(i2), z3);
            return;
        }
        fza fzaVarQ = fzaVar.q(eyaVar, z, z2);
        if (hn6Var instanceof z48) {
            bundleT = new Bundle();
            bundleT.putBinder(fza.l0, new eza(fzaVarQ));
        } else {
            bundleT = fzaVarQ.t(i2);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(dza.d, z3);
        bundle.putBoolean(dza.e, z4);
        hn6Var.H(i, bundleT, bundle);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ie8.class) {
            return false;
        }
        return oze.a(this.a.asBinder(), ((ie8) obj).a.asBinder());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r2 != 4) goto L26;
     */
    @Override // defpackage.hc8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r8, defpackage.gb7 r9) {
        /*
            r7 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = defpackage.gb7.g
            int r2 = r9.a
            r0.putInt(r1, r2)
            java.lang.String r1 = defpackage.gb7.h
            long r2 = r9.b
            r0.putLong(r1, r2)
            h78 r1 = r9.e
            if (r1 == 0) goto L3d
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = defpackage.h78.e
            android.os.Bundle r4 = r1.a
            r2.putBundle(r3, r4)
            java.lang.String r3 = defpackage.h78.f
            boolean r4 = r1.b
            r2.putBoolean(r3, r4)
            java.lang.String r3 = defpackage.h78.g
            boolean r4 = r1.c
            r2.putBoolean(r3, r4)
            java.lang.String r3 = defpackage.h78.h
            boolean r1 = r1.d
            r2.putBoolean(r3, r1)
            java.lang.String r1 = defpackage.gb7.i
            r0.putBundle(r1, r2)
        L3d:
            f2d r1 = r9.f
            if (r1 == 0) goto L4a
            android.os.Bundle r1 = r1.b()
            java.lang.String r2 = defpackage.gb7.l
            r0.putBundle(r2, r1)
        L4a:
            java.lang.String r1 = defpackage.gb7.k
            int r2 = r9.d
            r0.putInt(r1, r2)
            java.lang.Object r9 = r9.c
            if (r9 != 0) goto L56
            goto L99
        L56:
            r1 = 1
            if (r2 == r1) goto L9f
            java.lang.String r1 = defpackage.gb7.j
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L90
            r3 = 3
            if (r2 == r3) goto L66
            r9 = 4
            if (r2 == r9) goto L9f
            goto L99
        L66:
            it0 r2 = new it0
            ws6 r9 = (defpackage.ws6) r9
            ts6 r3 = defpackage.ws6.i()
            r5 = r4
        L6f:
            int r6 = r9.size()
            if (r5 >= r6) goto L85
            java.lang.Object r6 = r9.get(r5)
            l68 r6 = (defpackage.l68) r6
            android.os.Bundle r6 = r6.d(r4)
            r3.a(r6)
            int r5 = r5 + 1
            goto L6f
        L85:
            e8c r9 = r3.j()
            r2.<init>(r9)
            r0.putBinder(r1, r2)
            goto L99
        L90:
            l68 r9 = (defpackage.l68) r9
            android.os.Bundle r9 = r9.d(r4)
            r0.putBundle(r1, r9)
        L99:
            hn6 r7 = r7.a
            r7.M(r8, r0)
            return
        L9f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.f(int, gb7):void");
    }

    @Override // defpackage.hc8
    public final void h(int i, eya eyaVar) {
        this.a.A(i, eyaVar.f());
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // defpackage.hc8
    public final void i(int i, p2d p2dVar) {
        this.a.F0(i, p2dVar.b());
    }

    @Override // defpackage.hc8
    public final void j(int i, n2d n2dVar, boolean z, boolean z2, int i2) {
        this.a.D(i, n2dVar.a(z, z2).c(i2));
    }

    @Override // defpackage.hc8
    public final void onDisconnected() {
        this.a.c(0);
    }
}
