package defpackage;

/* loaded from: classes.dex */
public final class bue {
    public final CharSequence a;
    public final CharSequence b;
    public final y11 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public bue(CharSequence charSequence, String str, y11 y11Var, boolean z, boolean z2, boolean z3) {
        this.a = charSequence;
        this.b = str;
        this.c = y11Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bue)) {
            return false;
        }
        bue bueVar = (bue) obj;
        return hhd.f(this.a, bueVar.a) && hhd.f(this.b, bueVar.b) && hhd.f(this.c, bueVar.c) && this.d == bueVar.d && this.e == bueVar.e && this.f == bueVar.f;
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.b;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        y11 y11Var = this.c;
        return Boolean.hashCode(this.f) + th2.f(th2.f((iHashCode2 + (y11Var != null ? y11Var.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "UnavailableCallState(callDescription=" + ((Object) this.a) + ", callStateStatus=" + ((Object) this.b) + ", chatInfo=" + this.c + ", isCallBackAvailable=" + this.d + ", isVideoCall=" + this.e + ", isPrivacyReason=" + this.f + ")";
    }
}
