package defpackage;

import android.util.SparseIntArray;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class f0b {
    public final h0b a;
    public final mk9 b;
    public final h0b c;
    public final lk9 d;
    public final h0b e;
    public final mk9 f;
    public final h0b g;
    public final mk9 h;
    public final String i;
    public final int j;

    public f0b(otf otfVar) {
        n06.s();
        otfVar.getClass();
        this.a = l54.a();
        this.b = mk9.j();
        int i = v74.a;
        int i2 = i * 4194304;
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (int i3 = 131072; i3 <= 4194304; i3 *= 2) {
            sparseIntArray.put(i3, i);
        }
        this.c = new h0b(4194304, i2, sparseIntArray, v74.a);
        this.d = lk9.g();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 5);
        sparseIntArray2.put(2048, 5);
        sparseIntArray2.put(4096, 5);
        sparseIntArray2.put(8192, 5);
        sparseIntArray2.put(16384, 5);
        sparseIntArray2.put(32768, 5);
        sparseIntArray2.put(65536, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(262144, 2);
        sparseIntArray2.put(524288, 2);
        sparseIntArray2.put(1048576, 2);
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        int i4 = iMin < 16777216 ? 3145728 : iMin < 33554432 ? 6291456 : 12582912;
        int iMin2 = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        this.e = new h0b(i4, iMin2 < 16777216 ? iMin2 / 2 : (iMin2 / 4) * 3, sparseIntArray2, -1);
        this.f = mk9.j();
        h0b h0bVar = (h0b) otfVar.a;
        if (h0bVar == null) {
            SparseIntArray sparseIntArray3 = new SparseIntArray();
            sparseIntArray3.put(16384, 5);
            h0bVar = new h0b(81920, 1048576, sparseIntArray3, -1);
        }
        this.g = h0bVar;
        this.h = mk9.j();
        String str = (String) otfVar.b;
        this.i = str == null ? "legacy" : str;
        this.j = 4194304;
        n06.s();
    }
}
