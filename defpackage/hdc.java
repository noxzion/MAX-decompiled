package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class hdc {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final Set e;
    public final boolean f;
    public final boolean g;
    public final List h;
    public final Long i;
    public final Map j;
    public final List k;
    public final Set l;
    public final boolean m;

    public /* synthetic */ hdc(String str, String str2, String str3, int i, Set set, boolean z, boolean z2, List list, Long l, Map map, List list2, Set set2, int i2) {
        this(str, str2, str3, i, set, z, z2, (i2 & 128) != 0 ? null : list, (i2 & 256) != 0 ? null : l, (i2 & 512) != 0 ? null : map, (i2 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? null : list2, (i2 & 2048) != 0 ? null : set2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    public final ep5 a(List list, Set set, Set set2, v6a v6aVar) {
        hw4 hw4Var = hw4.a;
        String str = this.b;
        ?? r2 = this.h;
        CharSequence charSequenceA = v6aVar.a(str, r2, 2, false, 0, true);
        Set setW0 = o23.w0(list);
        hw4 hw4Var2 = r2 == 0 ? hw4Var : r2;
        Map map = this.j;
        if (map == null) {
            map = iw4.a;
        }
        Map map2 = map;
        ?? r1 = this.k;
        hw4 hw4Var3 = r1 == 0 ? hw4Var : r1;
        Set set3 = this.l;
        if (set3 == null) {
            set3 = qw4.a;
        }
        return new ep5(this.a, charSequenceA, this.c, this.d, hw4Var, this.e, true, this.f, list, this.g, setW0, set, set2, hw4Var2, this.i, map2, hw4Var3, set3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hdc)) {
            return false;
        }
        hdc hdcVar = (hdc) obj;
        return hhd.f(this.a, hdcVar.a) && hhd.f(this.b, hdcVar.b) && hhd.f(this.c, hdcVar.c) && this.d == hdcVar.d && hhd.f(this.e, hdcVar.e) && this.f == hdcVar.f && this.g == hdcVar.g && hhd.f(this.h, hdcVar.h) && hhd.f(this.i, hdcVar.i) && hhd.f(this.j, hdcVar.j) && hhd.f(this.k, hdcVar.k) && hhd.f(this.l, hdcVar.l) && this.m == hdcVar.m;
    }

    public final int hashCode() {
        int iD = me4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iF = th2.f(th2.f((this.e.hashCode() + c3d.d(this.d, (iD + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31, 31, this.f), 31, this.g);
        List list = this.h;
        int iHashCode = (iF + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.i;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Map map = this.j;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List list2 = this.k;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Set set = this.l;
        return Boolean.hashCode(this.m) + ((iHashCode4 + (set != null ? set.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomChatFolder(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", emoji=");
        sb.append(this.c);
        sb.append(", order=");
        sb.append(this.d);
        sb.append(", filters=");
        sb.append(this.e);
        sb.append(", isHiddenForAllFolder=");
        sb.append(this.f);
        sb.append(", hideIfEmpty=");
        sb.append(this.g);
        sb.append(", elements=");
        sb.append(this.h);
        sb.append(", creatorId=");
        sb.append(this.i);
        sb.append(", filterSubjects=");
        sb.append(this.j);
        sb.append(", widgets=");
        sb.append(this.k);
        sb.append(", options=");
        sb.append(this.l);
        sb.append(", isRemoved=");
        return hr1.j(sb, this.m, ")");
    }

    public hdc(String str, String str2, String str3, int i, Set set, boolean z, boolean z2, List list, Long l, Map map, List list2, Set set2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = set;
        this.f = z;
        this.g = z2;
        this.h = list;
        this.i = l;
        this.j = map;
        this.k = list2;
        this.l = set2;
        this.m = z3;
    }

    public hdc(ep5 ep5Var) {
        this(ep5Var.a, ep5Var.b.toString(), ep5Var.c, ep5Var.o, ep5Var.Y, ep5Var.w0, ep5Var.y0, ep5Var.C0, ep5Var.D0, ep5Var.E0, ep5Var.F0, ep5Var.G0, 4096);
    }
}
