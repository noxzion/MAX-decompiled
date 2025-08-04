package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class zib extends AtomicBoolean implements xi4 {
    public final bw9 a;
    public final ajb b;

    public zib(bw9 bw9Var, ajb ajbVar) {
        this.a = bw9Var;
        this.b = ajbVar;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (compareAndSet(false, true)) {
            this.b.z(this);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get();
    }
}
