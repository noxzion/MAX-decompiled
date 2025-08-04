package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class i24 implements y4b {
    public final w66 a;
    public final Executor b;
    public final iq6 c;
    public final nfc d;
    public final vl4 e;
    public final boolean f;
    public final boolean g;
    public final y4b h;
    public final int i;
    public final lv1 j;

    public i24(w66 w66Var, Executor executor, iq6 iq6Var, nfc nfcVar, vl4 vl4Var, boolean z, boolean z2, y4b y4bVar, int i, lv1 lv1Var) {
        this.a = w66Var;
        this.b = executor;
        this.c = iq6Var;
        this.d = nfcVar;
        this.e = vl4Var;
        this.f = z;
        this.g = z2;
        this.h = y4bVar;
        this.i = i;
        this.j = lv1Var;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        boolean zW = n06.w();
        y4b y4bVar = this.h;
        w66 w66Var = this.a;
        if (!zW) {
            tr6 tr6Var = ((ji0) z4bVar).a;
            y4bVar.a((fye.e(tr6Var.b) || ur6.c(tr6Var.b)) ? new f24(this, ah0Var, z4bVar, new ngb(w66Var), this.d, this.g, this.i) : new e24(this, ah0Var, z4bVar, this.g, this.i), z4bVar);
            return;
        }
        n06.g("DecodeProducer#produceResults");
        try {
            tr6 tr6Var2 = ((ji0) z4bVar).a;
            y4bVar.a((fye.e(tr6Var2.b) || ur6.c(tr6Var2.b)) ? new f24(this, ah0Var, z4bVar, new ngb(w66Var), this.d, this.g, this.i) : new e24(this, ah0Var, z4bVar, this.g, this.i), z4bVar);
            n06.m();
        } catch (Throwable th) {
            n06.m();
            throw th;
        }
    }
}
