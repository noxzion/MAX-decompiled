package defpackage;

/* loaded from: classes.dex */
public final class ws7 {
    public final mc0 a;
    public final CharSequence b;
    public final le1 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final hze h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final CharSequence l;
    public final String m;

    public ws7(mc0 mc0Var, CharSequence charSequence, le1 le1Var, boolean z, boolean z2, boolean z3, boolean z4, hze hzeVar, boolean z5, boolean z6, int i, CharSequence charSequence2, String str) {
        this.a = mc0Var;
        this.b = charSequence;
        this.c = le1Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = hzeVar;
        this.i = z5;
        this.j = z6;
        this.k = i;
        this.l = charSequence2;
        this.m = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws7)) {
            return false;
        }
        ws7 ws7Var = (ws7) obj;
        return hhd.f(this.a, ws7Var.a) && hhd.f(this.b, ws7Var.b) && hhd.f(this.c, ws7Var.c) && this.d == ws7Var.d && this.e == ws7Var.e && this.f == ws7Var.f && this.g == ws7Var.g && hhd.f(this.h, ws7Var.h) && this.i == ws7Var.i && this.j == ws7Var.j && this.k == ws7Var.k && hhd.f(this.l, ws7Var.l) && hhd.f(this.m, ws7Var.m);
    }

    public final int hashCode() {
        mc0 mc0Var = this.a;
        int iHashCode = (mc0Var == null ? 0 : mc0Var.hashCode()) * 31;
        CharSequence charSequence = this.b;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        le1 le1Var = this.c;
        int iF = th2.f(th2.f(th2.f(th2.f((iHashCode2 + (le1Var == null ? 0 : le1Var.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        hze hzeVar = this.h;
        int iH = us8.h(this.k, th2.f(th2.f((iF + (hzeVar == null ? 0 : hzeVar.hashCode())) * 31, 31, this.i), 31, this.j), 31);
        CharSequence charSequence2 = this.l;
        int iHashCode3 = (iH + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str = this.m;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MainSpeakerState(avatar=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append((Object) this.b);
        sb.append(", id=");
        sb.append(this.c);
        sb.append(", isTalking=");
        sb.append(this.d);
        sb.append(", isConnectedOnce=");
        sb.append(this.e);
        sb.append(", isUserConnectionOnce=");
        sb.append(this.f);
        sb.append(", isConnecting=");
        sb.append(this.g);
        sb.append(", videoState=");
        sb.append(this.h);
        sb.append(", isMe=");
        sb.append(this.i);
        sb.append(", isRaiseHand=");
        sb.append(this.j);
        sb.append(", talkingState=");
        sb.append(c3d.p(this.k));
        sb.append(", label=");
        sb.append((Object) this.l);
        sb.append(", userNameAccessibility=");
        return wn6.l(sb, this.m, ")");
    }
}
