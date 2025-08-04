package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ac4 extends du7 {
    public static final kga f = kga.a(new yz(18));
    public static final kga g = kga.a(new yz(20));
    public final zl3 d;
    public final AtomicReference e;

    public ac4(Context context, zl3 zl3Var) {
        int i = mb4.d1;
        mb4 mb4Var = new mb4(new ob4(context));
        this.d = zl3Var;
        this.e = new AtomicReference(mb4Var);
    }

    public static int a(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    public static int c(vu5 vu5Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(vu5Var.c)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(vu5Var.c);
        if (strF2 == null || strF == null) {
            return (z && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        int i = mze.a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    public static boolean d(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    public static void e(SparseArray sparseArray, gpe gpeVar, int i) {
        if (gpeVar == null) {
            return;
        }
        int iG = b49.g(gpeVar.a.c[0].A0);
        Pair pair = (Pair) sparseArray.get(iG);
        if (pair == null || ((gpe) pair.first).b.isEmpty()) {
            sparseArray.put(iG, Pair.create(gpeVar, Integer.valueOf(i)));
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static Pair g(int i, bu7 bu7Var, int[][][] iArr, tb4 tb4Var, Comparator comparator) {
        RandomAccess randomAccessN;
        boolean z;
        bu7 bu7Var2 = bu7Var;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < bu7Var2.a) {
            if (i == bu7Var2.b[i2]) {
                voe voeVar = bu7Var2.c[i2];
                for (int i3 = 0; i3 < voeVar.a; i3++) {
                    toe toeVarA = voeVar.a(i3);
                    e8c e8cVarI = tb4Var.i(i2, toeVarA, iArr[i2][i3]);
                    int i4 = toeVarA.a;
                    boolean[] zArr = new boolean[i4];
                    for (int i5 = 0; i5 < i4; i5++) {
                        vb4 vb4Var = (vb4) e8cVarI.get(i5);
                        int iA = vb4Var.a();
                        if (!zArr[i5] && iA != 0) {
                            if (iA == 1) {
                                randomAccessN = ws6.n(vb4Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(vb4Var);
                                for (int i6 = i5 + 1; i6 < i4; i6++) {
                                    vb4 vb4Var2 = (vb4) e8cVarI.get(i6);
                                    if (vb4Var2.a() == 2 && vb4Var.b(vb4Var2)) {
                                        arrayList2.add(vb4Var2);
                                        z = true;
                                        zArr[i6] = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                randomAccessN = arrayList2;
                            }
                            arrayList.add(randomAccessN);
                        }
                    }
                }
            }
            i2++;
            bu7Var2 = bu7Var;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            iArr2[i7] = ((vb4) list.get(i7)).c;
        }
        vb4 vb4Var3 = (vb4) list.get(0);
        return Pair.create(new d55(0, vb4Var3.b, iArr2), Integer.valueOf(vb4Var3.a));
    }

    public final ob4 b() {
        mb4 mb4Var = (mb4) this.e.get();
        mb4Var.getClass();
        return new ob4(mb4Var);
    }

    public final void h(ob4 ob4Var) {
        y45 y45Var;
        mb4 mb4Var = new mb4(ob4Var);
        if (((mb4) this.e.getAndSet(mb4Var)).equals(mb4Var) || (y45Var = this.a) == null) {
            return;
        }
        y45Var.w0.c(10);
    }
}
