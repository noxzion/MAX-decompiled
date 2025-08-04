package defpackage;

/* loaded from: classes.dex */
public final class zfc {
    public final int a;
    public final int b;

    public zfc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfc)) {
            return false;
        }
        zfc zfcVar = (zfc) obj;
        return this.a == zfcVar.a && this.b == zfcVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IconSize(width=");
        sb.append(this.a);
        sb.append(", height=");
        return wn6.j(sb, this.b, ")");
    }
}
