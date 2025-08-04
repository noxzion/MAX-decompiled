package defpackage;

/* loaded from: classes.dex */
public final class bga {
    public final mc0 a;
    public final String b;
    public final le1 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final hze g;
    public final ize h;
    public final boolean i;
    public final CharSequence j;

    public bga(mc0 mc0Var, String str, le1 le1Var, boolean z, boolean z2, boolean z3, hze hzeVar, ize izeVar, boolean z4, CharSequence charSequence) {
        this.a = mc0Var;
        this.b = str;
        this.c = le1Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = hzeVar;
        this.h = izeVar;
        this.i = z4;
        this.j = charSequence;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bga)) {
            return false;
        }
        bga bgaVar = (bga) obj;
        return hhd.f(this.a, bgaVar.a) && hhd.f(this.b, bgaVar.b) && hhd.f(this.c, bgaVar.c) && this.d == bgaVar.d && this.e == bgaVar.e && this.f == bgaVar.f && hhd.f(this.g, bgaVar.g) && this.h == bgaVar.h && this.i == bgaVar.i && hhd.f(this.j, bgaVar.j);
    }

    public final int hashCode() {
        mc0 mc0Var = this.a;
        int iHashCode = (mc0Var == null ? 0 : mc0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        le1 le1Var = this.c;
        int iF = th2.f(th2.f(th2.f((iHashCode2 + (le1Var == null ? 0 : le1Var.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f);
        hze hzeVar = this.g;
        int iF2 = th2.f((this.h.hashCode() + ((iF + (hzeVar == null ? 0 : hzeVar.hashCode())) * 31)) * 31, 31, this.i);
        CharSequence charSequence = this.j;
        return iF2 + (charSequence != null ? charSequence.hashCode() : 0);
    }

    public final String toString() {
        return "OpponentPipState(avatar=" + this.a + ", name=" + this.b + ", id=" + this.c + ", isTalking=" + this.d + ", isMicrophoneEnabled=" + this.e + ", isConnecting=" + this.f + ", videoState=" + this.g + ", action=" + this.h + ", isMe=" + this.i + ", userNameWithState=" + ((Object) this.j) + ")";
    }
}
