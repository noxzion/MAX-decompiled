package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class chb extends yh0 {
    public final j68 h;
    public final c68 i;
    public final mz3 j;
    public final ss8 k;
    public final mo4 l;
    public final lk9 m;
    public final int n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public bqe s;

    public chb(j68 j68Var, mz3 mz3Var, ss8 ss8Var, mo4 mo4Var, lk9 lk9Var) {
        c68 c68Var = j68Var.b;
        c68Var.getClass();
        this.i = c68Var;
        this.h = j68Var;
        this.j = mz3Var;
        this.k = ss8Var;
        this.l = mo4Var;
        this.m = lk9Var;
        this.n = 1048576;
        this.o = true;
        this.p = -9223372036854775807L;
    }

    @Override // defpackage.yh0
    public final r88 a(re8 re8Var, l34 l34Var, long j) {
        oz3 oz3VarA = this.j.a();
        bqe bqeVar = this.s;
        if (bqeVar != null) {
            oz3VarA.O(bqeVar);
        }
        Uri uri = this.i.a;
        swb.i(this.g);
        s74 s74Var = (s74) ((j75) this.k.b);
        it4 it4Var = new it4();
        it4Var.a = s74Var;
        return new xgb(uri, oz3VarA, it4Var, this.l, new eo4(this.d.c, 0, re8Var), this.m, new af8((CopyOnWriteArrayList) this.c.d, 0, re8Var, 0L), this, l34Var, this.n);
    }

    @Override // defpackage.yh0
    public final j68 f() {
        return this.h;
    }

    @Override // defpackage.yh0
    public final void g() {
    }

    @Override // defpackage.yh0
    public final void i(bqe bqeVar) {
        this.s = bqeVar;
        mo4 mo4Var = this.l;
        mo4Var.prepare();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        bza bzaVar = this.g;
        swb.i(bzaVar);
        mo4Var.c(looperMyLooper, bzaVar);
        p();
    }

    @Override // defpackage.yh0
    public final void k(r88 r88Var) {
        xgb xgbVar = (xgb) r88Var;
        if (xgbVar.K0) {
            for (vjc vjcVar : xgbVar.H0) {
                vjcVar.i();
                yn4 yn4Var = vjcVar.h;
                if (yn4Var != null) {
                    yn4Var.f(vjcVar.e);
                    vjcVar.h = null;
                    vjcVar.g = null;
                }
            }
        }
        xgbVar.z0.F(xgbVar);
        xgbVar.E0.removeCallbacksAndMessages(null);
        xgbVar.F0 = null;
        xgbVar.a1 = true;
    }

    @Override // defpackage.yh0
    public final void m() {
        this.l.release();
    }

    public final void p() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        j68 j68Var = this.h;
        cid cidVar = new cid(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, j68Var, z2 ? j68Var.c : null);
        j(this.o ? new zgb(cidVar) : cidVar);
    }

    public final void q(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        if (!this.o && this.p == j && this.q == z && this.r == z2) {
            return;
        }
        this.p = j;
        this.q = z;
        this.r = z2;
        this.o = false;
        p();
    }
}
