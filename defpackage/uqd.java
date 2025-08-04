package defpackage;

import java.util.LinkedHashSet;

/* loaded from: classes2.dex */
public final /* synthetic */ class uqd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pf8 b;
    public final /* synthetic */ rxf c;

    public /* synthetic */ uqd(pf8 pf8Var, rxf rxfVar, int i) {
        this.a = i;
        this.b = pf8Var;
        this.c = rxfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.m(this.c);
                break;
            default:
                ((LinkedHashSet) this.b.f).remove(this.c);
                break;
        }
    }
}
