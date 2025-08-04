package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class wu9 extends AtomicInteger implements xi4 {
    public final zu9 a;
    public final bw9 b;
    public Serializable c;
    public volatile boolean o;

    public wu9(zu9 zu9Var, bw9 bw9Var) {
        this.a = zu9Var;
        this.b = bw9Var;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.a.a(this);
        this.c = null;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o;
    }
}
