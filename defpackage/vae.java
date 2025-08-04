package defpackage;

/* loaded from: classes2.dex */
public final class vae extends uae {
    public final String Y;
    public final String Z;

    public vae(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.Y = str4;
        this.Z = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vae) || !super.equals(obj)) {
            return false;
        }
        vae vaeVar = (vae) obj;
        return hhd.f(this.Y, vaeVar.Y) && hhd.f(this.Z, vaeVar.Z);
    }

    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.Y;
        int iHashCode2 = iHashCode + (str != null ? str.hashCode() : 0);
        String str2 = this.Z;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.uae, defpackage.eae
    public final String toString() {
        StringBuilder sbN = me4.n(vae.class.getSimpleName(), "{error='");
        sbN.append(this.b);
        sbN.append("', message='");
        sbN.append(this.c);
        sbN.append("', title='");
        sbN.append(this.Y);
        sbN.append("', description='");
        sbN.append(this.Z);
        sbN.append("', localizedMessage='");
        return wn6.l(sbN, this.o, "'}");
    }
}
