package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class b36 implements Callable, q3e, j26 {
    public final Object a;

    public b36(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        return this.a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a;
    }

    @Override // defpackage.q3e
    public final Object get() {
        return this.a;
    }
}
