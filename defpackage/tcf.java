package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class tcf extends pr3 {
    public final /* synthetic */ k96 a;
    public final /* synthetic */ ViewTreeObserver b;
    public final /* synthetic */ ucf c;
    public final /* synthetic */ View d;

    public tcf(k96 k96Var, ViewTreeObserver viewTreeObserver, ucf ucfVar, View view) {
        this.a = k96Var;
        this.b = viewTreeObserver;
        this.c = ucfVar;
        this.d = view;
    }

    @Override // defpackage.pr3
    public final void s(rr3 rr3Var, View view) {
        Iterator it = ((ArrayList) this.a.c).iterator();
        while (it.hasNext()) {
            ((rcf) it.next()).b();
        }
        rr3Var.removeLifecycleListener(this);
        k96.a(this.c, this.d, this.b);
    }
}
