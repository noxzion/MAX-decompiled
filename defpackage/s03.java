package defpackage;

import com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s03 extends u83 {
    public final yh0 k;
    public final long m;
    public q03 q;
    public ClippingMediaSource$IllegalClippingException r;
    public long s;
    public long t;
    public final long l = 0;
    public final boolean n = true;
    public final ArrayList o = new ArrayList();
    public final sje p = new sje();

    public s03(chb chbVar, long j) {
        this.k = chbVar;
        this.m = j;
    }

    @Override // defpackage.yh0
    public final r88 a(re8 re8Var, l34 l34Var, long j) {
        o03 o03Var = new o03(this.k.a(re8Var, l34Var, j), this.n, this.s, this.t);
        this.o.add(o03Var);
        return o03Var;
    }

    @Override // defpackage.yh0
    public final j68 f() {
        return this.k.f();
    }

    @Override // defpackage.u83, defpackage.yh0
    public final void g() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.r;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.g();
    }

    @Override // defpackage.yh0
    public final void i(bqe bqeVar) {
        this.j = bqeVar;
        this.i = mze.m(null);
        r(null, this.k);
    }

    @Override // defpackage.yh0
    public final void k(r88 r88Var) {
        ArrayList arrayList = this.o;
        swb.h(arrayList.remove(r88Var));
        this.k.k(((o03) r88Var).a);
        if (arrayList.isEmpty()) {
            q03 q03Var = this.q;
            q03Var.getClass();
            s(q03Var.b);
        }
    }

    @Override // defpackage.u83, defpackage.yh0
    public final void m() {
        super.m();
        this.r = null;
        this.q = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u83
    public final void q(Integer num, yh0 yh0Var, uje ujeVar) {
        if (this.r != null) {
            return;
        }
        s(ujeVar);
    }

    public final void s(uje ujeVar) {
        long j;
        sje sjeVar = this.p;
        ujeVar.o(0, sjeVar);
        long j2 = sjeVar.F0;
        q03 q03Var = this.q;
        ArrayList arrayList = this.o;
        long j3 = this.m;
        if (q03Var == null || arrayList.isEmpty()) {
            j = this.l;
            this.s = j2 + j;
            this.t = j3 != Long.MIN_VALUE ? j2 + j3 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                o03 o03Var = (o03) arrayList.get(i);
                long j4 = this.s;
                long j5 = this.t;
                o03Var.X = j4;
                o03Var.Y = j5;
            }
        } else {
            j = this.s - j2;
            j3 = j3 != Long.MIN_VALUE ? this.t - j2 : Long.MIN_VALUE;
        }
        try {
            q03 q03Var2 = new q03(ujeVar, j, j3);
            this.q = q03Var2;
            j(q03Var2);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.r = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((o03) arrayList.get(i2)).Z = this.r;
            }
        }
    }
}
