package defpackage;

/* loaded from: classes2.dex */
public final class qt8 {
    public final long a;
    public final boolean b;

    public qt8(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt8)) {
            return false;
        }
        qt8 qt8Var = (qt8) obj;
        return this.a == qt8Var.a && this.b == qt8Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InputEditData(messageId=");
        sb.append(this.a);
        sb.append(", shouldInsertOriginalText=");
        return hr1.j(sb, this.b, ")");
    }
}
