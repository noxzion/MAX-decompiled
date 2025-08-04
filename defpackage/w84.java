package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class w84 extends k6c {
    public static TimeInterpolator s;
    public boolean g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public final ArrayList q;
    public final ArrayList r;

    public w84() {
        this.a = null;
        this.b = new ArrayList();
        this.c = 120L;
        this.d = 120L;
        this.e = 250L;
        this.f = 250L;
        this.g = true;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
    }

    public static void h(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((b7c) list.get(size)).a.animate().cancel();
        }
    }

    @Override // defpackage.k6c
    public final boolean a(b7c b7cVar, b7c b7cVar2, ms msVar, ms msVar2) {
        int i;
        int i2;
        int i3 = msVar.b;
        int i4 = msVar.c;
        if (b7cVar2.w()) {
            int i5 = msVar.b;
            i2 = msVar.c;
            i = i5;
        } else {
            i = msVar2.b;
            i2 = msVar2.c;
        }
        if (b7cVar == b7cVar2) {
            return g(b7cVar, i3, i4, i, i2);
        }
        View view = b7cVar.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        m(b7cVar);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        m(b7cVar2);
        float f = -((int) ((i - i3) - translationX));
        View view2 = b7cVar2.a;
        view2.setTranslationX(f);
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        u84 u84Var = new u84();
        u84Var.a = b7cVar;
        u84Var.b = b7cVar2;
        u84Var.c = i3;
        u84Var.d = i4;
        u84Var.e = i;
        u84Var.f = i2;
        arrayList.add(u84Var);
        return true;
    }

    @Override // defpackage.k6c
    public final void d(b7c b7cVar) {
        View view = b7cVar.a;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((v84) arrayList.get(size)).a == b7cVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(b7cVar);
                arrayList.remove(size);
            }
        }
        j(this.k, b7cVar);
        if (this.h.remove(b7cVar)) {
            view.setAlpha(1.0f);
            l();
            c(b7cVar);
        }
        if (this.i.remove(b7cVar)) {
            view.setAlpha(1.0f);
            c(b7cVar);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, b7cVar);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((v84) arrayList5.get(size4)).a == b7cVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(b7cVar);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(b7cVar)) {
                view.setAlpha(1.0f);
                c(b7cVar);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(b7cVar);
        this.o.remove(b7cVar);
        this.r.remove(b7cVar);
        this.p.remove(b7cVar);
        i();
    }

    @Override // defpackage.k6c
    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            v84 v84Var = (v84) arrayList.get(size);
            View view = v84Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(v84Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            b7c b7cVar = (b7c) arrayList2.get(size2);
            l();
            c(b7cVar);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            b7c b7cVar2 = (b7c) arrayList3.get(size3);
            b7cVar2.a.setAlpha(1.0f);
            c(b7cVar2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            u84 u84Var = (u84) arrayList4.get(size4);
            b7c b7cVar3 = u84Var.a;
            if (b7cVar3 != null) {
                k(u84Var, b7cVar3);
            }
            b7c b7cVar4 = u84Var.b;
            if (b7cVar4 != null) {
                k(u84Var, b7cVar4);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    v84 v84Var2 = (v84) arrayList6.get(size6);
                    View view2 = v84Var2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(v84Var2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    b7c b7cVar5 = (b7c) arrayList8.get(size8);
                    b7cVar5.a.setAlpha(1.0f);
                    c(b7cVar5);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    u84 u84Var2 = (u84) arrayList10.get(size10);
                    b7c b7cVar6 = u84Var2.a;
                    if (b7cVar6 != null) {
                        k(u84Var2, b7cVar6);
                    }
                    b7c b7cVar7 = u84Var2.b;
                    if (b7cVar7 != null) {
                        k(u84Var2, b7cVar7);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                hr1.r(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // defpackage.k6c
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(b7c b7cVar, int i, int i2, int i3, int i4) {
        View view = b7cVar.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) b7cVar.a.getTranslationY());
        m(b7cVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(b7cVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        v84 v84Var = new v84();
        v84Var.a = b7cVar;
        v84Var.b = translationX;
        v84Var.c = translationY;
        v84Var.d = i3;
        v84Var.e = i4;
        arrayList.add(v84Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            hr1.r(arrayList.get(0));
            throw null;
        }
    }

    public final void j(ArrayList arrayList, b7c b7cVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u84 u84Var = (u84) arrayList.get(size);
            if (k(u84Var, b7cVar) && u84Var.a == null && u84Var.b == null) {
                arrayList.remove(u84Var);
            }
        }
    }

    public final boolean k(u84 u84Var, b7c b7cVar) {
        if (u84Var.b == b7cVar) {
            u84Var.b = null;
        } else {
            if (u84Var.a != b7cVar) {
                return false;
            }
            u84Var.a = null;
        }
        b7cVar.a.setAlpha(1.0f);
        View view = b7cVar.a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(b7cVar);
        return true;
    }

    public void l() {
    }

    public final void m(b7c b7cVar) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        b7cVar.a.animate().setInterpolator(s);
        d(b7cVar);
    }
}
