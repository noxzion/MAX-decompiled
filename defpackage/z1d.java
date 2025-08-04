package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class z1d implements a2d {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final a2d b;

    public z1d(a2d a2dVar) {
        this.b = a2dVar;
    }

    @Override // defpackage.a2d
    public final void a(c2d c2dVar) {
        if (this.a.get()) {
            return;
        }
        this.b.a(c2dVar);
    }

    public final void b() {
        this.a.set(true);
    }
}
