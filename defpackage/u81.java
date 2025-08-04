package defpackage;

/* loaded from: classes.dex */
public final class u81 {
    public final String a;
    public final ete b;
    public final ete c;
    public final boolean d;
    public final b65 e;
    public final y11 f;
    public final boolean g;
    public final qja h;
    public final ai1 i;
    public final yh1 j;
    public final String k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final le1 p;
    public final hy7 q;
    public final hy7 r;
    public final boolean s;
    public final boolean t;

    public u81(String str, ete eteVar, ete eteVar2, boolean z, b65 b65Var, y11 y11Var, boolean z2, qja qjaVar, ai1 ai1Var, yh1 yh1Var, String str2, boolean z3, boolean z4, boolean z5, boolean z6, le1 le1Var, hy7 hy7Var, hy7 hy7Var2, boolean z7, boolean z8) {
        this.a = str;
        this.b = eteVar;
        this.c = eteVar2;
        this.d = z;
        this.e = b65Var;
        this.f = y11Var;
        this.g = z2;
        this.h = qjaVar;
        this.i = ai1Var;
        this.j = yh1Var;
        this.k = str2;
        this.l = z3;
        this.m = z4;
        this.n = z5;
        this.o = z6;
        this.p = le1Var;
        this.q = hy7Var;
        this.r = hy7Var2;
        this.s = z7;
        this.t = z8;
    }

    public static u81 a(u81 u81Var, ete eteVar, b65 b65Var, y11 y11Var, boolean z, hy7 hy7Var, hy7 hy7Var2, boolean z2, int i) {
        le1 le1Var;
        hy7 hy7Var3;
        boolean z3;
        boolean z4;
        String str = u81Var.a;
        ete eteVar2 = u81Var.b;
        ete eteVar3 = (i & 4) != 0 ? u81Var.c : eteVar;
        boolean z5 = u81Var.d;
        b65 b65Var2 = (i & 16) != 0 ? u81Var.e : b65Var;
        y11 y11Var2 = (i & 32) != 0 ? u81Var.f : y11Var;
        boolean z6 = (i & 64) != 0 ? u81Var.g : z;
        qja qjaVar = u81Var.h;
        ai1 ai1Var = u81Var.i;
        yh1 yh1Var = u81Var.j;
        String str2 = u81Var.k;
        boolean z7 = u81Var.l;
        boolean z8 = u81Var.m;
        boolean z9 = u81Var.n;
        boolean z10 = u81Var.o;
        le1 le1Var2 = u81Var.p;
        if ((i & 65536) != 0) {
            le1Var = le1Var2;
            hy7Var3 = u81Var.q;
        } else {
            le1Var = le1Var2;
            hy7Var3 = hy7Var;
        }
        hy7 hy7Var4 = (i & 131072) != 0 ? u81Var.r : hy7Var2;
        boolean z11 = u81Var.s;
        if ((i & 524288) != 0) {
            z3 = z11;
            z4 = u81Var.t;
        } else {
            z3 = z11;
            z4 = z2;
        }
        u81Var.getClass();
        return new u81(str, eteVar2, eteVar3, z5, b65Var2, y11Var2, z6, qjaVar, ai1Var, yh1Var, str2, z7, z8, z9, z10, le1Var, hy7Var3, hy7Var4, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u81)) {
            return false;
        }
        u81 u81Var = (u81) obj;
        return hhd.f(this.a, u81Var.a) && hhd.f(this.b, u81Var.b) && hhd.f(this.c, u81Var.c) && this.d == u81Var.d && hhd.f(this.e, u81Var.e) && hhd.f(this.f, u81Var.f) && this.g == u81Var.g && hhd.f(this.h, u81Var.h) && hhd.f(this.i, u81Var.i) && hhd.f(this.j, u81Var.j) && hhd.f(this.k, u81Var.k) && this.l == u81Var.l && this.m == u81Var.m && this.n == u81Var.n && this.o == u81Var.o && hhd.f(this.p, u81Var.p) && this.q == u81Var.q && this.r == u81Var.r && this.s == u81Var.s && this.t == u81Var.t;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ete eteVar = this.b;
        int iHashCode2 = (iHashCode + (eteVar == null ? 0 : eteVar.hashCode())) * 31;
        ete eteVar2 = this.c;
        int iHashCode3 = (this.e.hashCode() + th2.f((iHashCode2 + (eteVar2 == null ? 0 : eteVar2.hashCode())) * 31, 31, this.d)) * 31;
        y11 y11Var = this.f;
        int iF = th2.f((iHashCode3 + (y11Var == null ? 0 : y11Var.hashCode())) * 31, 31, this.g);
        qja qjaVar = this.h;
        int iHashCode4 = (this.j.hashCode() + ((this.i.hashCode() + ((iF + (qjaVar == null ? 0 : qjaVar.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.k;
        int iF2 = th2.f(th2.f(th2.f(th2.f((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.l), 31, this.m), 31, this.n), 31, this.o);
        le1 le1Var = this.p;
        return Boolean.hashCode(this.t) + th2.f((this.r.hashCode() + ((this.q.hashCode() + ((iF2 + (le1Var != null ? le1Var.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.s);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallInfoState(conversationId=");
        sb.append(this.a);
        sb.append(", target=");
        sb.append(this.b);
        sb.append(", recallTarget=");
        sb.append(this.c);
        sb.append(", isIncoming=");
        sb.append(this.d);
        sb.append(", callState=");
        sb.append(this.e);
        sb.append(", chatInfo=");
        sb.append(this.f);
        sb.append(", isGroupCall=");
        sb.append(this.g);
        sb.append(", me=");
        sb.append(this.h);
        sb.append(", screenSharingState=");
        sb.append(this.i);
        sb.append(", recordSharingState=");
        sb.append(this.j);
        sb.append(", joinLink=");
        sb.append(this.k);
        sb.append(", hasOpponentsOnce=");
        sb.append(this.l);
        sb.append(", isConnectedOnce=");
        sb.append(this.m);
        sb.append(", isMeCallAdmin=");
        sb.append(this.n);
        sb.append(", isInCallMeOnly=");
        sb.append(this.o);
        sb.append(", primarySpeaker=");
        sb.append(this.p);
        sb.append(", isVideoEnabled=");
        sb.append(this.q);
        sb.append(", isMicrophoneEnabled=");
        sb.append(this.r);
        sb.append(", isCallUnavailable=");
        sb.append(this.s);
        sb.append(", hasAnyCameraEnabled=");
        return hr1.j(sb, this.t, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ u81() {
        w55 w55Var = w55.b;
        ai1 ai1Var = ai1.g;
        yh1 yh1Var = yh1.g;
        hy7 hy7Var = hy7.X;
        this(null, null, null, false, w55Var, null, false, null, ai1Var, yh1Var, null, false, false, false, true, null, hy7Var, hy7Var, false, false);
    }
}
