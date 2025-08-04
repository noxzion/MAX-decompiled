package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class mp4 implements ys4 {
    public final ija a;
    public final String c;
    public final int d;
    public String e;
    public bpe f;
    public int h;
    public int i;
    public long j;
    public xu5 k;
    public int l;
    public int m;
    public int g = 0;
    public long p = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int n = -1;
    public int o = -1;

    public mp4(String str, int i, int i2) {
        this.a = new ija(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.ys4
    public final void a() {
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.p = -9223372036854775807L;
        this.b.set(0);
    }

    public final boolean b(ija ijaVar, byte[] bArr, int i) {
        int iMin = Math.min(ijaVar.a(), i - this.h);
        ijaVar.e(this.h, bArr, iMin);
        int i2 = this.h + iMin;
        this.h = i2;
        return i2 == i;
    }

    public final void c(e eVar) {
        int i;
        int i2 = eVar.a;
        if (i2 == -2147483647 || (i = eVar.b) == -1) {
            return;
        }
        xu5 xu5Var = this.k;
        String str = eVar.c;
        if (xu5Var != null && i == xu5Var.B && i2 == xu5Var.C && oze.a(str, xu5Var.n)) {
            return;
        }
        xu5 xu5Var2 = this.k;
        uu5 uu5Var = xu5Var2 == null ? new uu5() : xu5Var2.a();
        uu5Var.a = this.e;
        uu5Var.m = c49.l(str);
        uu5Var.A = i;
        uu5Var.B = i2;
        uu5Var.d = this.c;
        uu5Var.f = this.d;
        xu5 xu5Var3 = new xu5(uu5Var);
        this.k = xu5Var3;
        this.f.e(xu5Var3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04a6  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [bpe] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r18v3 */
    @Override // defpackage.ys4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.ija r37) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp4.f(ija):void");
    }

    @Override // defpackage.ys4
    public final void h(int i, long j) {
        this.p = j;
    }

    @Override // defpackage.ys4
    public final void j(boolean z) {
    }

    @Override // defpackage.ys4
    public final void k(i75 i75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.e = pseVar.f;
        pseVar.b();
        this.f = i75Var.mo130B(pseVar.e, 1);
    }
}
