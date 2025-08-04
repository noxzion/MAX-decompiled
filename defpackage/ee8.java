package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final /* synthetic */ class ee8 implements le8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ le8 b;

    public /* synthetic */ ee8(le8 le8Var, int i) {
        this.a = i;
        this.b = le8Var;
    }

    @Override // defpackage.le8
    public final Object h(cd8 cd8Var, final ic8 ic8Var, final int i) {
        switch (this.a) {
            case 0:
                hr1.r(cd8Var);
                final int i2 = 0;
                me8.I0(null, ic8Var, i, this.b, new nf3() { // from class: fe8
                    @Override // defpackage.nf3, defpackage.of3
                    public final void accept(Object obj) {
                        gb7 gb7Var;
                        p2d p2dVar;
                        int i3 = i;
                        ic8 ic8Var2 = ic8Var;
                        switch (i2) {
                            case 0:
                                try {
                                    gb7Var = (gb7) ((ch7) obj).get();
                                    oyb.h(gb7Var, "LibraryResult must not be null");
                                } catch (InterruptedException | ExecutionException e) {
                                    ez3.k0("Library operation failed", e);
                                    String str = gb7.g;
                                    f2d f2dVar = new f2d("no error message provided", -1, Bundle.EMPTY);
                                    gb7Var = new gb7(f2dVar.a, SystemClock.elapsedRealtime(), null, f2dVar, null, 4);
                                } catch (CancellationException e2) {
                                    ez3.k0("Library operation cancelled", e2);
                                    String str2 = gb7.g;
                                    f2d f2dVar2 = new f2d("no error message provided", 1, Bundle.EMPTY);
                                    gb7Var = new gb7(f2dVar2.a, SystemClock.elapsedRealtime(), null, f2dVar2, null, 4);
                                }
                                try {
                                    hc8 hc8Var = ic8Var2.d;
                                    oyb.l(hc8Var);
                                    hc8Var.f(i3, gb7Var);
                                    break;
                                } catch (RemoteException e3) {
                                    ez3.k0("Failed to send result to browser " + ic8Var2, e3);
                                    return;
                                }
                            default:
                                try {
                                    p2dVar = (p2d) ((ch7) obj).get();
                                    oyb.h(p2dVar, "SessionResult must not be null");
                                } catch (InterruptedException | ExecutionException e4) {
                                    ez3.k0("Session operation failed", e4);
                                    p2dVar = new p2d(e4.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                                } catch (CancellationException e5) {
                                    ez3.k0("Session operation cancelled", e5);
                                    p2dVar = new p2d(1);
                                }
                                me8.M0(ic8Var2, i3, p2dVar);
                                break;
                        }
                    }
                });
                throw null;
            default:
                final int i3 = 1;
                return me8.I0(cd8Var, ic8Var, i, this.b, new nf3() { // from class: fe8
                    @Override // defpackage.nf3, defpackage.of3
                    public final void accept(Object obj) {
                        gb7 gb7Var;
                        p2d p2dVar;
                        int i32 = i;
                        ic8 ic8Var2 = ic8Var;
                        switch (i3) {
                            case 0:
                                try {
                                    gb7Var = (gb7) ((ch7) obj).get();
                                    oyb.h(gb7Var, "LibraryResult must not be null");
                                } catch (InterruptedException | ExecutionException e) {
                                    ez3.k0("Library operation failed", e);
                                    String str = gb7.g;
                                    f2d f2dVar = new f2d("no error message provided", -1, Bundle.EMPTY);
                                    gb7Var = new gb7(f2dVar.a, SystemClock.elapsedRealtime(), null, f2dVar, null, 4);
                                } catch (CancellationException e2) {
                                    ez3.k0("Library operation cancelled", e2);
                                    String str2 = gb7.g;
                                    f2d f2dVar2 = new f2d("no error message provided", 1, Bundle.EMPTY);
                                    gb7Var = new gb7(f2dVar2.a, SystemClock.elapsedRealtime(), null, f2dVar2, null, 4);
                                }
                                try {
                                    hc8 hc8Var = ic8Var2.d;
                                    oyb.l(hc8Var);
                                    hc8Var.f(i32, gb7Var);
                                    break;
                                } catch (RemoteException e3) {
                                    ez3.k0("Failed to send result to browser " + ic8Var2, e3);
                                    return;
                                }
                            default:
                                try {
                                    p2dVar = (p2d) ((ch7) obj).get();
                                    oyb.h(p2dVar, "SessionResult must not be null");
                                } catch (InterruptedException | ExecutionException e4) {
                                    ez3.k0("Session operation failed", e4);
                                    p2dVar = new p2d(e4.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                                } catch (CancellationException e5) {
                                    ez3.k0("Session operation cancelled", e5);
                                    p2dVar = new p2d(1);
                                }
                                me8.M0(ic8Var2, i32, p2dVar);
                                break;
                        }
                    }
                });
        }
    }
}
