package defpackage;

/* loaded from: classes.dex */
public final class zw3 {
    public static final zw3 k = new zw3(null, null, null, false, false, null, 1022);
    public final ete a;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final o3b i;
    public final b65 j;

    public zw3(ete eteVar, long j, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, o3b o3bVar, b65 b65Var) {
        this.a = eteVar;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = o3bVar;
        this.j = b65Var;
    }

    public static zw3 a(zw3 zw3Var, ete eteVar, long j, String str, String str2, boolean z, boolean z2, boolean z3, o3b o3bVar, b65 b65Var, int i) {
        ete eteVar2 = (i & 1) != 0 ? zw3Var.a : eteVar;
        long j2 = (i & 2) != 0 ? zw3Var.b : j;
        String str3 = (i & 4) != 0 ? zw3Var.c : str;
        String str4 = (i & 8) != 0 ? zw3Var.d : str2;
        boolean z4 = (i & 16) != 0 ? zw3Var.e : z;
        boolean z5 = (i & 32) != 0 ? zw3Var.f : z2;
        boolean z6 = zw3Var.g;
        boolean z7 = (i & 128) != 0 ? zw3Var.h : z3;
        o3b o3bVar2 = (i & 256) != 0 ? zw3Var.i : o3bVar;
        b65 b65Var2 = (i & 512) != 0 ? zw3Var.j : b65Var;
        zw3Var.getClass();
        return new zw3(eteVar2, j2, str3, str4, z4, z5, z6, z7, o3bVar2, b65Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw3)) {
            return false;
        }
        zw3 zw3Var = (zw3) obj;
        return hhd.f(this.a, zw3Var.a) && this.b == zw3Var.b && hhd.f(this.c, zw3Var.c) && hhd.f(this.d, zw3Var.d) && this.e == zw3Var.e && this.f == zw3Var.f && this.g == zw3Var.g && this.h == zw3Var.h && hhd.f(this.i, zw3Var.i) && hhd.f(this.j, zw3Var.j);
    }

    public final int hashCode() {
        ete eteVar = this.a;
        int iM = sxe.m((eteVar == null ? 0 : eteVar.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iF = th2.f(th2.f(th2.f(th2.f((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        o3b o3bVar = this.i;
        return this.j.hashCode() + ((iF + (o3bVar != null ? o3bVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CurrentCallInfo(target=" + this.a + ", startedAt=" + this.b + ", conversationId=" + this.c + ", joinLink=" + this.d + ", hasOpponentsOnce=" + this.e + ", isConnectedOnce=" + this.f + ", isIncoming=" + this.g + ", isGroupCall=" + this.h + ", previousCallState=" + this.i + ", state=" + this.j + ")";
    }

    public /* synthetic */ zw3(ete eteVar, String str, String str2, boolean z, boolean z2, b65 b65Var, int i) {
        this(eteVar, System.currentTimeMillis(), (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, false, false, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, null, (i & 512) != 0 ? w55.b : b65Var);
    }
}
