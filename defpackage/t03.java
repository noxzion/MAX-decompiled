package defpackage;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t03 extends tuf {
    public final long l;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final ArrayList q;
    public final tje r;
    public r03 s;
    public ClippingMediaSource$IllegalClippingException t;
    public long u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t03(zh0 zh0Var, long j, long j2, boolean z, boolean z2, boolean z3) {
        super(zh0Var);
        zh0Var.getClass();
        oyb.d(j >= 0);
        this.l = j;
        this.m = j2;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = new ArrayList();
        this.r = new tje();
    }

    @Override // defpackage.tuf
    public final void A(vje vjeVar) {
        if (this.t != null) {
            return;
        }
        C(vjeVar);
    }

    public final void C(vje vjeVar) {
        long j;
        long j2;
        long j3;
        tje tjeVar = this.r;
        vjeVar.o(0, tjeVar);
        long j4 = tjeVar.p;
        r03 r03Var = this.s;
        ArrayList arrayList = this.q;
        long j5 = this.m;
        if (r03Var == null || arrayList.isEmpty() || this.o) {
            boolean z = this.p;
            long j6 = this.l;
            if (z) {
                long j7 = tjeVar.l;
                j6 += j7;
                j = j7 + j5;
            } else {
                j = j5;
            }
            this.u = j4 + j6;
            this.v = j5 != Long.MIN_VALUE ? j4 + j : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                p03 p03Var = (p03) arrayList.get(i);
                long j8 = this.u;
                long j9 = this.v;
                p03Var.X = j8;
                p03Var.Y = j9;
            }
            j2 = j6;
            j3 = j;
        } else {
            long j10 = this.u - j4;
            j3 = j5 != Long.MIN_VALUE ? this.v - j4 : Long.MIN_VALUE;
            j2 = j10;
        }
        try {
            r03 r03Var2 = new r03(vjeVar, j2, j3);
            this.s = r03Var2;
            n(r03Var2);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.t = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((p03) arrayList.get(i2)).Z = this.t;
            }
        }
    }

    @Override // defpackage.zh0
    public final boolean a(l68 l68Var) {
        zh0 zh0Var = this.k;
        return zh0Var.i().e.equals(l68Var.e) && zh0Var.a(l68Var);
    }

    @Override // defpackage.zh0
    public final s88 c(se8 se8Var, l34 l34Var, long j) {
        p03 p03Var = new p03(this.k.c(se8Var, l34Var, j), this.n, this.u, this.v);
        this.q.add(p03Var);
        return p03Var;
    }

    @Override // defpackage.v83, defpackage.zh0
    public final void k() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.t;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.k();
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        ArrayList arrayList = this.q;
        oyb.k(arrayList.remove(s88Var));
        this.k.o(((p03) s88Var).a);
        if (!arrayList.isEmpty() || this.o) {
            return;
        }
        r03 r03Var = this.s;
        r03Var.getClass();
        C(r03Var.e);
    }

    @Override // defpackage.v83, defpackage.zh0
    public final void q() {
        super.q();
        this.t = null;
        this.s = null;
    }
}
