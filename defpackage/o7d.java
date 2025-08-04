package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class o7d implements e7d {
    public final mge X;
    public final Integer Y;
    public final b7d Z;
    public final long a;
    public final int b;
    public final mge c;
    public final d7d o;
    public final v6d w0;
    public final mge x0;
    public final int y0;
    public final r6d z0;

    public o7d(long j, int i, mge mgeVar, d7d d7dVar, mge mgeVar2, Integer num, b7d b7dVar, v6d v6dVar, mge mgeVar3, int i2, r6d r6dVar) {
        this.a = j;
        this.b = i;
        this.c = mgeVar;
        this.o = d7dVar;
        this.X = mgeVar2;
        this.Y = num;
        this.Z = b7dVar;
        this.w0 = v6dVar;
        this.x0 = mgeVar3;
        this.y0 = i2;
        this.z0 = r6dVar;
    }

    public static o7d k(o7d o7dVar, mge mgeVar, x6d x6dVar, int i) {
        long j = o7dVar.a;
        int i2 = o7dVar.b;
        mge mgeVar2 = (i & 4) != 0 ? o7dVar.c : mgeVar;
        d7d d7dVar = o7dVar.o;
        mge mgeVar3 = o7dVar.X;
        Integer num = o7dVar.Y;
        b7d b7dVar = (i & 64) != 0 ? o7dVar.Z : x6dVar;
        v6d v6dVar = o7dVar.w0;
        mge mgeVar4 = o7dVar.x0;
        int i3 = o7dVar.y0;
        r6d r6dVar = o7dVar.z0;
        o7dVar.getClass();
        return new o7d(j, i2, mgeVar2, d7dVar, mgeVar3, num, b7dVar, v6dVar, mgeVar4, i3, r6dVar);
    }

    @Override // defpackage.e7d
    public final Integer b() {
        return this.Y;
    }

    @Override // defpackage.e7d
    public final mge c() {
        return this.X;
    }

    @Override // defpackage.e7d
    public final v6d d() {
        return this.w0;
    }

    @Override // defpackage.e7d
    public final mge e() {
        return this.x0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7d)) {
            return false;
        }
        o7d o7dVar = (o7d) obj;
        return this.a == o7dVar.a && this.b == o7dVar.b && hhd.f(this.c, o7dVar.c) && this.o == o7dVar.o && hhd.f(this.X, o7dVar.X) && hhd.f(this.Y, o7dVar.Y) && hhd.f(this.Z, o7dVar.Z) && hhd.f(this.w0, o7dVar.w0) && hhd.f(this.x0, o7dVar.x0) && this.y0 == o7dVar.y0 && hhd.f(this.z0, o7dVar.z0);
    }

    @Override // defpackage.e7d
    public final b7d f() {
        return this.Z;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return this.c;
    }

    @Override // defpackage.e7d
    public final d7d getType() {
        return this.o;
    }

    public final int hashCode() {
        int i;
        int iHashCode = (this.o.hashCode() + c3d.e(c3d.d(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c)) * 31;
        mge mgeVar = this.X;
        int iHashCode2 = (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Integer num = this.Y;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        b7d b7dVar = this.Z;
        int iHashCode4 = (iHashCode3 + (b7dVar == null ? 0 : b7dVar.hashCode())) * 31;
        v6d v6dVar = this.w0;
        if (v6dVar == null) {
            i = 0;
        } else {
            v6dVar.getClass();
            i = 92926410;
        }
        int i2 = (iHashCode4 + i) * 31;
        mge mgeVar2 = this.x0;
        int iD = c3d.d(this.y0, (i2 + (mgeVar2 == null ? 0 : mgeVar2.hashCode())) * 31, 31);
        r6d r6dVar = this.z0;
        return iD + (r6dVar != null ? r6dVar.hashCode() : 0);
    }

    @Override // defpackage.e7d
    public final int q() {
        return this.y0;
    }

    @Override // defpackage.e7d
    public final r6d s() {
        return this.z0;
    }

    public final String toString() {
        return "SettingsItemModel(itemId=" + this.a + ", sectionId=" + this.b + ", title=" + this.c + ", type=" + this.o + ", descriptionRes=" + this.X + ", startIconRes=" + this.Y + ", endView=" + this.Z + ", counterType=" + this.w0 + ", upperText=" + this.x0 + ", startIconPadding=" + this.y0 + ", avatarParams=" + this.z0 + ")";
    }

    @Override // defpackage.e7d
    public final int u() {
        return this.b;
    }

    public /* synthetic */ o7d(long j, int i, mge mgeVar, d7d d7dVar, mge mgeVar2, Integer num, b7d b7dVar, u6d u6dVar, mge mgeVar3, int i2, r6d r6dVar, int i3) {
        this(j, i, mgeVar, (i3 & 8) != 0 ? d7d.b : d7dVar, (i3 & 16) != 0 ? null : mgeVar2, (i3 & 32) != 0 ? null : num, (i3 & 64) != 0 ? null : b7dVar, (i3 & 128) != 0 ? null : u6dVar, (i3 & 256) != 0 ? null : mgeVar3, (i3 & 512) != 0 ? a24.X(8 * dh4.c().getDisplayMetrics().density) : i2, (i3 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? null : r6dVar);
    }
}
