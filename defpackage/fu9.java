package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class fu9 extends tj0 {
    public boolean X;
    public boolean Y;
    public final bw9 a;
    public final Iterator b;
    public volatile boolean c;
    public boolean o;

    public fu9(bw9 bw9Var, Iterator it) {
        this.a = bw9Var;
        this.b = it;
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.X = true;
    }

    @Override // defpackage.xi4
    public final void f() {
        this.c = true;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.c;
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.X;
    }

    @Override // defpackage.xgd
    public final Object poll() {
        if (this.X) {
            return null;
        }
        boolean z = this.Y;
        Iterator it = this.b;
        if (!z) {
            this.Y = true;
        } else if (!it.hasNext()) {
            this.X = true;
            return null;
        }
        Object next = it.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        return next;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        this.o = true;
        return 1;
    }
}
