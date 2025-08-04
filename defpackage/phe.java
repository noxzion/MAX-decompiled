package defpackage;

/* loaded from: classes2.dex */
public final class phe {
    public final p6e a;

    public phe(p6e p6eVar) {
        this.a = p6eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof phe) && hhd.f(this.a, ((phe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SvgPattern(svgPattern=" + this.a + ")";
    }
}
