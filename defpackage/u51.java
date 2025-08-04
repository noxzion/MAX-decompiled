package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u51 implements q6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u51(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void b(boolean z) {
    }

    private final void d(MotionEvent motionEvent) {
    }

    @Override // defpackage.q6c
    public final void a(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                break;
            default:
                o27 o27Var = (o27) this.b;
                ((GestureDetector) o27Var.M0.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = o27Var.I0;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (o27Var.A0 != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int iFindPointerIndex = motionEvent.findPointerIndex(o27Var.A0);
                    if (iFindPointerIndex >= 0) {
                        o27Var.k(actionMasked, iFindPointerIndex, motionEvent);
                    }
                    b7c b7cVar = o27Var.c;
                    if (b7cVar != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (iFindPointerIndex >= 0) {
                                    o27Var.u(o27Var.D0, iFindPointerIndex, motionEvent);
                                    o27Var.q(b7cVar);
                                    RecyclerView recyclerView = o27Var.G0;
                                    vp6 vp6Var = o27Var.H0;
                                    recyclerView.removeCallbacks(vp6Var);
                                    vp6Var.run();
                                    o27Var.G0.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = o27Var.I0;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == o27Var.A0) {
                                    o27Var.A0 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    o27Var.u(o27Var.D0, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        o27Var.s(null, 0);
                        o27Var.A0 = -1;
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.q6c
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int iFindPointerIndex;
        switch (this.a) {
            case 0:
                if (recyclerView.H(motionEvent.getX(), motionEvent.getY()) == null) {
                    ((w51) this.b).R0.onTouchEvent(motionEvent);
                    break;
                }
                break;
            default:
                o27 o27Var = (o27) this.b;
                ((GestureDetector) o27Var.M0.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                k27 k27Var = null;
                if (actionMasked == 0) {
                    o27Var.A0 = motionEvent.getPointerId(0);
                    o27Var.o = motionEvent.getX();
                    o27Var.X = motionEvent.getY();
                    VelocityTracker velocityTracker = o27Var.I0;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                    }
                    o27Var.I0 = VelocityTracker.obtain();
                    if (o27Var.c == null) {
                        ArrayList arrayList = o27Var.E0;
                        if (!arrayList.isEmpty()) {
                            View viewN = o27Var.n(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    k27 k27Var2 = (k27) arrayList.get(size);
                                    if (k27Var2.e.a == viewN) {
                                        k27Var = k27Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (k27Var != null) {
                            o27Var.o -= k27Var.i;
                            o27Var.X -= k27Var.j;
                            b7c b7cVar = k27Var.e;
                            o27Var.m(b7cVar, true);
                            if (o27Var.a.remove(b7cVar.a)) {
                                o27Var.B0.a(o27Var.G0, b7cVar);
                            }
                            o27Var.s(b7cVar, k27Var.f);
                            o27Var.u(o27Var.D0, 0, motionEvent);
                        }
                    }
                } else if (actionMasked == 3 || actionMasked == 1) {
                    o27Var.A0 = -1;
                    o27Var.s(null, 0);
                } else {
                    int i = o27Var.A0;
                    if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        o27Var.k(actionMasked, iFindPointerIndex, motionEvent);
                    }
                }
                VelocityTracker velocityTracker2 = o27Var.I0;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                if (o27Var.c == null) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // defpackage.q6c
    public final void e(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (z) {
                    ((o27) this.b).s(null, 0);
                    break;
                }
                break;
        }
    }
}
