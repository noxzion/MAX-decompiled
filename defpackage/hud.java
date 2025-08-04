package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class hud implements pg7 {
    public final List X;
    public final int Y;
    public final boolean Z;
    public final long a;
    public final mge b;
    public final String c;
    public final Integer o;
    public final boolean w0;
    public final int x0;
    public final long y0;

    public hud(long j, mge mgeVar, String str, Integer num, List list, int i, boolean z, boolean z2) {
        this.a = j;
        this.b = mgeVar;
        this.c = str;
        this.o = num;
        this.X = list;
        this.Y = i;
        this.Z = z;
        this.w0 = z2;
        this.x0 = i == 5 ? gaa.l : gaa.k;
        this.y0 = j >= 0 ? -j : j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.List] */
    public static hud k(hud hudVar, ArrayList arrayList, boolean z, boolean z2, int i) {
        long j = hudVar.a;
        mge mgeVar = hudVar.b;
        String str = hudVar.c;
        Integer num = hudVar.o;
        ArrayList arrayList2 = arrayList;
        if ((i & 16) != 0) {
            arrayList2 = hudVar.X;
        }
        ArrayList arrayList3 = arrayList2;
        int i2 = hudVar.Y;
        if ((i & 64) != 0) {
            z = hudVar.Z;
        }
        boolean z3 = z;
        if ((i & 128) != 0) {
            z2 = hudVar.w0;
        }
        hudVar.getClass();
        return new hud(j, mgeVar, str, num, arrayList3, i2, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hud)) {
            return false;
        }
        hud hudVar = (hud) obj;
        return this.a == hudVar.a && hhd.f(this.b, hudVar.b) && hhd.f(this.c, hudVar.c) && hhd.f(this.o, hudVar.o) && hhd.f(this.X, hudVar.X) && this.Y == hudVar.Y && this.Z == hudVar.Z && this.w0 == hudVar.w0;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.y0 == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.y0;
    }

    public final int hashCode() {
        int iE = c3d.e(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.o;
        return Boolean.hashCode(this.w0) + th2.f(us8.h(this.Y, c3d.f(this.X, (iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31), 31), 31, this.Z);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.x0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (!(pg7Var instanceof hud)) {
            return null;
        }
        hud hudVar = (hud) pg7Var;
        boolean z = this.Z;
        boolean z2 = hudVar.Z;
        if (z != z2) {
            return new eud(z2);
        }
        int i = this.Y;
        int i2 = hudVar.Y;
        if (i != i2) {
            return new fud(i2);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerSetModel(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", iconUrl=");
        sb.append(this.c);
        sb.append(", iconRes=");
        sb.append(this.o);
        sb.append(", stickers=");
        sb.append(this.X);
        sb.append(", type=");
        sb.append(c3d.r(this.Y));
        sb.append(", selected=");
        sb.append(this.Z);
        sb.append(", favorite=");
        return hr1.j(sb, this.w0, ")");
    }

    public /* synthetic */ hud(long j, mge mgeVar, String str, Integer num, List list, int i, boolean z, boolean z2, int i2) {
        this(j, mgeVar, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num, list, i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2);
    }
}
