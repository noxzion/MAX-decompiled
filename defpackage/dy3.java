package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class dy3 implements pg5 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final v4b i;
    public final x58 j;
    public final Uri k;
    public final ggb l;
    public final List m;

    public dy3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ggb ggbVar, v4b v4bVar, x58 x58Var, Uri uri, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = ggbVar;
        this.i = v4bVar;
        this.k = uri;
        this.j = x58Var;
        this.m = arrayList;
    }

    @Override // defpackage.pg5
    public final Object a(List list) {
        dy3 dy3Var = this;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new hzd());
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        while (i < dy3Var.m.size()) {
            if (((hzd) linkedList.peek()).a != i) {
                long jC = dy3Var.c(i);
                if (jC != -9223372036854775807L) {
                    j += jC;
                }
            } else {
                vma vmaVarB = dy3Var.b(i);
                List list2 = vmaVarB.c;
                hzd hzdVar = (hzd) linkedList.poll();
                int i2 = hzdVar.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i3 = hzdVar.b;
                    x8 x8Var = (x8) list2.get(i3);
                    List list3 = x8Var.c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((jac) list3.get(hzdVar.c));
                        hzdVar = (hzd) linkedList.poll();
                        if (hzdVar.a != i2) {
                            break;
                        }
                    } while (hzdVar.b == i3);
                    List list4 = list2;
                    arrayList2.add(new x8(x8Var.a, x8Var.b, arrayList3, x8Var.d, x8Var.e, x8Var.f));
                    if (hzdVar.a != i2) {
                        break;
                    }
                    list2 = list4;
                }
                linkedList.addFirst(hzdVar);
                arrayList.add(new vma(vmaVarB.a, vmaVarB.b - j, arrayList2, vmaVarB.d));
            }
            i++;
            dy3Var = this;
        }
        long j2 = dy3Var.b;
        return new dy3(dy3Var.a, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, dy3Var.c, dy3Var.d, dy3Var.e, dy3Var.f, dy3Var.g, dy3Var.h, dy3Var.l, dy3Var.i, dy3Var.j, dy3Var.k, arrayList);
    }

    public final vma b(int i) {
        return (vma) this.m.get(i);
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
            j2 = ((vma) list.get(i)).b;
        } else {
            j = ((vma) list.get(i + 1)).b;
            j2 = ((vma) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return mze.D(c(i));
    }
}
