package defpackage;

/* loaded from: classes2.dex */
public final class yde {
    public final una a;
    public final int b;

    public yde(una unaVar, int i) {
        this.a = unaVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yde)) {
            return false;
        }
        yde ydeVar = (yde) obj;
        return this.a == ydeVar.a && this.b == ydeVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskCountByType(type=");
        sb.append(this.a);
        sb.append(", count=");
        return wn6.j(sb, this.b, ")");
    }
}
