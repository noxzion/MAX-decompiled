package defpackage;

import androidx.media3.common.ParserException;

/* loaded from: classes.dex */
public final class gw9 implements e75 {
    public i75 a;
    public lzd b;
    public boolean c;

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.a = i75Var;
    }

    public final boolean a(r74 r74Var) {
        boolean zG;
        jw9 jw9Var = new jw9(1);
        if (jw9Var.b(r74Var, true) && (jw9Var.a & 2) == 2) {
            int iMin = Math.min(jw9Var.e, 8);
            ija ijaVar = new ija(iMin);
            r74Var.r(ijaVar.a, 0, iMin, false);
            ijaVar.G(0);
            if (ijaVar.a() >= 5 && ijaVar.u() == 127 && ijaVar.w() == 1179402563) {
                this.b = new ri5(1);
            } else {
                ijaVar.G(0);
                try {
                    zG = h2g.G(1, ijaVar, true);
                } catch (ParserException unused) {
                    zG = false;
                }
                if (zG) {
                    this.b = new aef(1);
                } else {
                    ijaVar.G(0);
                    if (jga.g(ijaVar, jga.p)) {
                        this.b = new jga(1);
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        lzd lzdVar = this.b;
        if (lzdVar != null) {
            iw9 iw9Var = (iw9) lzdVar.j;
            jw9 jw9Var = (jw9) iw9Var.e;
            jw9Var.a = 0;
            jw9Var.b = 0L;
            jw9Var.c = 0;
            jw9Var.d = 0;
            jw9Var.e = 0;
            ((ija) iw9Var.f).D(0);
            iw9Var.b = -1;
            iw9Var.d = false;
            if (j == 0) {
                lzdVar.f(!lzdVar.h);
                return;
            }
            if (lzdVar.e != 0) {
                long j3 = (lzdVar.f * j2) / 1000000;
                lzdVar.b = j3;
                lw9 lw9Var = (lw9) lzdVar.m;
                int i = oze.a;
                lw9Var.c(j3);
                lzdVar.e = 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019a  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r19, defpackage.le4 r20) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw9.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        try {
            return a((r74) g75Var);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
