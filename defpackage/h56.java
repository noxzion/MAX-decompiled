package defpackage;

import android.net.Uri;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class h56 extends i56 {
    public final boolean b;
    public final yk7 c;
    public final hbc d;
    public final kpa e;
    public final f3f f;
    public final Uri g;
    public int h;
    public final boolean i;
    public final long j;
    public final int k;
    public final Uri l;
    public final long m;

    public h56(boolean z, yk7 yk7Var, hbc hbcVar, kpa kpaVar, f3f f3fVar, Uri uri, int i, boolean z2, long j, int i2, Uri uri2) {
        super(10);
        this.b = z;
        this.c = yk7Var;
        this.d = hbcVar;
        this.e = kpaVar;
        this.f = f3fVar;
        this.g = uri;
        this.h = i;
        this.i = z2;
        this.j = j;
        this.k = i2;
        this.l = uri2;
        Long l = yk7Var.Z;
        this.m = l != null ? l.longValue() : 0L;
    }

    public static h56 b(h56 h56Var, kpa kpaVar, f3f f3fVar, Uri uri, int i, boolean z, int i2, Uri uri2, int i3) {
        boolean z2 = h56Var.b;
        yk7 yk7Var = h56Var.c;
        hbc hbcVar = h56Var.d;
        kpa kpaVar2 = (i3 & 8) != 0 ? h56Var.e : kpaVar;
        f3f f3fVar2 = (i3 & 16) != 0 ? h56Var.f : f3fVar;
        Uri uri3 = (i3 & 32) != 0 ? h56Var.g : uri;
        int i4 = (i3 & 64) != 0 ? h56Var.h : i;
        boolean z3 = (i3 & 128) != 0 ? h56Var.i : z;
        long j = h56Var.j;
        int i5 = (i3 & 512) != 0 ? h56Var.k : i2;
        Uri uri4 = (i3 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? h56Var.l : uri2;
        h56Var.getClass();
        return new h56(z2, yk7Var, hbcVar, kpaVar2, f3fVar2, uri3, i4, z3, j, i5, uri4);
    }

    @Override // defpackage.i56
    public final Long a() {
        return Long.valueOf(this.j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h56)) {
            return false;
        }
        h56 h56Var = (h56) obj;
        return this.b == h56Var.b && hhd.f(this.c, h56Var.c) && hhd.f(this.d, h56Var.d) && hhd.f(this.e, h56Var.e) && hhd.f(this.f, h56Var.f) && hhd.f(this.g, h56Var.g) && this.h == h56Var.h && this.i == h56Var.i && this.j == h56Var.j && this.k == h56Var.k && hhd.f(this.l, h56Var.l);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + (Boolean.hashCode(this.b) * 31)) * 31)) * 31;
        kpa kpaVar = this.e;
        int iHashCode2 = (iHashCode + (kpaVar == null ? 0 : kpaVar.hashCode())) * 31;
        f3f f3fVar = this.f;
        int iHashCode3 = (iHashCode2 + (f3fVar == null ? 0 : f3fVar.hashCode())) * 31;
        Uri uri = this.g;
        return this.l.hashCode() + c3d.d(this.k, sxe.m(th2.f(c3d.d(this.h, (iHashCode3 + (uri != null ? uri.hashCode() : 0)) * 31, 31), 31, this.i), 31, this.j), 31);
    }

    public final String toString() {
        return "Media(multiSelect=" + this.b + ", origin=" + this.c + ", resizeOptions=" + this.d + ", photoEditorOptions=" + this.e + ", videoConvertOptions=" + this.f + ", overlay=" + this.g + ", selectionNumber=" + this.h + ", enabled=" + this.i + ", id=" + this.j + ", rotation=" + this.k + ", thumbnailUri=" + this.l + ")";
    }
}
