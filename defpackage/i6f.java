package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class i6f implements j6f {
    public final j6f a;
    public final Handler b;

    public i6f(r6f r6fVar) {
        this.a = r6fVar;
        Looper looperMyLooper = Looper.myLooper();
        this.b = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
    }

    @Override // defpackage.j6f
    public final void c() {
        this.b.post(new pfe(11, this.a));
    }

    public final boolean equals(Object obj) {
        return this.a.equals(obj);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
