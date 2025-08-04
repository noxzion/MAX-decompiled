package defpackage;

/* loaded from: classes2.dex */
public final class nyf {
    public final int a;
    public final boolean b;

    public nyf(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nyf)) {
            return false;
        }
        nyf nyfVar = (nyf) obj;
        return this.a == nyfVar.a && this.b == nyfVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (hr1.t(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkParameters(condition=");
        sb.append(wn6.s(this.a));
        sb.append(", preferHardwareVPX=");
        return hr1.j(sb, this.b, ")");
    }
}
