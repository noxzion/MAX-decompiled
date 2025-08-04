package defpackage;

/* loaded from: classes.dex */
public final class ya implements kb {
    public final boolean a;
    public final boolean b;

    public ya(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya)) {
            return false;
        }
        ya yaVar = (ya) obj;
        return this.a == yaVar.a && this.b == yaVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisableAllCameraInCall(isSuccess=");
        sb.append(this.a);
        sb.append(", isEnabled=");
        return hr1.j(sb, this.b, ")");
    }
}
