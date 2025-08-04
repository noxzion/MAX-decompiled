package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class kyf implements Runnable {
    public final /* synthetic */ lyf a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ kyf(lyf lyfVar, boolean z, boolean z2) {
        this.a = lyfVar;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lyf lyfVar = this.a;
        boolean z = this.b;
        boolean z2 = this.c;
        ((jl7) lyfVar.a).n.log("OKRTCLmsAdapter", "capture state changed, isCapturing=" + z + ", isFailedStart=" + z2);
        at1 at1Var = ((jl7) lyfVar.a).r;
        if (at1Var != null) {
            if (z) {
                Iterator it = at1Var.f.iterator();
                while (it.hasNext()) {
                    ((jl7) it.next()).getClass();
                }
            } else if (z2) {
                return;
            } else {
                at1Var.b();
            }
        }
        qqe qqeVar = ((jl7) lyfVar.a).x;
        if (qqeVar != null) {
            ((gx0) qqeVar.a).k(g41.Z, Boolean.valueOf(z));
        }
        jl7 jl7Var = (jl7) lyfVar.a;
        Iterator it2 = jl7Var.c.iterator();
        while (it2.hasNext()) {
            ((ll7) it2.next()).b(jl7Var);
        }
    }
}
