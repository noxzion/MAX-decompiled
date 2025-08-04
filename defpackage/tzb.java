package defpackage;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public final class tzb implements Runnable {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ vzb a;
    public final /* synthetic */ b7c b;
    public final /* synthetic */ long c;
    public final /* synthetic */ szb o;

    public tzb(View view, vzb vzbVar, b7c b7cVar, long j, szb szbVar, boolean z) {
        this.a = vzbVar;
        this.b = b7cVar;
        this.c = j;
        this.o = szbVar;
        this.X = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.f(this.b.h())) {
            return;
        }
        this.a.f.remove(Long.valueOf(this.c));
        this.a.e.remove(this.o);
        View viewFindViewById = this.b.a.findViewById(this.o.c.a.toString().hashCode());
        Rect rectC = vzb.c(this.a, viewFindViewById);
        if (rectC == null) {
            return;
        }
        String str = this.a.d;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Play pending reaction effect, by place:" + rectC + ", onCreation:" + this.X, null);
        }
        vzb vzbVar = this.a;
        szb szbVar = this.o;
        vzb.d(vzbVar, szbVar.b, szbVar.a, rectC);
        if (this.X) {
            this.b.a.addOnLayoutChangeListener(new uzb(this.a, viewFindViewById, this.c));
        }
    }
}
