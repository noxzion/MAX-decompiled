package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class vhd implements a5f {
    public boolean A0;
    public boolean B0;
    public volatile boolean C0;
    public int D0;
    public final pv0 X;
    public final Executor Y;
    public final boolean Z;
    public final Context a;
    public final k4f b;
    public final z23 c;
    public final z4f o;
    public final long w0;
    public final u2b x0;
    public m4f y0;
    public p4e z0;

    public vhd(Context context, k4f k4fVar, z23 z23Var, z4f z4fVar, pv0 pv0Var, Executor executor, lk9 lk9Var, boolean z, u2b u2bVar, long j) {
        oyb.j("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", lk9.Z.equals(lk9Var));
        this.a = context;
        this.b = k4fVar;
        this.c = z23Var;
        this.o = z4fVar;
        this.X = pv0Var;
        this.Y = executor;
        this.Z = z;
        this.x0 = u2bVar;
        this.w0 = j;
        this.D0 = -1;
    }

    @Override // defpackage.a5f
    public final void a() {
    }

    public final m4f b(int i) {
        int i2 = this.D0;
        oyb.d(i2 != -1 && i2 == i);
        m4f m4fVar = this.y0;
        oyb.l(m4fVar);
        return m4fVar;
    }

    public final void c(int i) {
        if (this.y0 == null) {
            boolean z = this.B0;
        }
        oyb.k(this.D0 == -1);
        this.D0 = i;
        m4f m4fVarA = this.b.a(this.a, this.X, this.c, this.Z, new xw2(10, this));
        this.y0 = m4fVarA;
        p4e p4eVar = this.z0;
        if (p4eVar != null) {
            ((rc4) m4fVarA).e(p4eVar);
        }
    }

    @Override // defpackage.a5f
    public final boolean k() {
        return this.C0;
    }

    @Override // defpackage.a5f
    public final void l(p4e p4eVar) {
        this.z0 = p4eVar;
        m4f m4fVar = this.y0;
        if (m4fVar != null) {
            ((rc4) m4fVar).e(p4eVar);
        }
    }

    @Override // defpackage.a5f
    public final void release() {
        if (this.B0) {
            return;
        }
        m4f m4fVar = this.y0;
        if (m4fVar != null) {
            ((rc4) m4fVar).d();
            this.y0 = null;
        }
        this.B0 = true;
    }
}
