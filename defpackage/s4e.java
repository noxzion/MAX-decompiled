package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class s4e implements r4e {
    public final r4e a;
    public final Executor b;
    public final rf3 c;

    public s4e(k5f k5fVar) {
        r4e r4eVar = k5fVar.e;
        Objects.requireNonNull(r4eVar);
        this.a = r4eVar;
        this.b = k5fVar.d;
        this.c = k5fVar.f;
    }

    @Override // defpackage.r4e
    public final void a(y4e y4eVar) {
        this.b.execute(new sbc(this, 24, y4eVar));
    }

    @Override // defpackage.r4e
    public final ch7 b(int i, int i2) {
        return new as6(1, new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // defpackage.r4e
    public final void c(q4e q4eVar) {
        this.b.execute(new sbc(this, 25, q4eVar));
    }

    @Override // defpackage.r4e
    public final void release() {
    }
}
