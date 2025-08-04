package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class sr4 implements es4 {
    public final String a;
    public final long b;
    public final String c;
    public final CharSequence d;
    public final r33 e;
    public final String f;
    public final r33 g;
    public final String h;
    public final mge i;
    public final String j;
    public final fze k;
    public final boolean l;
    public final Long m;

    public sr4(String str, long j, String str2, CharSequence charSequence, r33 r33Var, String str3, r33 r33Var2, String str4, mge mgeVar, String str5, fze fzeVar, boolean z, Long l) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = charSequence;
        this.e = r33Var;
        this.f = str3;
        this.g = r33Var2;
        this.h = str4;
        this.i = mgeVar;
        this.j = str5;
        this.k = fzeVar;
        this.l = z;
        this.m = l;
    }

    public static sr4 c(sr4 sr4Var, String str, r33 r33Var, String str2, r33 r33Var2, String str3, mge mgeVar, fze fzeVar, boolean z, Long l, int i) {
        return new sr4(sr4Var.a, sr4Var.b, (i & 4) != 0 ? sr4Var.c : str, sr4Var.d, (i & 16) != 0 ? sr4Var.e : r33Var, (i & 32) != 0 ? sr4Var.f : str2, (i & 64) != 0 ? sr4Var.g : r33Var2, (i & 128) != 0 ? sr4Var.h : str3, (i & 256) != 0 ? sr4Var.i : mgeVar, sr4Var.j, (i & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? sr4Var.k : fzeVar, (i & 2048) != 0 ? sr4Var.l : z, (i & 4096) != 0 ? sr4Var.m : l);
    }

    @Override // defpackage.es4
    public final boolean a(es4 es4Var) {
        if (es4Var == null || !(es4Var instanceof sr4)) {
            return false;
        }
        sr4 sr4Var = (sr4) es4Var;
        if (!(!hhd.f(sr4Var.h, this.h))) {
            if (sr4Var.k == this.k && !(!hhd.f(sr4Var.c, this.c)) && !(!hhd.f(sr4Var.f, this.f))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.es4
    public final boolean b(es4 es4Var) {
        if (es4Var == null || !(es4Var instanceof sr4)) {
            return false;
        }
        sr4 sr4Var = (sr4) es4Var;
        return (sr4Var.k != this.k) || (hhd.f(sr4Var.e, this.e) ^ true) || (hhd.f(sr4Var.g, this.g) ^ true) || !hhd.f(this.i, sr4Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr4)) {
            return false;
        }
        sr4 sr4Var = (sr4) obj;
        return hhd.f(this.a, sr4Var.a) && this.b == sr4Var.b && hhd.f(this.c, sr4Var.c) && hhd.f(this.d, sr4Var.d) && hhd.f(this.e, sr4Var.e) && hhd.f(this.f, sr4Var.f) && hhd.f(this.g, sr4Var.g) && hhd.f(this.h, sr4Var.h) && hhd.f(this.i, sr4Var.i) && hhd.f(this.j, sr4Var.j) && this.k == sr4Var.k && this.l == sr4Var.l && hhd.f(this.m, sr4Var.m);
    }

    public final int hashCode() {
        String str = this.a;
        int iM = sxe.m((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        int iHashCode = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        CharSequence charSequence = this.d;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        r33 r33Var = this.e;
        int iHashCode3 = (iHashCode2 + (r33Var == null ? 0 : r33Var.a.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        r33 r33Var2 = this.g;
        int iHashCode5 = (iHashCode4 + (r33Var2 == null ? 0 : r33Var2.a.hashCode())) * 31;
        String str4 = this.h;
        int iE = c3d.e((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.i);
        String str5 = this.j;
        int iHashCode6 = (iE + (str5 == null ? 0 : str5.hashCode())) * 31;
        fze fzeVar = this.k;
        int iF = th2.f((iHashCode6 + (fzeVar == null ? 0 : fzeVar.hashCode())) * 31, 31, this.l);
        Long l = this.m;
        return iF + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "EditContactProfileUiModel(avatarUrl=" + this.a + ", contactId=" + this.b + ", firstName=" + this.c + ", abbreviation=" + ((Object) this.d) + ", firstNameError=" + this.e + ", lastName=" + this.f + ", lastNameError=" + this.g + ", description=" + this.h + ", shortLink=" + this.i + ", phoneNumber=" + this.j + ", inactiveTtl=" + this.k + ", isInDeleteState=" + this.l + ", removeProfileTimestamp=" + this.m + ")";
    }
}
