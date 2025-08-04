package defpackage;

/* loaded from: classes2.dex */
public final class q5d implements r5d {
    public final t3d a;

    public q5d(t3d t3dVar) {
        this.a = t3dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q5d) && hhd.f(this.a, ((q5d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SessionsInfo(event=" + this.a + ")";
    }
}
