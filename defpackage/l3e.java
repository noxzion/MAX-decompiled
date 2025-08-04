package defpackage;

/* loaded from: classes2.dex */
public final class l3e {
    public final e2e a;
    public final boolean b;

    public l3e(e2e e2eVar, boolean z) {
        this.a = e2eVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3e)) {
            return false;
        }
        l3e l3eVar = (l3e) obj;
        return hhd.f(this.a, l3eVar.a) && this.b == l3eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Item(suggest=" + this.a + ", fromContacts=" + this.b + ")";
    }
}
