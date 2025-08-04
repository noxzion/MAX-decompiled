package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class ccd extends ere {
    public cre A0;
    public final yr Z = new yr(0);
    public final ArrayList w0 = new ArrayList();
    public final ArrayList x0 = new ArrayList();
    public cre y0;
    public cre z0;

    public static void n(ArrayList arrayList, View view) {
        if (view.getVisibility() == 0) {
            if (!(view instanceof ViewGroup)) {
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (jaf.b(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                n(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    @Override // defpackage.ere, defpackage.wr3
    public final void f(wr3 wr3Var, rr3 rr3Var) {
        this.o = true;
        this.x0.clear();
    }

    @Override // defpackage.ere
    public final void k(ViewGroup viewGroup, View view, View view2, cre creVar, boolean z) {
        if (view2 != null) {
            ArrayList arrayList = this.x0;
            if (arrayList.size() > 0) {
                view2.setVisibility(0);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bcd bcdVar = (bcd) it.next();
                    bcdVar.b.addView(bcdVar.a);
                }
                arrayList.clear();
            }
        }
        super.k(viewGroup, view, view2, creVar, z);
    }

    @Override // defpackage.ere
    public final kre l(ViewGroup viewGroup, View view, View view2, boolean z) {
        cre creVar;
        this.y0 = null;
        this.z0 = null;
        kre kreVarP = p(view2, z);
        this.A0 = kreVarP;
        cre creVar2 = this.z0;
        return (creVar2 == null || (creVar = this.y0) == null || ((this instanceof hs2) ^ true)) ? swb.E(0, this.y0, creVar2, kreVarP) : swb.E(0, swb.E(1, creVar, creVar2), this.A0);
    }

    @Override // defpackage.ere
    public void m(ViewGroup viewGroup, View view, View view2, cre creVar, boolean z, k40 k40Var) {
        k40 k40Var2 = new k40(this, viewGroup, view, view2, creVar, z, k40Var, 4);
        o();
        if (view2 == null || view2.getParent() != null || this.w0.size() <= 0) {
            k40Var2.g();
            return;
        }
        view2.getViewTreeObserver().addOnPreDrawListener(new wbd(this, view2, k40Var2));
        viewGroup.addView(view2);
    }

    public abstract void o();

    public abstract kre p(View view, boolean z);
}
