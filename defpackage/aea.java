package defpackage;

/* loaded from: classes2.dex */
public final class aea implements dea {
    public final jea a;
    public final jea b;

    public aea(jea jeaVar, jea jeaVar2) {
        this.a = jeaVar;
        this.b = jeaVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aea)) {
            return false;
        }
        aea aeaVar = (aea) obj;
        return hhd.f(this.a, aeaVar.a) && hhd.f(this.b, aeaVar.b);
    }

    public final int hashCode() {
        jea jeaVar = this.a;
        int iHashCode = (jeaVar == null ? 0 : jeaVar.hashCode()) * 31;
        jea jeaVar2 = this.b;
        return iHashCode + (jeaVar2 != null ? jeaVar2.hashCode() : 0);
    }

    public final String toString() {
        return "IconButtons(secondaryButton=" + this.a + ", primaryButton=" + this.b + ")";
    }
}
