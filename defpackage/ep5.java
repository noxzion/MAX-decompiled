package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class ep5 implements Comparable {
    public final Set A0;
    public final Set B0;
    public final List C0;
    public final Long D0;
    public final Map E0;
    public final List F0;
    public final Set G0;
    public final List X;
    public final Set Y;
    public final boolean Z;
    public final String a;
    public final CharSequence b;
    public final String c;
    public final int o;
    public final boolean w0;
    public final List x0;
    public final boolean y0;
    public final Set z0;

    public ep5(String str, CharSequence charSequence, String str2, int i, List list, Set set, boolean z, boolean z2, List list2, boolean z3, Set set2, Set set3, Set set4, List list3, Long l, Map map, List list4, Set set5) {
        this.a = str;
        this.b = charSequence;
        this.c = str2;
        this.o = i;
        this.X = list;
        this.Y = set;
        this.Z = z;
        this.w0 = z2;
        this.x0 = list2;
        this.y0 = z3;
        this.z0 = set2;
        this.A0 = set3;
        this.B0 = set4;
        this.C0 = list3;
        this.D0 = l;
        this.E0 = map;
        this.F0 = list4;
        this.G0 = set5;
    }

    public static ep5 a(ep5 ep5Var, String str, int i, List list, int i2) {
        String str2 = (i2 & 1) != 0 ? ep5Var.a : str;
        CharSequence charSequence = ep5Var.b;
        String str3 = ep5Var.c;
        int i3 = (i2 & 8) != 0 ? ep5Var.o : i;
        List list2 = (i2 & 16) != 0 ? ep5Var.X : list;
        Set set = ep5Var.Y;
        boolean z = ep5Var.Z;
        boolean z2 = ep5Var.w0;
        List list3 = ep5Var.x0;
        boolean z3 = ep5Var.y0;
        Set set2 = ep5Var.z0;
        Set set3 = ep5Var.A0;
        Set set4 = ep5Var.B0;
        List list4 = ep5Var.C0;
        Long l = ep5Var.D0;
        Map map = ep5Var.E0;
        List list5 = ep5Var.F0;
        Set set5 = ep5Var.G0;
        ep5Var.getClass();
        return new ep5(str2, charSequence, str3, i3, list2, set, z, z2, list3, z3, set2, set3, set4, list4, l, map, list5, set5);
    }

    public final boolean b() {
        return hhd.f(this.a, "all.chat.folder");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return hhd.o(this.o, ((ep5) obj).o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ep5)) {
            return false;
        }
        ep5 ep5Var = (ep5) obj;
        if (!hhd.f(this.a, ep5Var.a) || this.o != ep5Var.o || this.Z != ep5Var.Z || this.w0 != ep5Var.w0 || this.y0 != ep5Var.y0 || !hhd.f(this.D0, ep5Var.D0) || !hhd.f(this.b, ep5Var.b) || !hhd.f(this.c, ep5Var.c) || !hhd.f(this.Y, ep5Var.Y) || !hhd.f(this.z0, ep5Var.z0) || !hhd.f(this.A0, ep5Var.A0) || !hhd.f(this.B0, ep5Var.B0) || !hhd.f(this.C0, ep5Var.C0)) {
            return false;
        }
        Map map = ep5Var.E0;
        Map map2 = this.E0;
        if (map2.size() == map.size()) {
            for (Map.Entry entry : map2.entrySet()) {
                r72 r72Var = (r72) entry.getKey();
                Object value = entry.getValue();
                Object obj2 = map.get(r72Var);
                if (obj2 != null) {
                    if ((value instanceof long[]) && (obj2 instanceof long[])) {
                        if (!Arrays.equals((long[]) value, (long[]) obj2)) {
                        }
                    } else if (!hhd.f(value, obj2)) {
                    }
                }
            }
            return hhd.f(this.F0, ep5Var.F0) && hhd.f(this.G0, ep5Var.G0);
        }
        return false;
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(th2.f(this.o * 31, 31, this.Z), 31, this.w0), 31, this.y0);
        Long l = this.D0;
        int iF2 = me4.f(this.b, me4.d((iF + (l != null ? l.hashCode() : 0)) * 31, 31, this.a), 31);
        String str = this.c;
        int iHashCode = (this.G0.hashCode() + c3d.f(this.F0, c3d.f(this.C0, (this.B0.hashCode() + ((this.A0.hashCode() + ((this.z0.hashCode() + c3d.f(this.x0, (this.Y.hashCode() + c3d.f(this.X, (iF2 + (str != null ? str.hashCode() : 0)) * 31, 31)) * 31, 31)) * 31)) * 31)) * 31, 31), 31)) * 31;
        int iHashCode2 = 0;
        for (Map.Entry entry : this.E0.entrySet()) {
            r72 r72Var = (r72) entry.getKey();
            Object value = entry.getValue();
            int iHashCode3 = r72Var.hashCode() + (iHashCode2 * 31);
            if (value instanceof long[]) {
                for (long j : (long[]) value) {
                    iHashCode3 = (iHashCode3 * 31) + Long.hashCode(j);
                }
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = (value != null ? value.hashCode() : 0) + (iHashCode3 * 31);
            }
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Folder(id='");
        sb.append(this.a);
        sb.append("', includedChats=");
        sb.append(this.z0.size());
        sb.append(", title='");
        sb.append(this.b);
        sb.append("', emoji=");
        sb.append(this.c);
        sb.append(", order=");
        sb.append(this.o);
        sb.append(", filters=");
        sb.append(this.Y);
        sb.append(", isEnabled=");
        sb.append(this.Z);
        sb.append(", isHiddenForAllFolder=");
        sb.append(this.w0);
        sb.append(", hideIfEmpty=");
        sb.append(this.y0);
        sb.append(", creatorId=");
        sb.append(this.D0);
        sb.append(", elements=");
        sb.append(this.C0.size());
        sb.append(", filterSubjects=");
        sb.append(this.E0.size());
        sb.append(", widgets=");
        sb.append(o23.c0(this.F0, "[", "]", null, null, 60));
        sb.append(", options=");
        return wn6.l(sb, o23.c0(this.G0, "[", "]", null, null, 60), ")");
    }
}
