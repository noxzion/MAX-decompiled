package defpackage;

/* loaded from: classes2.dex */
public final class ld7 extends md7 {
    public final long a;
    public final Long b;
    public final Long c;
    public final gn3 d;
    public final zc6 e;
    public final s2f f;
    public final Long g;
    public final String h;

    public ld7(long j, Long l, Long l2, gn3 gn3Var, zc6 zc6Var, s2f s2fVar, Long l3, String str) {
        this.a = j;
        this.b = l;
        this.c = l2;
        this.d = gn3Var;
        this.e = zc6Var;
        this.f = s2fVar;
        this.g = l3;
        this.h = str;
    }

    @Override // defpackage.md7
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld7)) {
            return false;
        }
        ld7 ld7Var = (ld7) obj;
        return this.a == ld7Var.a && hhd.f(this.b, ld7Var.b) && hhd.f(this.c, ld7Var.c) && hhd.f(this.d, ld7Var.d) && hhd.f(this.e, ld7Var.e) && hhd.f(this.f, ld7Var.f) && hhd.f(this.g, ld7Var.g) && hhd.f(this.h, ld7Var.h);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        gn3 gn3Var = this.d;
        int iHashCode4 = (iHashCode3 + (gn3Var == null ? 0 : gn3Var.hashCode())) * 31;
        zc6 zc6Var = this.e;
        int iHashCode5 = (iHashCode4 + (zc6Var == null ? 0 : zc6Var.hashCode())) * 31;
        s2f s2fVar = this.f;
        int iHashCode6 = (iHashCode5 + (s2fVar == null ? 0 : s2fVar.hashCode())) * 31;
        Long l3 = this.g;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.h;
        return iHashCode7 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SuccessLinkInfo(requestId=" + this.a + ", chatId=" + this.b + ", messageId=" + this.c + ", contactSearchResult=" + this.d + ", groupChatInfo=" + this.e + ", videoConference=" + this.f + ", stickerSetId=" + this.g + ", startPayload=" + this.h + ")";
    }
}
