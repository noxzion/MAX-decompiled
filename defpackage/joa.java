package defpackage;

/* loaded from: classes2.dex */
public final class joa {
    public final long a;
    public final long b;
    public final int c;
    public final String d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;

    public joa(long j, long j2, int i, String str, long j3, String str2, String str3, String str4, String str5, int i2) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = str;
        this.e = j3;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof joa)) {
            return false;
        }
        joa joaVar = (joa) obj;
        return this.a == joaVar.a && this.b == joaVar.b && this.c == joaVar.c && hhd.f(this.d, joaVar.d) && this.e == joaVar.e && hhd.f(this.f, joaVar.f) && hhd.f(this.g, joaVar.g) && hhd.f(this.h, joaVar.h) && hhd.f(this.i, joaVar.i) && this.j == joaVar.j;
    }

    public final int hashCode() {
        int iM = sxe.m(me4.d(c3d.d(this.c, sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e);
        String str = this.f;
        int iD = me4.d((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        String str2 = this.h;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        return hr1.t(this.j) + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PhoneEntity(id=" + this.a + ", phonebookId=" + this.b + ", contactId=" + this.c + ", phone=" + this.d + ", serverPhone=" + this.e + ", email=" + this.f + ", firstName=" + this.g + ", lastName=" + this.h + ", avatarPath=" + this.i + ", type=" + us8.r(this.j) + ")";
    }
}
