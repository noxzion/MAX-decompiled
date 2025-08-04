package defpackage;

/* loaded from: classes2.dex */
public final class hcb extends mcb {
    public final CharSequence a;
    public final mge b;

    public hcb(CharSequence charSequence, hge hgeVar) {
        this.a = charSequence;
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hcb)) {
            return false;
        }
        hcb hcbVar = (hcb) obj;
        return hhd.f(this.a, hcbVar.a) && hhd.f(this.b, hcbVar.b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 65536;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        return iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode());
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 65536;
    }

    public final String toString() {
        return "ContactDescription(text=" + ((Object) this.a) + ", title=" + this.b + ")";
    }
}
