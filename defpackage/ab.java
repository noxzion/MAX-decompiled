package defpackage;

/* loaded from: classes.dex */
public final class ab implements kb {
    public final boolean a;
    public final boolean b;

    public ab(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        return this.a == abVar.a && this.b == abVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisableAllMicInCall(isSuccess=");
        sb.append(this.a);
        sb.append(", isEnabled=");
        return hr1.j(sb, this.b, ")");
    }
}
