package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class e6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ e6c(RecyclerView recyclerView, int i) {
        this.a = i;
        this.b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.b;
        switch (this.a) {
            case 0:
                if (recyclerView.M0 && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.K0) {
                        recyclerView.requestLayout();
                        break;
                    } else if (!recyclerView.P0) {
                        recyclerView.s();
                        break;
                    } else {
                        recyclerView.O0 = true;
                        break;
                    }
                }
                break;
            default:
                k6c k6cVar = recyclerView.e1;
                if (k6cVar != null) {
                    w84 w84Var = (w84) k6cVar;
                    ArrayList arrayList = w84Var.h;
                    boolean z = !arrayList.isEmpty();
                    ArrayList arrayList2 = w84Var.j;
                    boolean z2 = !arrayList2.isEmpty();
                    ArrayList arrayList3 = w84Var.k;
                    boolean z3 = !arrayList3.isEmpty();
                    ArrayList arrayList4 = w84Var.i;
                    boolean z4 = !arrayList4.isEmpty();
                    if (z || z2 || z4 || z3) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            b7c b7cVar = (b7c) it.next();
                            View view = b7cVar.a;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            w84Var.q.add(b7cVar);
                            viewPropertyAnimatorAnimate.setDuration(w84Var.d).alpha(0.0f).setListener(new r84(w84Var, b7cVar, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList;
                        }
                        arrayList.clear();
                        if (z2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            w84Var.m.add(arrayList5);
                            arrayList2.clear();
                            q84 q84Var = new q84(w84Var, arrayList5, 0);
                            if (z) {
                                View view2 = ((v84) arrayList5.get(0)).a.a;
                                long j = w84Var.d;
                                WeakHashMap weakHashMap = eaf.a;
                                view2.postOnAnimationDelayed(q84Var, j);
                            } else {
                                q84Var.run();
                            }
                        }
                        if (z3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            w84Var.n.add(arrayList6);
                            arrayList3.clear();
                            p36 p36Var = new p36((Object) w84Var, (Object) arrayList6, false, 4);
                            if (z) {
                                View view3 = ((u84) arrayList6.get(0)).a.a;
                                long j2 = w84Var.d;
                                WeakHashMap weakHashMap2 = eaf.a;
                                view3.postOnAnimationDelayed(p36Var, j2);
                            } else {
                                p36Var.run();
                            }
                        }
                        if (z4) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            w84Var.l.add(arrayList7);
                            arrayList4.clear();
                            q84 q84Var2 = new q84(w84Var, arrayList7, 1);
                            if (z || z2 || z3) {
                                long jMax = Math.max(z2 ? w84Var.e : 0L, z3 ? w84Var.f : 0L) + (z ? w84Var.d : 0L);
                                View view4 = ((b7c) arrayList7.get(0)).a;
                                WeakHashMap weakHashMap3 = eaf.a;
                                view4.postOnAnimationDelayed(q84Var2, jMax);
                            } else {
                                q84Var2.run();
                            }
                        }
                    }
                }
                recyclerView.C1 = false;
                break;
        }
    }
}
