package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n83 implements xi4, yi4 {
    public mu0 a;
    public volatile boolean b;

    public static void e(mu0 mu0Var) {
        if (mu0Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : (Object[]) mu0Var.e) {
            if (obj instanceof xi4) {
                try {
                    ((xi4) obj).f();
                } catch (Throwable th) {
                    ek8.a0(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw i15.f((Throwable) arrayList.get(0));
        }
    }

    @Override // defpackage.yi4
    public final boolean a(xi4 xi4Var) {
        Objects.requireNonNull(xi4Var, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        mu0 mu0Var = this.a;
                        if (mu0Var == null) {
                            mu0Var = new mu0();
                            this.a = mu0Var;
                        }
                        mu0Var.a(xi4Var);
                        return true;
                    }
                } finally {
                }
            }
        }
        xi4Var.f();
        return false;
    }

    @Override // defpackage.yi4
    public final boolean b(xi4 xi4Var) {
        if (!c(xi4Var)) {
            return false;
        }
        xi4Var.f();
        return true;
    }

    @Override // defpackage.yi4
    public final boolean c(xi4 xi4Var) {
        Object obj;
        Objects.requireNonNull(xi4Var, "disposable is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                mu0 mu0Var = this.a;
                if (mu0Var != null) {
                    Object[] objArr = (Object[]) mu0Var.e;
                    int i = mu0Var.b;
                    int iHashCode = xi4Var.hashCode() * (-1640531527);
                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                    Object obj2 = objArr[i2];
                    if (obj2 != null) {
                        if (obj2.equals(xi4Var)) {
                            mu0Var.d(i2, i, objArr);
                        } else {
                            do {
                                i2 = (i2 + 1) & i;
                                obj = objArr[i2];
                                if (obj == null) {
                                }
                            } while (!obj.equals(xi4Var));
                            mu0Var.d(i2, i, objArr);
                        }
                        return true;
                    }
                }
                return false;
            } finally {
            }
        }
    }

    public final void d() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                mu0 mu0Var = this.a;
                this.a = null;
                e(mu0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                mu0 mu0Var = this.a;
                this.a = null;
                e(mu0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b;
    }
}
