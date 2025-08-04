package defpackage;

/* loaded from: classes2.dex */
public final class fa implements pg7 {
    public final CharSequence X;
    public final boolean Y;
    public final long Z;
    public final long a;
    public final CharSequence b;
    public final mge c;
    public final String o;

    public fa(long j, String str, mge mgeVar, String str2, CharSequence charSequence, boolean z) {
        this.a = j;
        this.b = str;
        this.c = mgeVar;
        this.o = str2;
        this.X = charSequence;
        this.Y = z;
        this.Z = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa)) {
            return false;
        }
        fa faVar = (fa) obj;
        return this.a == faVar.a && hhd.f(this.b, faVar.b) && hhd.f(this.c, faVar.c) && hhd.f(this.o, faVar.o) && hhd.f(this.X, faVar.X) && this.Y == faVar.Y;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.Z;
    }

    public final int hashCode() {
        int iF = me4.f(this.b, Long.hashCode(this.a) * 31, 31);
        mge mgeVar = this.c;
        return Boolean.hashCode(this.Y) + me4.f(this.X, me4.d((iF + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31, 31, this.o), 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 0;
    }

    public final String toString() {
        return "AdminFromContactsItem(id=" + this.a + ", name=" + ((Object) this.b) + ", subtitle=" + this.c + ", avatar=" + this.o + ", abbreviation=" + ((Object) this.X) + ", isVerified=" + this.Y + ")";
    }
}
