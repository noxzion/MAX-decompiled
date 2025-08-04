package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class a2c implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ b2c c;

    public /* synthetic */ a2c(b2c b2cVar, List list, int i) {
        this.a = i;
        this.c = b2cVar;
        this.b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                b2c b2cVar = this.c;
                aecVar = b2cVar.a;
                aecVar.c();
                try {
                    b2cVar.b.B(this.b);
                    aecVar.r();
                    aecVar.l();
                    return null;
                } finally {
                }
            default:
                b2c b2cVar2 = this.c;
                aecVar = b2cVar2.a;
                aecVar.c();
                try {
                    b2cVar2.c.C(this.b);
                    aecVar.r();
                    aecVar.l();
                    return null;
                } finally {
                }
        }
    }
}
