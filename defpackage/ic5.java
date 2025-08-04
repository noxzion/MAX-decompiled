package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class ic5 extends oy {
    public final pk c;
    public final jc5 d;
    public final tt0 e;
    public vw f;
    public long g;
    public long h;

    public ic5(o10 o10Var, pk pkVar, jc5 jc5Var, tt0 tt0Var) {
        super(o10Var);
        this.c = pkVar;
        this.d = jc5Var;
        this.e = tt0Var;
    }

    @Override // defpackage.oy
    public final void a() {
        this.g = 0L;
        this.h = 0L;
        b(this.f, new Exception("cancelled"));
        try {
            this.e.f(this);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.oy
    public final void c(vw vwVar, File file) {
        super.c(vwVar, file);
        try {
            this.e.f(this);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.oy
    public final ms9 d() {
        ms9 ms9VarD = super.d();
        if (ms9VarD != null) {
            return ms9VarD;
        }
        vw vwVar = this.f;
        if (vwVar != null) {
            return vwVar;
        }
        this.f = new vw();
        this.e.d(this);
        o10 o10Var = this.a;
        v00 v00Var = o10Var.j;
        this.g = ((gy9) this.c).x(v00Var.c, o10Var.q, v00Var.a, 0L);
        return this.f;
    }

    @a1e
    public void onEvent(rd5 rd5Var) {
        if (this.g == rd5Var.a) {
            tde tdeVar = new tde();
            o10 o10Var = this.a;
            tdeVar.b = o10Var.q;
            v00 v00Var = o10Var.j;
            tdeVar.j = v00Var.a;
            tdeVar.k = v00Var.c;
            tdeVar.g = rd5Var.b;
            tdeVar.h = true;
            ude udeVar = new ude(tdeVar);
            this.h = udeVar.o;
            this.d.a(udeVar);
        }
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        if (this.g == jh0Var.a) {
            b(this.f, new Exception(jh0Var.b.b));
            try {
                this.e.f(this);
            } catch (Throwable unused) {
            }
        }
    }

    @a1e
    public void onEvent(dk4 dk4Var) {
        if (this.h == dk4Var.a) {
            b(this.f, new Exception("DownloadErrorEvent"));
            try {
                this.e.f(this);
            } catch (Throwable unused) {
            }
        }
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        if (this.h == bk4Var.a) {
            c(this.f, new File(bk4Var.c));
        }
    }
}
