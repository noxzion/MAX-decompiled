package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class wff implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ahf b;
    public final /* synthetic */ xff c;

    public /* synthetic */ wff(xff xffVar, ahf ahfVar, int i) {
        this.a = i;
        this.c = xffVar;
        this.b = ahfVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                xff xffVar = this.c;
                aecVar = xffVar.a;
                aecVar.c();
                try {
                    xffVar.b.C(this.b);
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } finally {
                }
            default:
                xff xffVar2 = this.c;
                aecVar = xffVar2.a;
                aecVar.c();
                try {
                    xffVar2.c.B(this.b);
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } finally {
                }
        }
    }
}
