package defpackage;

/* loaded from: classes2.dex */
public final class sme {
    public final int a;
    public final int b;

    public sme(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sme)) {
            return false;
        }
        sme smeVar = (sme) obj;
        return this.a == smeVar.a && this.b == smeVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TopbarStrokeColors(separatorDefaultPrimary=");
        sb.append(this.a);
        sb.append(", separatorDefaultSecondary=");
        return wn6.j(sb, this.b, ")");
    }
}
