package defpackage;

import android.os.Looper;
import android.view.View;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n73 extends ms9 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ n73(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        switch (this.a) {
            case 0:
                ((v63) this.b).i(new eu9(bw9Var));
                break;
            case 1:
                ((ay7) this.b).a(new dy7(bw9Var, 0));
                break;
            case 2:
                at9 at9Var = new at9(bw9Var);
                bw9Var.d(at9Var);
                try {
                    ((ou9) this.b).d(at9Var);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    if (at9Var.e(th)) {
                        return;
                    }
                    xs7.F(th);
                    return;
                }
            case 3:
                Object[] objArr = (Object[]) this.b;
                cu9 cu9Var = new cu9(bw9Var, objArr);
                bw9Var.d(cu9Var);
                if (!cu9Var.o) {
                    int length = objArr.length;
                    for (int i = 0; i < length && !cu9Var.X; i++) {
                        Object obj = objArr[i];
                        if (obj == null) {
                            cu9Var.a.onError(new NullPointerException(rf0.f(i, "The element at index ", " is null")));
                            break;
                        } else {
                            cu9Var.a.c(obj);
                        }
                    }
                    if (!cu9Var.X) {
                        cu9Var.a.b();
                        break;
                    }
                }
                break;
            case 4:
                try {
                    Iterator it = ((Iterable) this.b).iterator();
                    try {
                        if (it.hasNext()) {
                            fu9 fu9Var = new fu9(bw9Var, it);
                            bw9Var.d(fu9Var);
                            if (!fu9Var.o) {
                                while (!fu9Var.c) {
                                    try {
                                        Object next = fu9Var.b.next();
                                        Objects.requireNonNull(next, "The iterator returned a null value");
                                        fu9Var.a.c(next);
                                        if (fu9Var.c) {
                                            break;
                                        } else {
                                            try {
                                                if (!fu9Var.b.hasNext()) {
                                                    if (!fu9Var.c) {
                                                        fu9Var.a.b();
                                                        break;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                ek8.a0(th2);
                                                fu9Var.a.onError(th2);
                                                return;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        ek8.a0(th3);
                                        fu9Var.a.onError(th3);
                                        return;
                                    }
                                }
                                break;
                            }
                        } else {
                            cw4.a(bw9Var);
                            break;
                        }
                    } catch (Throwable th4) {
                        ek8.a0(th4);
                        cw4.b(th4, bw9Var);
                        return;
                    }
                } catch (Throwable th5) {
                    ek8.a0(th5);
                    cw4.b(th5, bw9Var);
                    return;
                }
                break;
            case 5:
                ((an5) ((bjb) this.b)).f(new gu9(bw9Var));
                break;
            case 6:
                ((dhd) this.b).k(new dy7(bw9Var, 1));
                break;
            default:
                if (!hhd.f(Looper.myLooper(), Looper.getMainLooper())) {
                    bw9Var.d(new a7(1, z3d.h));
                    bw9Var.onError(new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName()));
                    break;
                } else {
                    View view = (View) this.b;
                    n9f n9fVar = new n9f(view, bw9Var);
                    bw9Var.d(n9fVar);
                    view.setOnClickListener(n9fVar);
                    break;
                }
        }
    }
}
