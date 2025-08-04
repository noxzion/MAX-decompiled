package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class q84 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ w84 c;

    public /* synthetic */ q84(w84 w84Var, ArrayList arrayList, int i) {
        this.a = i;
        this.c = w84Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ArrayList arrayList = this.b;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    w84 w84Var = this.c;
                    if (!zHasNext) {
                        arrayList.clear();
                        w84Var.m.remove(arrayList);
                        break;
                    } else {
                        v84 v84Var = (v84) it.next();
                        b7c b7cVar = v84Var.a;
                        w84Var.getClass();
                        View view = b7cVar.a;
                        int i = v84Var.d - v84Var.b;
                        int i2 = v84Var.e - v84Var.c;
                        if (i != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i2 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        w84Var.p.add(b7cVar);
                        viewPropertyAnimatorAnimate.setDuration(w84Var.e).setListener(new s84(w84Var, b7cVar, i, view, i2, viewPropertyAnimatorAnimate)).start();
                    }
                }
            default:
                ArrayList arrayList2 = this.b;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    w84 w84Var2 = this.c;
                    if (!zHasNext2) {
                        arrayList2.clear();
                        w84Var2.l.remove(arrayList2);
                        break;
                    } else {
                        b7c b7cVar2 = (b7c) it2.next();
                        w84Var2.getClass();
                        View view2 = b7cVar2.a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        w84Var2.o.add(b7cVar2);
                        viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(w84Var2.c).setListener(new r84(w84Var2, b7cVar2, view2, viewPropertyAnimatorAnimate2)).start();
                    }
                }
        }
    }
}
