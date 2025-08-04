package defpackage;

/* loaded from: classes.dex */
public final class cze implements vl1 {
    public final long a;
    public final String b;
    public final CharSequence c;
    public final boolean d;
    public final String e;

    public cze(long j, String str, CharSequence charSequence, boolean z, String str2) {
        this.a = j;
        this.b = str;
        this.c = charSequence;
        this.d = z;
        this.e = str2;
    }

    @Override // defpackage.vl1
    public final boolean c() {
        return this.d;
    }

    @Override // defpackage.vl1
    public final long d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cze)) {
            return false;
        }
        cze czeVar = (cze) obj;
        return this.a == czeVar.a && hhd.f(this.b, czeVar.b) && hhd.f(this.c, czeVar.c) && this.d == czeVar.d && hhd.f(this.e, czeVar.e);
    }

    @Override // defpackage.vl1
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        int iF = th2.f(me4.f(this.c, me4.d(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        String str = this.e;
        return iF + (str == null ? 0 : str.hashCode());
    }

    @Override // defpackage.vl1
    public final CharSequence j() {
        return this.c;
    }

    @Override // defpackage.vl1
    public final String q() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserInfo(serverId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", abbreviation=");
        sb.append((Object) this.c);
        sb.append(", isUnknown=");
        sb.append(this.d);
        sb.append(", avatar=");
        return wn6.l(sb, this.e, ")");
    }
}
