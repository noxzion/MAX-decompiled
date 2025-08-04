package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import androidx.fragment.app.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class xa4 {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d;
    public boolean e;

    public xa4(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public final void a(jmd jmdVar) {
        if (jmdVar.i) {
            c3d.a(jmdVar.a, jmdVar.c.W0(), this.a);
            jmdVar.i = false;
        }
    }

    public final void b(ArrayList arrayList, boolean z) throws Resources.NotFoundException {
        Object obj;
        Object next;
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jmd jmdVar = (jmd) next;
            View view = jmdVar.c.Y0;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility != 0) {
                    if (visibility != 4 && visibility != 8) {
                        throw new IllegalArgumentException(wn6.h(visibility, "Unknown visibility "));
                    }
                } else if (jmdVar.a != 2) {
                    break;
                }
            }
        }
        jmd jmdVar2 = (jmd) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            jmd jmdVar3 = (jmd) objPrevious;
            View view2 = jmdVar3.c.Y0;
            if (view2.getAlpha() != 0.0f || view2.getVisibility() != 0) {
                int visibility2 = view2.getVisibility();
                if (visibility2 == 0) {
                    continue;
                } else if (visibility2 != 4 && visibility2 != 8) {
                    throw new IllegalArgumentException(wn6.h(visibility2, "Unknown visibility "));
                }
            }
            if (jmdVar3.a == 2) {
                obj = objPrevious;
                break;
            }
        }
        jmd jmdVar4 = (jmd) obj;
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(jmdVar2);
            Objects.toString(jmdVar4);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        a aVar = ((jmd) o23.e0(arrayList)).c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ex5 ex5Var = ((jmd) it2.next()).c.b1;
            ex5 ex5Var2 = aVar.b1;
            ex5Var.b = ex5Var2.b;
            ex5Var.c = ex5Var2.c;
            ex5Var.d = ex5Var2.d;
            ex5Var.e = ex5Var2.e;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            boolean z2 = false;
            if (!it3.hasNext()) {
                break;
            }
            jmd jmdVar5 = (jmd) it3.next();
            arrayList2.add(new ra4(jmdVar5, z));
            if (!z ? jmdVar5 == jmdVar4 : jmdVar5 == jmdVar2) {
                z2 = true;
            }
            wa4 wa4Var = new wa4(4, jmdVar5);
            int i = jmdVar5.a;
            a aVar2 = jmdVar5.c;
            if (i == 2) {
                if (z) {
                    ex5 ex5Var3 = aVar2.b1;
                } else {
                    aVar2.getClass();
                }
            } else if (z) {
                ex5 ex5Var4 = aVar2.b1;
            } else {
                aVar2.getClass();
            }
            if (jmdVar5.a == 2) {
                if (z) {
                    ex5 ex5Var5 = aVar2.b1;
                } else {
                    ex5 ex5Var6 = aVar2.b1;
                }
            }
            if (z2) {
                if (z) {
                    ex5 ex5Var7 = aVar2.b1;
                } else {
                    aVar2.getClass();
                }
            }
            arrayList3.add(wa4Var);
            jmdVar5.d.add(new oa4(this, jmdVar5, 0));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (!((wa4) next2).U1()) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            ((wa4) it5.next()).getClass();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((wa4) it6.next()).getClass();
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            u23.K(((jmd) ((ra4) it7.next()).b).k, arrayList7);
        }
        boolean z3 = !arrayList7.isEmpty();
        Iterator it8 = arrayList2.iterator();
        boolean z4 = false;
        while (it8.hasNext()) {
            ra4 ra4Var = (ra4) it8.next();
            Context context = this.a.getContext();
            jmd jmdVar6 = (jmd) ra4Var.b;
            nu7 nu7VarZ1 = ra4Var.Z1(context);
            if (nu7VarZ1 != null) {
                if (((AnimatorSet) nu7VarZ1.b) == null) {
                    arrayList6.add(ra4Var);
                } else {
                    a aVar3 = jmdVar6.c;
                    if (!(!jmdVar6.k.isEmpty())) {
                        if (jmdVar6.a == 3) {
                            jmdVar6.i = false;
                        }
                        jmdVar6.j.add(new ta4(ra4Var));
                        z4 = true;
                    } else if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(aVar3);
                    }
                }
            }
        }
        Iterator it9 = arrayList6.iterator();
        while (it9.hasNext()) {
            ra4 ra4Var2 = (ra4) it9.next();
            jmd jmdVar7 = (jmd) ra4Var2.b;
            a aVar4 = jmdVar7.c;
            if (z3) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString(aVar4);
                }
            } else if (!z4) {
                jmdVar7.j.add(new qa4(ra4Var2));
            } else if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(aVar4);
            }
        }
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u23.K(((jmd) it.next()).k, arrayList2);
        }
        List listS0 = o23.s0(o23.w0(arrayList2));
        int size = listS0.size();
        for (int i = 0; i < size; i++) {
            ((imd) listS0.get(i)).b(this.a);
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a((jmd) arrayList.get(i2));
        }
        List listS02 = o23.s0(arrayList);
        int size3 = listS02.size();
        for (int i3 = 0; i3 < size3; i3++) {
            jmd jmdVar = (jmd) listS02.get(i3);
            if (jmdVar.k.isEmpty()) {
                jmdVar.b();
            }
        }
    }

    public final void d(int i, int i2, e eVar) {
        synchronized (this.b) {
            try {
                jmd jmdVarF = f(eVar.c);
                if (jmdVarF == null) {
                    a aVar = eVar.c;
                    jmdVarF = aVar.C0 ? g(aVar) : null;
                }
                if (jmdVarF != null) {
                    jmdVarF.d(i, i2);
                    return;
                }
                jmd jmdVar = new jmd(i, i2, eVar);
                this.b.add(jmdVar);
                jmdVar.d.add(new oa4(this, jmdVar, 1));
                jmdVar.d.add(new oa4(this, jmdVar, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa4.e():void");
    }

    public final jmd f(a aVar) {
        Object next;
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jmd jmdVar = (jmd) next;
            if (hhd.f(jmdVar.c, aVar) && !jmdVar.e) {
                break;
            }
        }
        return (jmd) next;
    }

    public final jmd g(a aVar) {
        Object next;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jmd jmdVar = (jmd) next;
            if (hhd.f(jmdVar.c, aVar) && !jmdVar.e) {
                break;
            }
        }
        return (jmd) next;
    }

    public final void h() {
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                k();
                j(this.b);
                Iterator it = new ArrayList(this.c).iterator();
                while (it.hasNext()) {
                    jmd jmdVar = (jmd) it.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.a);
                        }
                        Objects.toString(jmdVar);
                    }
                    jmdVar.a(this.a);
                }
                Iterator it2 = new ArrayList(this.b).iterator();
                while (it2.hasNext()) {
                    jmd jmdVar2 = (jmd) it2.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.a);
                        }
                        Objects.toString(jmdVar2);
                    }
                    jmdVar2.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        Object objPrevious;
        synchronized (this.b) {
            try {
                k();
                ArrayList arrayList = this.b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    jmd jmdVar = (jmd) objPrevious;
                    View view = jmdVar.c.Y0;
                    char c = 4;
                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c = 2;
                        } else if (visibility != 4) {
                            if (visibility != 8) {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                            c = 3;
                        }
                    }
                    if (jmdVar.a == 2 && c != 2) {
                        break;
                    }
                }
                this.e = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jmd jmdVar = (jmd) arrayList.get(i);
            if (!jmdVar.h) {
                jmdVar.h = true;
                int i2 = jmdVar.b;
                e eVar = jmdVar.l;
                if (i2 == 2) {
                    a aVar = eVar.c;
                    View viewFindFocus = aVar.Y0.findFocus();
                    if (viewFindFocus != null) {
                        aVar.b0().k = viewFindFocus;
                        if (Log.isLoggable("FragmentManager", 2)) {
                            viewFindFocus.toString();
                            aVar.toString();
                        }
                    }
                    View viewW0 = jmdVar.c.W0();
                    if (viewW0.getParent() == null) {
                        eVar.b();
                        viewW0.setAlpha(0.0f);
                    }
                    if (viewW0.getAlpha() == 0.0f && viewW0.getVisibility() == 0) {
                        viewW0.setVisibility(4);
                    }
                    ex5 ex5Var = aVar.b1;
                    viewW0.setAlpha(ex5Var == null ? 1.0f : ex5Var.j);
                } else if (i2 == 3) {
                    a aVar2 = eVar.c;
                    View viewW02 = aVar2.W0();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(viewW02.findFocus());
                        viewW02.toString();
                        aVar2.toString();
                    }
                    viewW02.clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u23.K(((jmd) it.next()).k, arrayList2);
        }
        List listS0 = o23.s0(o23.w0(arrayList2));
        int size2 = listS0.size();
        for (int i3 = 0; i3 < size2; i3++) {
            imd imdVar = (imd) listS0.get(i3);
            if (!imdVar.a) {
                imdVar.d(this.a);
            }
            imdVar.a = true;
        }
    }

    public final void k() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            jmd jmdVar = (jmd) it.next();
            int i = 2;
            if (jmdVar.b == 2) {
                int visibility = jmdVar.c.W0().getVisibility();
                if (visibility != 0) {
                    i = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException(wn6.h(visibility, "Unknown visibility "));
                        }
                        i = 3;
                    }
                }
                jmdVar.d(i, 1);
            }
        }
    }
}
