package defpackage;

import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
public final class r1f extends oy {
    public final pk c;
    public final f03 d;
    public final jc5 e;
    public final tt0 f;
    public vw g;
    public long h;
    public long i;

    public r1f(o10 o10Var, pk pkVar, f03 f03Var, jc5 jc5Var, tt0 tt0Var) {
        super(o10Var);
        this.c = pkVar;
        this.d = f03Var;
        this.e = jc5Var;
        this.f = tt0Var;
    }

    @Override // defpackage.oy
    public final void a() {
        this.h = 0L;
        this.i = 0L;
        b(this.g, new Throwable("cancelled"));
        e();
    }

    @Override // defpackage.oy
    public final void c(vw vwVar, File file) {
        super.c(vwVar, file);
        e();
    }

    @Override // defpackage.oy
    public final ms9 d() {
        ms9 ms9VarD = super.d();
        if (ms9VarD != null) {
            return ms9VarD;
        }
        vw vwVar = this.g;
        if (vwVar != null) {
            return vwVar;
        }
        this.g = new vw();
        this.f.d(this);
        o10 o10Var = this.a;
        n10 n10Var = o10Var.d;
        this.h = ((gy9) this.c).M(false, n10Var.a, 0L, 0L, 0L, o10Var.q, false, true, n10Var.m);
        return this.g;
    }

    public final void e() {
        try {
            this.f.f(this);
        } catch (Exception unused) {
        }
    }

    @a1e
    public void onEvent(h7f h7fVar) {
        if (this.h == h7fVar.a) {
            Map map = h7fVar.b;
            if (map == null) {
                b(this.g, new Exception("uris empty"));
                e();
                return;
            }
            if (am7.m(map) == null) {
                b(this.g, new Exception("download url not found"));
                e();
                return;
            }
            String strM = am7.m(map);
            if (r1g.p(strM)) {
                b(this.g, new Exception("download url not found"));
                e();
                return;
            }
            this.i = ((lqc) this.d).n();
            tde tdeVar = new tde();
            tdeVar.b = this.a.q;
            tdeVar.c = h7fVar.c;
            tdeVar.g = strM;
            tdeVar.h = true;
            tdeVar.n = true;
            this.e.a(new ude(tdeVar));
        }
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        if (this.h == jh0Var.a) {
            b(this.g, new Exception(jh0Var.b.b));
            e();
        }
    }

    @a1e
    public void onEvent(dk4 dk4Var) {
        if (this.i == dk4Var.a) {
            b(this.g, new Exception("DownloadErrorEvent"));
            e();
        }
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        if (this.i == bk4Var.a) {
            c(this.g, new File(bk4Var.c));
        }
    }
}
