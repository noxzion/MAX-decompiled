package defpackage;

import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class c9e {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final Map m;
    public final Set n;

    public c9e(String str, long j, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, Map map, Set set) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = z;
        this.l = z2;
        this.m = map;
        this.n = set;
    }

    public static c9e a(c9e c9eVar, boolean z, Map map, int i) {
        String str = c9eVar.a;
        long j = c9eVar.b;
        String str2 = c9eVar.c;
        String str3 = c9eVar.d;
        String str4 = c9eVar.e;
        String str5 = c9eVar.f;
        String str6 = c9eVar.g;
        String str7 = c9eVar.h;
        String str8 = c9eVar.i;
        String str9 = c9eVar.j;
        boolean z2 = (i & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? c9eVar.k : z;
        boolean z3 = c9eVar.l;
        Map map2 = (i & 4096) != 0 ? c9eVar.m : map;
        Set set = c9eVar.n;
        c9eVar.getClass();
        return new c9e(str, j, str2, str3, str4, str5, str6, str7, str8, str9, z2, z3, map2, set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9e)) {
            return false;
        }
        c9e c9eVar = (c9e) obj;
        return hhd.f(this.a, c9eVar.a) && this.b == c9eVar.b && hhd.f(this.c, c9eVar.c) && hhd.f(this.d, c9eVar.d) && hhd.f(this.e, c9eVar.e) && hhd.f(this.f, c9eVar.f) && hhd.f(this.g, c9eVar.g) && hhd.f(this.h, c9eVar.h) && hhd.f(this.i, c9eVar.i) && hhd.f(this.j, c9eVar.j) && this.k == c9eVar.k && this.l == c9eVar.l && hhd.f(this.m, c9eVar.m) && hhd.f(this.n, c9eVar.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iD = me4.d(sxe.m(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iD2 = me4.d(me4.d(me4.d(me4.d(me4.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        boolean z = this.k;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iD2 + i) * 31;
        boolean z2 = this.l;
        return this.n.hashCode() + ((this.m.hashCode() + ((i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "SystemState(versionName=" + this.a + ", versionCode=" + this.b + ", packageName=" + this.c + ", environment=" + this.d + ", buildUuid=" + this.e + ", sessionUuid=" + this.f + ", device=" + this.g + ", deviceId=" + this.h + ", vendor=" + this.i + ", osVersion=" + this.j + ", isInBackground=" + this.k + ", isRooted=" + this.l + ", properties=" + this.m + ", hostedLibrariesInfo=" + this.n + ')';
    }
}
