package defpackage;

import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class lh0 implements o96 {
    public final bq0 a;
    public m96 b = new cqc();
    public n96 c = new g02(7);
    public l96 d = new pv0(25);
    public Executor e = lh4.a;
    public int f = -1;
    public int g = -1;

    public lh0(boolean z) {
        this.a = new bq0(z, 1);
    }

    @Override // defpackage.o96
    public final void a(h96 h96Var, p96 p96Var, long j) {
        try {
            int i = this.f;
            int i2 = p96Var.c;
            bq0 bq0Var = this.a;
            int i3 = p96Var.d;
            if (i != i2 || this.g != i3 || !((w27) bq0Var.g()).hasNext()) {
                int i4 = p96Var.c;
                this.f = i4;
                this.g = i3;
                gjd gjdVarH = x87.h(((na4) this).i, i4, i3);
                bq0Var.e(h96Var, gjdVarH.a, gjdVarH.b);
            }
            p96 p96VarH = bq0Var.h();
            gt0.t(p96VarH.b, p96VarH.c, p96VarH.d);
            na4 na4Var = (na4) this;
            if (!na4Var.u || !na4Var.t) {
                gt0.j();
            }
            d(p96Var.a, j);
            this.b.k(p96Var);
            this.c.s(p96VarH, j);
        } catch (VideoFrameProcessingException | GlUtil$GlException e) {
            this.e.execute(new c(this, 12, e));
        }
    }

    @Override // defpackage.o96
    public final void b(p96 p96Var) {
        bq0 bq0Var = this.a;
        if (((ArrayDeque) bq0Var.e).contains(p96Var)) {
            ArrayDeque arrayDeque = (ArrayDeque) bq0Var.e;
            oyb.k(arrayDeque.contains(p96Var));
            arrayDeque.remove(p96Var);
            ((ArrayDeque) bq0Var.d).add(p96Var);
            this.b.i();
        }
    }

    @Override // defpackage.o96
    public final void c() {
        this.c.m();
    }

    public abstract void d(int i, long j);

    @Override // defpackage.o96
    public final void e(Executor executor, kc4 kc4Var) {
        this.e = executor;
        this.d = kc4Var;
    }

    @Override // defpackage.o96
    public final void f(w4g w4gVar) {
        this.c = w4gVar;
    }

    @Override // defpackage.o96
    public final void flush() {
        bq0 bq0Var = this.a;
        ArrayDeque arrayDeque = (ArrayDeque) bq0Var.d;
        ArrayDeque arrayDeque2 = (ArrayDeque) bq0Var.e;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.p();
        for (int i = 0; i < bq0Var.b; i++) {
            this.b.i();
        }
    }

    @Override // defpackage.o96
    public final void g(m96 m96Var) {
        this.b = m96Var;
        for (int i = 0; i < this.a.f(); i++) {
            m96Var.i();
        }
    }
}
