package defpackage;

/* loaded from: classes.dex */
public final class eb implements kb {
    public final boolean a;
    public final boolean b;

    public eb(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb)) {
            return false;
        }
        eb ebVar = (eb) obj;
        return this.a == ebVar.a && this.b == ebVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisableAllScreenSharingInCall(isSuccess=");
        sb.append(this.a);
        sb.append(", isEnabled=");
        return hr1.j(sb, this.b, ")");
    }
}
