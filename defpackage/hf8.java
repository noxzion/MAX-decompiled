package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class hf8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ otf b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ i78 o;

    public /* synthetic */ hf8(otf otfVar, Pair pair, i78 i78Var, int i) {
        this.a = i;
        this.b = otfVar;
        this.c = pair;
        this.o = i78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g44 g44Var = (g44) ((pf8) this.b.b).j;
                Pair pair = this.c;
                int iIntValue = ((Integer) pair.first).intValue();
                se8 se8Var = (se8) pair.second;
                se8Var.getClass();
                g44Var.A(iIntValue, se8Var, this.o);
                break;
            default:
                g44 g44Var2 = (g44) ((pf8) this.b.b).j;
                Pair pair2 = this.c;
                g44Var2.E(((Integer) pair2.first).intValue(), (se8) pair2.second, this.o);
                break;
        }
    }
}
