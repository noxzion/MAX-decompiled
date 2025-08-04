package defpackage;

import android.content.Context;
import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class g54 implements cf0, cqe {
    public static final e8c n = ws6.p(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final e8c o = ws6.p(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final e8c p = ws6.p(2000000L, 1300000L, 1000000L, 860000L, 610000L);
    public static final e8c q = ws6.p(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final e8c r = ws6.p(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
    public static final e8c s = ws6.p(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);
    public static g54 t;
    public final zs6 a;
    public final ea6 b = new ea6(3);
    public final z7e c;
    public final boolean d;
    public final wjd e;
    public int f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public int m;

    public g54(Context context, HashMap map, int i, z7e z7eVar, boolean z) {
        this.a = zs6.b(map);
        this.e = new wjd(i, 1);
        this.c = z7eVar;
        this.d = z;
        if (context == null) {
            this.m = 0;
            this.k = b(0);
            return;
        }
        di9 di9VarH = di9.h(context);
        int i2 = di9VarH.i();
        this.m = i2;
        this.k = b(i2);
        e54 e54Var = new e54(this);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) di9VarH.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(e54Var));
        ((Handler) di9VarH.b).post(new hg9(di9VarH, 2, e54Var));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] a(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 8584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g54.a(java.lang.String):int[]");
    }

    public final long b(int i) {
        Integer numValueOf = Integer.valueOf(i);
        zs6 zs6Var = this.a;
        Long l = (Long) zs6Var.get(numValueOf);
        if (l == null) {
            l = (Long) zs6Var.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final void c(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.l) {
            return;
        }
        this.l = j2;
        Iterator it = ((CopyOnWriteArrayList) this.b.b).iterator();
        while (it.hasNext()) {
            af0 af0Var = (af0) it.next();
            if (!af0Var.c) {
                af0Var.a.post(new s50(i, 3, j, j2, af0Var));
            }
        }
    }
}
