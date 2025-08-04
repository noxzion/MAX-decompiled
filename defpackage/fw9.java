package defpackage;

import com.google.android.exoplayer2.ParserException;

/* loaded from: classes.dex */
public final class fw9 implements d75 {
    public h75 a;
    public lzd b;
    public boolean c;

    public final boolean a(q74 q74Var) {
        boolean zF;
        jw9 jw9Var = new jw9(0);
        if (jw9Var.a(q74Var, true) && (jw9Var.a & 2) == 2) {
            int iMin = Math.min(jw9Var.e, 8);
            yze yzeVar = new yze(iMin);
            q74Var.r(yzeVar.a, 0, iMin, false);
            yzeVar.H(0);
            if (yzeVar.c() >= 5 && yzeVar.v() == 127 && yzeVar.w() == 1179402563) {
                this.b = new qi5(0);
            } else {
                yzeVar.H(0);
                try {
                    zF = r1g.F(1, yzeVar, true);
                } catch (ParserException unused) {
                    zF = false;
                }
                if (zF) {
                    this.b = new zdf(0);
                } else {
                    yzeVar.H(0);
                    if (iga.g(yzeVar, iga.o)) {
                        this.b = new iga(0);
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.d75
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
            ((yze) iw9Var.f).E(0);
            iw9Var.b = -1;
            iw9Var.d = false;
            if (j == 0) {
                lzdVar.f(!lzdVar.h);
                return;
            }
            if (lzdVar.e != 0) {
                long j3 = (lzdVar.f * j2) / 1000000;
                lzdVar.b = j3;
                kw9 kw9Var = (kw9) lzdVar.m;
                int i = mze.a;
                kw9Var.c(j3);
                lzdVar.e = 2;
            }
        }
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.a = h75Var;
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) {
        try {
            return a((q74) f75Var);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0198  */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r19, defpackage.le4 r20) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw9.i(f75, le4):int");
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
