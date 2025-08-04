package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class jf8 implements Runnable {
    public final /* synthetic */ i78 X;
    public final /* synthetic */ int a;
    public final /* synthetic */ otf b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ yi7 o;

    public /* synthetic */ jf8(otf otfVar, Pair pair, yi7 yi7Var, i78 i78Var, int i) {
        this.a = i;
        this.b = otfVar;
        this.c = pair;
        this.o = yi7Var;
        this.X = i78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g44 g44Var = (g44) ((pf8) this.b.b).j;
                Pair pair = this.c;
                g44Var.r(((Integer) pair.first).intValue(), (se8) pair.second, this.o, this.X);
                break;
            case 1:
                g44 g44Var2 = (g44) ((pf8) this.b.b).j;
                Pair pair2 = this.c;
                g44Var2.x(((Integer) pair2.first).intValue(), (se8) pair2.second, this.o, this.X);
                break;
            default:
                g44 g44Var3 = (g44) ((pf8) this.b.b).j;
                Pair pair3 = this.c;
                g44Var3.t(((Integer) pair3.first).intValue(), (se8) pair3.second, this.o, this.X);
                break;
        }
    }
}
