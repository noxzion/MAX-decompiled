package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class jo7 extends lbe implements co7 {
    public final List A0;
    public final boolean B0;
    public final long C0;
    public final pm4 D0;
    public final long E0;
    public final List X;
    public final Map Y;
    public final String Z;
    public final uj3 c;
    public final List o;
    public final long w0;
    public final ra3 x0;
    public final Map y0;
    public final long z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ jo7() {
        hw4 hw4Var = hw4.a;
        iw4 iw4Var = iw4.a;
        this(null, hw4Var, hw4Var, iw4Var, null, 0L, null, iw4Var, 0L, hw4Var, false, 0L, null, 0L);
    }

    @Override // defpackage.co7
    public final String a(boolean z, boolean z2) {
        zzc zzcVar;
        Map map;
        ra3 ra3Var = this.x0;
        if (ra3Var != null && (zzcVar = ra3Var.b) != null && (map = zzcVar.b) != null) {
            if (map.containsKey("log-full")) {
                Object obj = map.get("log-full");
                z = Boolean.parseBoolean(obj != null ? obj.toString() : null);
            }
            if (map.containsKey("log-sensitive")) {
                Object obj2 = map.get("log-sensitive");
                z2 = Boolean.parseBoolean(obj2 != null ? obj2.toString() : null);
            }
        }
        StringBuilder sb = new StringBuilder("LOGIN.Response(profile=");
        sb.append(String.valueOf(this.c));
        sb.append(",token=");
        String str = this.Z;
        sb.append(z2 ? str != null ? str.toString() : "NULL" : r1g.v(str));
        sb.append(",time=");
        sb.append(this.w0);
        sb.append(",chatMarker=");
        sb.append(this.z0);
        sb.append(",videoChatHistory=");
        sb.append(this.B0);
        sb.append(",resetAt=");
        sb.append(this.C0);
        sb.append(",contactInfos=");
        sb.append(gwf.A(this.X, z, z2));
        sb.append(",config=");
        sb.append(ra3Var);
        sb.append(",messages=");
        sb.append(gwf.B(this.y0, z, z2));
        sb.append(",chats=");
        sb.append(gwf.A(this.o, z, z2));
        sb.append(",presence=");
        sb.append(gwf.B(this.Y, z, z2));
        sb.append(",calls=");
        sb.append(gwf.A(this.A0, z, z2));
        sb.append(",draftsNews=");
        sb.append(this.D0);
        sb.append(')');
        return sb.toString();
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.X) {
            if (((uj3) obj) != sj3.E0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo7)) {
            return false;
        }
        jo7 jo7Var = (jo7) obj;
        return hhd.f(this.c, jo7Var.c) && hhd.f(this.o, jo7Var.o) && hhd.f(this.X, jo7Var.X) && hhd.f(this.Y, jo7Var.Y) && hhd.f(this.Z, jo7Var.Z) && this.w0 == jo7Var.w0 && hhd.f(this.x0, jo7Var.x0) && hhd.f(this.y0, jo7Var.y0) && this.z0 == jo7Var.z0 && hhd.f(this.A0, jo7Var.A0) && this.B0 == jo7Var.B0 && this.C0 == jo7Var.C0 && hhd.f(this.D0, jo7Var.D0) && this.E0 == jo7Var.E0;
    }

    public final int hashCode() {
        uj3 uj3Var = this.c;
        int iHashCode = (this.Y.hashCode() + c3d.f(this.X, c3d.f(this.o, (uj3Var == null ? 0 : uj3Var.hashCode()) * 31, 31), 31)) * 31;
        String str = this.Z;
        int iM = sxe.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.w0);
        ra3 ra3Var = this.x0;
        int iM2 = sxe.m(th2.f(c3d.f(this.A0, sxe.m((this.y0.hashCode() + ((iM + (ra3Var == null ? 0 : ra3Var.hashCode())) * 31)) * 31, 31, this.z0), 31), 31, this.B0), 31, this.C0);
        pm4 pm4Var = this.D0;
        return Long.hashCode(this.E0) + ((iM2 + (pm4Var != null ? pm4Var.hashCode() : 0)) * 31);
    }

    @Override // defpackage.eae
    public final String toString() {
        return a(false, false);
    }

    public jo7(uj3 uj3Var, List list, List list2, Map map, String str, long j, ra3 ra3Var, Map map2, long j2, List list3, boolean z, long j3, pm4 pm4Var, long j4) {
        this.c = uj3Var;
        this.o = list;
        this.X = list2;
        this.Y = map;
        this.Z = str;
        this.w0 = j;
        this.x0 = ra3Var;
        this.y0 = map2;
        this.z0 = j2;
        this.A0 = list3;
        this.B0 = z;
        this.C0 = j3;
        this.D0 = pm4Var;
        this.E0 = j4;
        this.a = TimeUnit.NANOSECONDS.toMillis(Math.abs(System.nanoTime() - j4));
    }
}
