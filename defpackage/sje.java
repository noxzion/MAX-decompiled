package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class sje implements lt0 {
    public static final Object G0 = new Object();
    public static final Object H0 = new Object();
    public static final j68 I0;
    public boolean A0;
    public long B0;
    public long C0;
    public int D0;
    public int E0;
    public long F0;
    public long X;
    public long Y;
    public long Z;
    public Object b;
    public Object o;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public y58 z0;
    public Object a = G0;
    public j68 c = I0;

    static {
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        List listEmptyList = Collections.emptyList();
        e8c e8cVar2 = e8c.X;
        Uri uri = Uri.EMPTY;
        I0 = new j68("com.google.android.exoplayer2.Timeline", new u58(r58Var), uri != null ? new c68(uri, null, listEmptyList, e8cVar2) : null, new y58(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), y78.W0);
    }

    public final boolean a() {
        swb.h(this.y0 == (this.z0 != null));
        return this.z0 != null;
    }

    public final void b(Object obj, j68 j68Var, Object obj2, long j, long j2, long j3, boolean z, boolean z2, y58 y58Var, long j4, long j5, int i, int i2, long j6) {
        c68 c68Var;
        this.a = obj;
        this.c = j68Var != null ? j68Var : I0;
        this.b = (j68Var == null || (c68Var = j68Var.b) == null) ? null : c68Var.f;
        this.o = obj2;
        this.X = j;
        this.Y = j2;
        this.Z = j3;
        this.w0 = z;
        this.x0 = z2;
        this.y0 = y58Var != null;
        this.z0 = y58Var;
        this.B0 = j4;
        this.C0 = j5;
        this.D0 = i;
        this.E0 = i2;
        this.F0 = j6;
        this.A0 = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !sje.class.equals(obj.getClass())) {
            return false;
        }
        sje sjeVar = (sje) obj;
        return mze.a(this.a, sjeVar.a) && mze.a(this.c, sjeVar.c) && mze.a(this.o, sjeVar.o) && mze.a(this.z0, sjeVar.z0) && this.X == sjeVar.X && this.Y == sjeVar.Y && this.Z == sjeVar.Z && this.w0 == sjeVar.w0 && this.x0 == sjeVar.x0 && this.A0 == sjeVar.A0 && this.B0 == sjeVar.B0 && this.C0 == sjeVar.C0 && this.D0 == sjeVar.D0 && this.E0 == sjeVar.E0 && this.F0 == sjeVar.F0;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.a.hashCode() + 217) * 31)) * 31;
        Object obj = this.o;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        y58 y58Var = this.z0;
        int iHashCode3 = (iHashCode2 + (y58Var != null ? y58Var.hashCode() : 0)) * 31;
        long j = this.X;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.Y;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.Z;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.w0 ? 1 : 0)) * 31) + (this.x0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31;
        long j4 = this.B0;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.C0;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.D0) * 31) + this.E0) * 31;
        long j6 = this.F0;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
