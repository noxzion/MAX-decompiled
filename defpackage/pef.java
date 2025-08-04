package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class pef {
    public final String a;
    public final long b;
    public final long c;
    public final Thread d;
    public final List e;

    public pef(String str, long j, long j2, Thread thread, List list) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = thread;
        this.e = list;
    }

    public static pef a(pef pefVar, long j, Thread thread, int i) {
        if ((i & 4) != 0) {
            j = pefVar.c;
        }
        return new pef(pefVar.a, pefVar.b, j, thread, pefVar.e);
    }

    public final long b(long j) {
        long j2 = this.b;
        long j3 = this.c;
        if (zp4.d(j3, j2)) {
            j3 = j;
        }
        return zp4.g(j, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pef)) {
            return false;
        }
        pef pefVar = (pef) obj;
        return hhd.f(this.a, pefVar.a) && zp4.d(this.b, pefVar.b) && zp4.d(this.c, pefVar.c) && hhd.f(this.d, pefVar.d) && hhd.f(this.e, pefVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = zp4.o;
        int iM = sxe.m(sxe.m(iHashCode, 31, this.b), 31, this.c);
        Thread thread = this.d;
        return this.e.hashCode() + ((iM + (thread == null ? 0 : thread.hashCode())) * 31);
    }

    public final String toString() {
        String strJ = zp4.j(this.b);
        String strJ2 = zp4.j(this.c);
        StringBuilder sb = new StringBuilder("WatchdogTask(submitThread=");
        sb.append(this.a);
        sb.append(", submitTime=");
        sb.append(strJ);
        sb.append(", startTime=");
        sb.append(strJ2);
        sb.append(", runningThread=");
        sb.append(this.d);
        sb.append(", stacktrace=");
        return hr1.i(sb, this.e, ")");
    }
}
