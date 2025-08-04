package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class ff extends u12 {
    public final /* synthetic */ int c = 0;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(int i, gf gfVar) {
        super(i);
        this.e = gfVar;
    }

    @Override // defpackage.u12
    public void b(asf asfVar) {
        switch (this.c) {
            case 0:
                gf gfVar = (gf) this.e;
                if (!gfVar.g && gfVar.k == asfVar.a.c()) {
                    gfVar.k = -1;
                    gfVar.i();
                    nsf nsfVar = gfVar.e;
                    if (nsfVar != null) {
                        gfVar.c(nsfVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.u12
    public final void c(asf asfVar) {
        switch (this.c) {
            case 0:
                gf gfVar = (gf) this.e;
                if (!gfVar.g && gfVar.k == -1) {
                    zrf zrfVar = asfVar.a;
                    if ((zrfVar.c() & gfVar.j) != 0) {
                        gfVar.k = zrfVar.c();
                        this.d = gfVar.e;
                        gfVar.j();
                        break;
                    }
                }
                break;
            default:
                if ((asfVar.a.c() & 8) != 0) {
                    z68 z68Var = (z68) this.e;
                    View view = z68Var.c;
                    int iC = z68Var.c();
                    View view2 = z68Var.b;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), iC + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
                    view2.setTranslationY(0.0f);
                    eaf.l((View) this.d, null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.u12
    public final nsf d(nsf nsfVar, List list) {
        Object next;
        switch (this.c) {
            case 0:
                gf gfVar = (gf) this.e;
                if (gfVar.g) {
                    return nsfVar;
                }
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((asf) next).a.c() == gfVar.k) {
                        }
                    } else {
                        next = null;
                    }
                }
                return ((asf) next) != null ? gfVar.h(gf.f(gfVar, nsfVar)) : nsfVar;
            default:
                return nsfVar;
        }
    }

    @Override // defpackage.u12
    public s5c e(asf asfVar, s5c s5cVar) {
        nsf nsfVar;
        switch (this.c) {
            case 0:
                gf gfVar = (gf) this.e;
                if (!gfVar.g && (nsfVar = (nsf) this.d) != null && gfVar.k == asfVar.a.c()) {
                    nsf nsfVarF = gf.f(gfVar, nsfVar);
                    gfVar.g(nsfVarF, s5cVar);
                    gfVar.h(nsfVarF);
                    break;
                }
                break;
        }
        return s5cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(View view, z68 z68Var) {
        super(1);
        this.d = view;
        this.e = z68Var;
    }
}
