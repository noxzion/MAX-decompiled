package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class l5b {
    public final long a;
    public final boolean b;
    public final List c;
    public final String d;
    public final CharSequence e;
    public final CharSequence f;
    public final mge g;
    public final mge h;
    public final boolean i;
    public final boolean j;

    public l5b(long j, boolean z, List list, String str, CharSequence charSequence, CharSequence charSequence2, mge mgeVar, mge mgeVar2, boolean z2, boolean z3) {
        this.a = j;
        this.b = z;
        this.c = list;
        this.d = str;
        this.e = charSequence;
        this.f = charSequence2;
        this.g = mgeVar;
        this.h = mgeVar2;
        this.i = z2;
        this.j = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5b)) {
            return false;
        }
        l5b l5bVar = (l5b) obj;
        return this.a == l5bVar.a && this.b == l5bVar.b && hhd.f(this.c, l5bVar.c) && hhd.f(this.d, l5bVar.d) && hhd.f(this.e, l5bVar.e) && hhd.f(this.f, l5bVar.f) && hhd.f(this.g, l5bVar.g) && hhd.f(this.h, l5bVar.h) && this.i == l5bVar.i && this.j == l5bVar.j;
    }

    public final int hashCode() {
        int iF = th2.f(Long.hashCode(this.a) * 31, 31, this.b);
        List list = this.c;
        int iHashCode = (iF + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.e;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.f;
        int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        mge mgeVar = this.g;
        int iHashCode5 = (iHashCode4 + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        mge mgeVar2 = this.h;
        return Boolean.hashCode(this.j) + th2.f((iHashCode5 + (mgeVar2 != null ? mgeVar2.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileAppBarState(idForAvatar=");
        sb.append(this.a);
        sb.append(", editEnabled=");
        sb.append(this.b);
        sb.append(", avatarUrls=");
        sb.append(this.c);
        sb.append(", lowResAvatarUrl=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append((Object) this.e);
        sb.append(", abbreviation=");
        sb.append((Object) this.f);
        sb.append(", subtitle=");
        sb.append(this.g);
        sb.append(", link=");
        sb.append(this.h);
        sb.append(", isBlocked=");
        sb.append(this.i);
        sb.append(", isVerified=");
        return hr1.j(sb, this.j, ")");
    }
}
