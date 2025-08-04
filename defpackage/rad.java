package defpackage;

/* loaded from: classes2.dex */
public final class rad implements rz {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final tp6 f;
    public final long g;

    public rad(long j, String str, String str2, String str3, String str4, tp6 tp6Var, long j2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = tp6Var;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rad)) {
            return false;
        }
        rad radVar = (rad) obj;
        return this.a == radVar.a && hhd.f(this.b, radVar.b) && hhd.f(this.c, radVar.c) && hhd.f(this.d, radVar.d) && hhd.f(this.e, radVar.e) && hhd.f(this.f, radVar.f) && this.g == radVar.g;
    }

    public final int hashCode() {
        int iD = me4.d(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        tp6 tp6Var = this.f;
        return Long.hashCode(this.g) + ((iHashCode3 + (tp6Var != null ? tp6Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareAttachModel(shareId=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", host=");
        sb.append(this.c);
        sb.append(", title=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", previewConfig=");
        sb.append(this.f);
        sb.append(", messageId=");
        return wn6.k(sb, this.g, ")");
    }
}
