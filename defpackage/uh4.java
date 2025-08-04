package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class uh4 extends ki0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uh4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ki0
    public final void a() {
        switch (this.a) {
            case 0:
                ((AtomicBoolean) this.b).set(true);
                break;
            default:
                l1b l1bVar = (l1b) this.b;
                if (l1bVar.n()) {
                    l1bVar.b.c();
                    break;
                }
                break;
        }
    }
}
