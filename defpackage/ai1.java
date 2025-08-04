package defpackage;

/* loaded from: classes.dex */
public final class ai1 {
    public static final ai1 g = new ai1(false, false, null, false, false, false);
    public final boolean a;
    public final boolean b;
    public final le1 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public ai1(boolean z, boolean z2, le1 le1Var, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = le1Var;
        this.d = z3;
        this.e = z4;
        this.f = z5;
    }

    public final boolean a() {
        return this.a && this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai1)) {
            return false;
        }
        ai1 ai1Var = (ai1) obj;
        return this.a == ai1Var.a && this.b == ai1Var.b && hhd.f(this.c, ai1Var.c) && this.d == ai1Var.d && this.e == ai1Var.e && this.f == ai1Var.f;
    }

    public final int hashCode() {
        int iF = th2.f(Boolean.hashCode(this.a) * 31, 31, this.b);
        le1 le1Var = this.c;
        return Boolean.hashCode(this.f) + th2.f(th2.f((iF + (le1Var == null ? 0 : le1Var.hashCode())) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallScreenSharingState(isMe=");
        sb.append(this.a);
        sb.append(", isSharingStateEnabled=");
        sb.append(this.b);
        sb.append(", sharedScreenOpponentId=");
        sb.append(this.c);
        sb.append(", isAdminDisableScreenSharing=");
        sb.append(this.d);
        sb.append(", isMeAudioSharingEnabled=");
        sb.append(this.e);
        sb.append(", isMeAdmin=");
        return hr1.j(sb, this.f, ")");
    }
}
