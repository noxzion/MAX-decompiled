package defpackage;

/* loaded from: classes2.dex */
public final class n1f {
    public final o1f a;
    public final m1f b;

    public n1f(o1f o1fVar, m1f m1fVar) {
        this.a = o1fVar;
        this.b = m1fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1f)) {
            return false;
        }
        n1f n1fVar = (n1f) obj;
        return hhd.f(this.a, n1fVar.a) && hhd.f(this.b, n1fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "VfxColors(emptyBlock=" + this.a + ", buttonIconOverlayPlain=" + this.b + ")";
    }
}
