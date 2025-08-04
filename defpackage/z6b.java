package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class z6b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final y6b g;
    public final y6b h;
    public final y6b i;
    public final y6b j;
    public final y6b k;
    public final y6b l;
    public final y6b m;

    public z6b(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, y6b y6bVar, y6b y6bVar2, y6b y6bVar3, y6b y6bVar4, y6b y6bVar5, y6b y6bVar6, y6b y6bVar7) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = y6bVar;
        this.h = y6bVar2;
        this.i = y6bVar3;
        this.j = y6bVar4;
        this.k = y6bVar5;
        this.l = y6bVar6;
        this.m = y6bVar7;
    }

    public static z6b a(z6b z6bVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, y6b y6bVar, y6b y6bVar2, y6b y6bVar3, y6b y6bVar4, y6b y6bVar5, y6b y6bVar6, y6b y6bVar7, int i) {
        return new z6b((i & 1) != 0 ? z6bVar.a : z, (i & 2) != 0 ? z6bVar.b : z2, (i & 4) != 0 ? z6bVar.c : z3, (i & 8) != 0 ? z6bVar.d : z4, (i & 16) != 0 ? z6bVar.e : z5, (i & 32) != 0 ? z6bVar.f : z6, (i & 64) != 0 ? z6bVar.g : y6bVar, (i & 128) != 0 ? z6bVar.h : y6bVar2, (i & 256) != 0 ? z6bVar.i : y6bVar3, (i & 512) != 0 ? z6bVar.j : y6bVar4, (i & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? z6bVar.k : y6bVar5, (i & 2048) != 0 ? z6bVar.l : y6bVar6, (i & 4096) != 0 ? z6bVar.m : y6bVar7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6b)) {
            return false;
        }
        z6b z6bVar = (z6b) obj;
        return this.a == z6bVar.a && this.b == z6bVar.b && this.c == z6bVar.c && this.d == z6bVar.d && this.e == z6bVar.e && this.f == z6bVar.f && hhd.f(this.g, z6bVar.g) && hhd.f(this.h, z6bVar.h) && hhd.f(this.i, z6bVar.i) && hhd.f(this.j, z6bVar.j) && hhd.f(this.k, z6bVar.k) && hhd.f(this.l, z6bVar.l) && hhd.f(this.m, z6bVar.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + th2.f(th2.f(th2.f(th2.f(th2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ProfileEditAdminPermissionsModel(isSuperAdmin=" + this.a + ", editSendDeleteMessagesEnabled=" + this.b + ", pinMessagesEnabled=" + this.c + ", changeChatInfoEnabled=" + this.d + ", changeMembersEnabled=" + this.e + ", editLinkEnabled=" + this.f + ", sendMessagePermState=" + this.g + ", editMessagePermState=" + this.h + ", deleteMessagePermState=" + this.i + ", pinMessagePermState=" + this.j + ", changeChatInfoPermState=" + this.k + ", controlMembersPermState=" + this.l + ", controlAdminsPermState=" + this.m + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ z6b(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, y6b y6bVar, y6b y6bVar2, y6b y6bVar3, y6b y6bVar4, y6b y6bVar5, y6b y6bVar6, y6b y6bVar7, int i) {
        boolean z7 = (i & 1) != 0 ? false : z;
        boolean z8 = (i & 2) != 0 ? false : z2;
        boolean z9 = (i & 4) != 0 ? false : z3;
        boolean z10 = (i & 8) != 0 ? false : z4;
        boolean z11 = (i & 16) != 0 ? false : z5;
        this(z7, z8, z9, z10, z11, z6, (i & 64) != 0 ? new y6b(z8, true) : y6bVar, (i & 128) != 0 ? new y6b(z8, true) : y6bVar2, (i & 256) != 0 ? new y6b(z8, true) : y6bVar3, (i & 512) != 0 ? new y6b(z9, true) : y6bVar4, (i & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? new y6b(z10, true) : y6bVar5, (i & 2048) != 0 ? new y6b(z11, true) : y6bVar6, (i & 4096) != 0 ? new y6b(z7, true) : y6bVar7);
    }
}
