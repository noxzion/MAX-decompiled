package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class nye {
    public final c2d a;
    public final pye b;
    public final va0 c;
    public final List d;
    public boolean e = false;
    public boolean f = false;

    public nye(c2d c2dVar, pye pyeVar, va0 va0Var, List list) {
        this.a = c2dVar;
        this.b = pyeVar;
        this.c = va0Var;
        this.d = list;
    }

    public final String toString() {
        return "UseCaseAttachInfo{mSessionConfig=" + this.a + ", mUseCaseConfig=" + this.b + ", mStreamSpec=" + this.c + ", mCaptureTypes=" + this.d + ", mAttached=" + this.e + ", mActive=" + this.f + '}';
    }
}
