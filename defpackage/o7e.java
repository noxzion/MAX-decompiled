package defpackage;

import java.util.LinkedHashSet;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class o7e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ p7e b;
    public final /* synthetic */ p7e c;

    public /* synthetic */ o7e(p7e p7eVar, p7e p7eVar2, int i) {
        this.a = i;
        this.b = p7eVar;
        this.c = p7eVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                p7e p7eVar = this.b;
                Objects.requireNonNull(p7eVar.e);
                p7eVar.e.g(this.c);
                return;
            default:
                p7e p7eVar2 = this.b;
                p7e p7eVar3 = this.c;
                s30 s30Var = p7eVar2.b;
                synchronized (s30Var.b) {
                    ((LinkedHashSet) s30Var.c).remove(p7eVar2);
                    ((LinkedHashSet) s30Var.o).remove(p7eVar2);
                }
                p7eVar2.g(p7eVar3);
                if (p7eVar2.f == null) {
                    p7eVar2.toString();
                    return;
                } else {
                    Objects.requireNonNull(p7eVar2.e);
                    p7eVar2.e.c(p7eVar3);
                    return;
                }
        }
    }
}
