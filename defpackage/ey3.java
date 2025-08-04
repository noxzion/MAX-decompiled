package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class ey3 implements qg5 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final k64 i;
    public final x58 j;
    public final Uri k;
    public final hgb l;
    public final List m;

    public ey3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, hgb hgbVar, k64 k64Var, x58 x58Var, Uri uri, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = hgbVar;
        this.i = k64Var;
        this.k = uri;
        this.j = x58Var;
        this.m = arrayList;
    }

    @Override // defpackage.qg5
    public final Object a(List list) {
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new izd(-1, -1, -1));
        ArrayList arrayList3 = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            if (i >= this.m.size()) {
                break;
            }
            if (((izd) linkedList.peek()).a != i) {
                long jC = c(i);
                if (jC != -9223372036854775807L) {
                    j2 += jC;
                }
                j = j2;
                arrayList2 = arrayList3;
            } else {
                wma wmaVarB = b(i);
                List list2 = wmaVarB.c;
                izd izdVar = (izd) linkedList.poll();
                int i2 = izdVar.a;
                ArrayList arrayList4 = new ArrayList();
                while (true) {
                    int i3 = izdVar.b;
                    y8 y8Var = (y8) list2.get(i3);
                    List list3 = y8Var.c;
                    ArrayList arrayList5 = new ArrayList();
                    do {
                        arrayList5.add((kac) list3.get(izdVar.c));
                        izdVar = (izd) linkedList.poll();
                        if (izdVar.a != i2) {
                            break;
                        }
                    } while (izdVar.b == i3);
                    arrayList = arrayList3;
                    j = j2;
                    arrayList4.add(new y8(y8Var.a, y8Var.b, arrayList5, y8Var.d, y8Var.e, y8Var.f));
                    if (izdVar.a != i2) {
                        break;
                    }
                    arrayList3 = arrayList;
                    j2 = j;
                }
                linkedList.addFirst(izdVar);
                arrayList2 = arrayList;
                arrayList2.add(new wma(wmaVarB.a, wmaVarB.b - j, arrayList4, wmaVarB.d));
            }
            i++;
            arrayList3 = arrayList2;
            j2 = j;
        }
        long j3 = j2;
        ArrayList arrayList6 = arrayList3;
        long j4 = this.b;
        return new ey3(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList6);
    }

    public final wma b(int i) {
        return (wma) this.m.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.m;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((wma) list.get(i)).b;
        } else {
            j = ((wma) list.get(i + 1)).b;
            j2 = ((wma) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return oze.S(c(i));
    }
}
