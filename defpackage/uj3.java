package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes2.dex */
public class uj3 implements Serializable {
    public final String A0;
    public final String B0;
    public final s77 C0;
    public final int[] D0;
    public final List X;
    public final long Y;
    public final long Z;
    public final long a;
    public final long b;
    public final String c;
    public final String o;
    public final ln3 w0;
    public final int x0;
    public final List y0;
    public final String z0;

    public uj3(long j, long j2, String str, String str2, List list, long j3, long j4, ln3 ln3Var, int i, List list2, String str3, String str4, String str5, s77 s77Var, int[] iArr) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.o = str2;
        ArrayList arrayList = new ArrayList(list);
        arrayList.sort(Comparator.comparing(new fi3(1)));
        this.X = Collections.unmodifiableList(arrayList);
        this.Y = j3;
        this.Z = j4;
        this.w0 = ln3Var;
        this.x0 = i == 0 ? 1 : i;
        this.y0 = list2;
        this.z0 = str3;
        this.A0 = str4;
        this.B0 = str5;
        this.C0 = s77Var;
        this.D0 = iArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012d A[PHI: r32
  0x012d: PHI (r32v6 int) = (r32v2 int), (r32v3 int), (r32v4 int), (r32v7 int) binds: [B:93:0x0151, B:89:0x0144, B:85:0x0137, B:82:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.uj3 e(defpackage.ws8 r33) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj3.e(ws8):uj3");
    }

    public final String a() {
        List list = this.X;
        if (list.isEmpty()) {
            return null;
        }
        return ((km3) list.get(0)).a();
    }

    public final String b() {
        List list = this.X;
        if (list.isEmpty()) {
            return null;
        }
        return ((km3) list.get(0)).a;
    }

    public final String c() {
        List list = this.X;
        if (list.isEmpty()) {
            return null;
        }
        return ((km3) list.get(0)).c;
    }

    public final String d(fj0 fj0Var) {
        String str = this.c;
        if (r1g.p(str)) {
            return null;
        }
        return vx3.t(str, fj0Var, ej0.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{id=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.w0);
        sb.append(", options=");
        return hr1.i(sb, this.y0, "}");
    }
}
