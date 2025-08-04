package defpackage;

import java.util.Collections;
import java.util.List;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class fzc implements pf4 {
    public final mge a;
    public final PmsKey b;
    public final boolean c;
    public final int d;
    public final t97 e;
    public final t97 f;
    public final long g;
    public final grd h;
    public final t0c i;

    public fzc(lge lgeVar, PmsKey pmsKey, boolean z, int i) {
        this.a = lgeVar;
        this.b = pmsKey;
        this.c = z;
        this.d = i;
        ag4 ag4Var = ag4.a;
        this.e = ag4Var.getAccessor().d(sqc.class);
        this.f = ag4Var.getAccessor().d(vqc.class);
        this.g = du0.a.incrementAndGet();
        grd grdVarA = hrd.a(e());
        this.h = grdVarA;
        this.i = new t0c(grdVarA);
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.i;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        if (z14Var.a == this.g) {
            t97 t97Var = this.e;
            sqc sqcVar = (sqc) t97Var.getValue();
            boolean z = this.c;
            PmsKey pmsKey = this.b;
            boolean zM = sqcVar.m(pmsKey, z);
            sqc sqcVar2 = (sqc) t97Var.getValue();
            sqcVar2.getClass();
            sqcVar2.i(pmsKey.name(), !zM);
            this.h.m(null, e());
        }
    }

    public final List e() {
        sqc sqcVar = (sqc) this.e.getValue();
        PmsKey pmsKey = this.b;
        boolean z = this.c;
        y14 y14Var = new y14(sqcVar.m(pmsKey, z));
        vqc vqcVar = (vqc) this.f.getValue();
        lge lgeVar = new lge(us8.k("Server: ", vqcVar.g.getBoolean(pmsKey.name(), z)));
        return Collections.singletonList(new z14(this.g, this.a, this.d, lgeVar, y14Var));
    }

    public fzc(PmsKey pmsKey) {
        this(new lge(pmsKey.name()), pmsKey, false, 0);
    }

    public fzc(String str, PmsKey pmsKey, boolean z) {
        this(new lge(str), pmsKey, z, 0);
    }
}
