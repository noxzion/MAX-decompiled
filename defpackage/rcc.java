package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class rcc {
    public float a;
    public final Serializable b;

    public rcc() {
        this.b = new Random(System.currentTimeMillis());
        this.a = 0.0f;
    }

    public long a(long j) {
        oyb.d(j >= 0);
        Map.Entry entryFirstEntry = ((kt6) this.b).tailMap(Long.valueOf(j), false).firstEntry();
        Long l = (Long) (entryFirstEntry == null ? null : entryFirstEntry.getKey());
        if (l != null) {
            return l.longValue();
        }
        return -9223372036854775807L;
    }

    public float b(long j) {
        oyb.d(j >= 0);
        Map.Entry entryLastEntry = ((kt6) this.b).headMap(Long.valueOf(j), true).lastEntry();
        return entryLastEntry != null ? ((Float) entryLastEntry.getValue()).floatValue() : this.a;
    }

    public rcc(a39 a39Var) {
        float f;
        kt6 kt6VarK;
        int i = 0;
        while (true) {
            x29[] x29VarArr = a39Var.a;
            if (i >= x29VarArr.length) {
                f = -3.4028235E38f;
                break;
            }
            x29 x29Var = x29VarArr[i];
            if (x29Var instanceof zkd) {
                f = ((zkd) x29Var).a;
                break;
            }
            i++;
        }
        float f2 = f == -3.4028235E38f ? 1.0f : f / 30.0f;
        this.a = f2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            x29[] x29VarArr2 = a39Var.a;
            if (i2 >= x29VarArr2.length) {
                break;
            }
            x29 x29Var2 = x29VarArr2[i2];
            if (x29Var2 instanceof ckd) {
                arrayList.addAll(((ckd) x29Var2).a);
            }
            i2++;
        }
        e8c e8cVarR = ws6.r(akd.o, arrayList);
        if (e8cVarR.isEmpty()) {
            kt6VarK = kt6.o();
        } else {
            TreeMap treeMap = new TreeMap();
            for (int i3 = 0; i3 < e8cVarR.size(); i3++) {
                treeMap.put(Long.valueOf(oze.S(((akd) e8cVarR.get(i3)).a)), Float.valueOf(f2 / r4.c));
            }
            for (int i4 = 0; i4 < e8cVarR.size(); i4++) {
                long j = ((akd) e8cVarR.get(i4)).b;
                if (!treeMap.containsKey(Long.valueOf(oze.S(j)))) {
                    treeMap.put(Long.valueOf(oze.S(j)), Float.valueOf(f2));
                }
            }
            kt6VarK = kt6.k(treeMap);
        }
        this.b = kt6VarK;
    }
}
