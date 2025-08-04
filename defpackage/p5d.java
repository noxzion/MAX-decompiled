package defpackage;

/* loaded from: classes2.dex */
public final class p5d implements r5d {
    public final r3d a;

    public p5d(r3d r3dVar) {
        this.a = r3dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p5d) && hhd.f(this.a, ((p5d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SessionsClose(event=" + this.a + ")";
    }
}
