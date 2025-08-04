package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class tu4 {
    public int a = 1;
    public final n39 b;
    public n39 c;
    public n39 d;
    public int e;
    public int f;
    public final boolean g;
    public final int[] h;

    public tu4(n39 n39Var, boolean z, int[] iArr) {
        this.b = n39Var;
        this.c = n39Var;
        this.g = z;
        this.h = iArr;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        int[] iArr;
        g39 g39VarC = this.c.b.c();
        int iA = g39VarC.a(6);
        if ((iA == 0 || ((ByteBuffer) g39VarC.o).get(iA + g39VarC.a) == 0) && this.e != 65039) {
            return this.g && ((iArr = this.h) == null || Arrays.binarySearch(iArr, this.c.b.a(0)) < 0);
        }
        return true;
    }
}
