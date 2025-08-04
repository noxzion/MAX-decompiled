package defpackage;

/* loaded from: classes.dex */
public final class q91 extends r91 {
    public final hze a;

    public q91(hze hzeVar) {
        this.a = hzeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q91) && hhd.f(this.a, ((q91) obj).a);
    }

    public final int hashCode() {
        hze hzeVar = this.a;
        if (hzeVar == null) {
            return 0;
        }
        return hzeVar.hashCode();
    }

    public final String toString() {
        return "VideoState(participant=" + this.a + ")";
    }
}
