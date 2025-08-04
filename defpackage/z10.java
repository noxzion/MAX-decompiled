package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class z10 extends oy {
    public final jc5 c;
    public final tt0 d;
    public vw e;
    public volatile long f;

    public z10(o10 o10Var, jc5 jc5Var, tt0 tt0Var) {
        super(o10Var);
        this.c = jc5Var;
        this.d = tt0Var;
    }

    @Override // defpackage.oy
    public final void a() {
        this.f = 0L;
        b(this.e, new Exception("cancelled"));
        try {
            this.d.f(this);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.oy
    public final ms9 d() {
        ms9 ms9VarD = super.d();
        if (ms9VarD != null) {
            return ms9VarD;
        }
        vw vwVar = this.e;
        if (vwVar != null) {
            return vwVar;
        }
        this.e = new vw();
        this.d.d(this);
        tde tdeVar = new tde();
        o10 o10Var = this.a;
        tdeVar.b = o10Var.q;
        l00 l00Var = o10Var.e;
        tdeVar.d = l00Var.a;
        tdeVar.g = l00Var.b;
        tdeVar.h = true;
        ude udeVar = new ude(tdeVar);
        this.f = udeVar.o;
        this.c.a(udeVar);
        return this.e;
    }

    @a1e
    public void onEvent(dk4 dk4Var) {
        if (this.f == dk4Var.a) {
            b(this.e, new Exception("DownloadErrorEvent"));
            try {
                this.d.f(this);
            } catch (Throwable unused) {
            }
        }
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        if (this.f == bk4Var.a) {
            this.e.c(new File(bk4Var.c));
            this.e.b();
            try {
                this.d.f(this);
            } catch (Throwable unused) {
            }
        }
    }
}
