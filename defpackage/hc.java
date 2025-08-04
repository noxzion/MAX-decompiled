package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class hc implements ys4 {
    public static final byte[] w = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public String f;
    public bpe g;
    public bpe h;
    public boolean l;
    public boolean m;
    public int p;
    public boolean q;
    public int s;
    public bpe u;
    public long v;
    public final wx1 b = new wx1(new byte[7], 7, 2, (byte) 0);
    public final ija c = new ija(Arrays.copyOf(w, 10));
    public int i = 0;
    public int j = 0;
    public int k = 256;
    public int n = -1;
    public int o = -1;
    public long r = -9223372036854775807L;
    public long t = -9223372036854775807L;

    public hc(boolean z, String str, int i) {
        this.a = z;
        this.d = str;
        this.e = i;
    }

    @Override // defpackage.ys4
    public final void a() {
        this.t = -9223372036854775807L;
        this.m = false;
        this.i = 0;
        this.j = 0;
        this.k = 256;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0304  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // defpackage.ys4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.ija r22) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc.f(ija):void");
    }

    @Override // defpackage.ys4
    public final void h(int i, long j) {
        this.t = j;
    }

    @Override // defpackage.ys4
    public final void j(boolean z) {
    }

    @Override // defpackage.ys4
    public final void k(i75 i75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.f = pseVar.f;
        pseVar.b();
        bpe bpeVarMo130B = i75Var.mo130B(pseVar.e, 1);
        this.g = bpeVarMo130B;
        this.u = bpeVarMo130B;
        if (!this.a) {
            this.h = new qh4();
            return;
        }
        pseVar.a();
        pseVar.b();
        bpe bpeVarMo130B2 = i75Var.mo130B(pseVar.e, 5);
        this.h = bpeVarMo130B2;
        uu5 uu5Var = new uu5();
        pseVar.b();
        uu5Var.a = pseVar.f;
        uu5Var.m = c49.l("application/id3");
        bpeVarMo130B2.e(new xu5(uu5Var));
    }
}
