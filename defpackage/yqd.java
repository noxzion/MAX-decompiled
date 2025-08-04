package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final class yqd {
    public final f6c a;
    public int b = -1;
    public int c = 0;
    public final View.OnAttachStateChangeListener d;

    public yqd(f6c f6cVar, e7c e7cVar) {
        this.a = f6cVar;
        this.d = e7cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqd)) {
            return false;
        }
        yqd yqdVar = (yqd) obj;
        return hhd.f(this.a, yqdVar.a) && this.b == yqdVar.b && this.c == yqdVar.c && hhd.f(this.d, yqdVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + c3d.d(this.c, c3d.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "State(adapter=" + this.a + ", firstVisible=" + this.b + ", offset=" + this.c + ", listener=" + this.d + ")";
    }
}
