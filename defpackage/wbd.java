package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class wbd implements ViewTreeObserver.OnPreDrawListener {
    public boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ k40 c;
    public final /* synthetic */ ccd o;

    public wbd(ccd ccdVar, View view, k40 k40Var) {
        this.o = ccdVar;
        this.b = view;
        this.c = k40Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList = new ArrayList();
        ccd ccdVar = this.o;
        Iterator it = ccdVar.w0.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            View view = this.b;
            if (swb.p(view, str) == null) {
                return false;
            }
            arrayList.add(swb.p(view, str));
        }
        if (this.a) {
            return false;
        }
        this.a = true;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view2 = (View) it2.next();
            acd.a(view2, new s18(ccdVar, view2, this.b, this, this.c, 1));
        }
        return false;
    }
}
