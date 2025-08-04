package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class gc implements xs4 {
    public static final byte[] v = {73, 68, 51};
    public final boolean a;
    public final String d;
    public String e;
    public ape f;
    public ape g;
    public boolean k;
    public boolean l;
    public int o;
    public boolean p;
    public int r;
    public ape t;
    public long u;
    public final wx1 b = new wx1(new byte[7], 7, 1, (byte) 0);
    public final yze c = new yze(Arrays.copyOf(v, 10));
    public int h = 0;
    public int i = 0;
    public int j = 256;
    public int m = -1;
    public int n = -1;
    public long q = -9223372036854775807L;
    public long s = -9223372036854775807L;

    public gc(String str, boolean z) {
        this.a = z;
        this.d = str;
    }

    @Override // defpackage.xs4
    public final void a() {
        this.s = -9223372036854775807L;
        this.l = false;
        this.h = 0;
        this.i = 0;
        this.j = 256;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02dd  */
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
    @Override // defpackage.xs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.yze r23) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc.g(yze):void");
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        if (j != -9223372036854775807L) {
            this.s = j;
        }
    }

    @Override // defpackage.xs4
    public final void i() {
    }

    @Override // defpackage.xs4
    public final void l(h75 h75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.e = pseVar.f;
        pseVar.b();
        ape apeVarB = h75Var.B(pseVar.e, 1);
        this.f = apeVarB;
        this.t = apeVarB;
        if (!this.a) {
            this.g = new xp4();
            return;
        }
        pseVar.a();
        pseVar.b();
        ape apeVarB2 = h75Var.B(pseVar.e, 5);
        this.g = apeVarB2;
        tu5 tu5Var = new tu5();
        pseVar.b();
        tu5Var.a = pseVar.f;
        tu5Var.k = "application/id3";
        apeVarB2.d(new vu5(tu5Var));
    }
}
