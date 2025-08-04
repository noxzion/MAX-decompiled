package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class if8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ otf b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ if8(otf otfVar, Pair pair, int i) {
        this.a = i;
        this.b = otfVar;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g44 g44Var = (g44) ((pf8) this.b.b).j;
                Pair pair = this.c;
                g44Var.y(((Integer) pair.first).intValue(), (se8) pair.second);
                break;
            case 1:
                g44 g44Var2 = (g44) ((pf8) this.b.b).j;
                Pair pair2 = this.c;
                g44Var2.C(((Integer) pair2.first).intValue(), (se8) pair2.second);
                break;
            case 2:
                g44 g44Var3 = (g44) ((pf8) this.b.b).j;
                Pair pair3 = this.c;
                g44Var3.D(((Integer) pair3.first).intValue(), (se8) pair3.second);
                break;
            default:
                g44 g44Var4 = (g44) ((pf8) this.b.b).j;
                Pair pair4 = this.c;
                g44Var4.B(((Integer) pair4.first).intValue(), (se8) pair4.second);
                break;
        }
    }
}
