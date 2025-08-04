package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class vw1 extends n7e {
    public final /* synthetic */ int a;
    public final Object b;

    public vw1(ww1 ww1Var) {
        this.a = 0;
        this.b = ww1Var;
    }

    private final void i(p7e p7eVar) {
    }

    @Override // defpackage.n7e
    public void a(q7e q7eVar) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onActive((CameraCaptureSession) ((b2b) q7eVar.q().b).b);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).a(q7eVar);
                }
                break;
        }
    }

    @Override // defpackage.n7e
    public void b(q7e q7eVar) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onCaptureQueueEmpty((CameraCaptureSession) ((b2b) q7eVar.q().b).b);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).b(q7eVar);
                }
                break;
        }
    }

    @Override // defpackage.n7e
    public void c(p7e p7eVar) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onClosed((CameraCaptureSession) ((b2b) p7eVar.q().b).b);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).c(p7eVar);
                }
                break;
        }
    }

    @Override // defpackage.n7e
    public final void d(p7e p7eVar) {
        switch (this.a) {
            case 0:
                synchronized (((ww1) this.b).a) {
                    try {
                        switch (hr1.t(((ww1) this.b).i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(rf0.s(((ww1) this.b).i)));
                            case 3:
                            case 5:
                            case 6:
                                ((ww1) this.b).d();
                                break;
                        }
                        int i = ((ww1) this.b).i;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) ((b2b) p7eVar.q().b).b);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).d(p7eVar);
                }
                return;
        }
    }

    @Override // defpackage.n7e
    public final void e(q7e q7eVar) {
        switch (this.a) {
            case 0:
                synchronized (((ww1) this.b).a) {
                    try {
                        switch (hr1.t(((ww1) this.b).i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(rf0.s(((ww1) this.b).i)));
                            case 3:
                                ww1 ww1Var = (ww1) this.b;
                                ww1Var.i = 5;
                                ww1Var.e = q7eVar;
                                ww1Var.k(ww1Var.f);
                                ww1 ww1Var2 = (ww1) this.b;
                                ww1Var2.o.c().c(new ds1(6, ww1Var2), pa2.j());
                                break;
                            case 5:
                                ((ww1) this.b).e = q7eVar;
                                break;
                            case 6:
                                q7eVar.j();
                                break;
                        }
                        int i = ((ww1) this.b).i;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) ((b2b) q7eVar.q().b).b);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).e(q7eVar);
                }
                return;
        }
    }

    @Override // defpackage.n7e
    public final void f(q7e q7eVar) {
        switch (this.a) {
            case 0:
                synchronized (((ww1) this.b).a) {
                    try {
                        if (hr1.t(((ww1) this.b).i) == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: ".concat(rf0.s(((ww1) this.b).i)));
                        }
                        int i = ((ww1) this.b).i;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) ((b2b) q7eVar.q().b).b);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).f(q7eVar);
                }
                return;
        }
    }

    @Override // defpackage.n7e
    public final void g(p7e p7eVar) {
        switch (this.a) {
            case 0:
                synchronized (((ww1) this.b).a) {
                    try {
                        ww1 ww1Var = (ww1) this.b;
                        if (ww1Var.i == 1) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(rf0.s(((ww1) this.b).i)));
                        }
                        ww1Var.d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).g(p7eVar);
                }
                return;
        }
    }

    @Override // defpackage.n7e
    public void h(q7e q7eVar, Surface surface) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onSurfacePrepared((CameraCaptureSession) ((b2b) q7eVar.q().b).b, surface);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((n7e) it.next()).h(q7eVar, surface);
                }
                break;
        }
    }

    public vw1(int i, List list) {
        Object ys1Var;
        this.a = i;
        switch (i) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(list);
                break;
            default:
                if (list.isEmpty()) {
                    ys1Var = new zs1();
                } else if (list.size() == 1) {
                    ys1Var = (CameraCaptureSession.StateCallback) list.get(0);
                } else {
                    ys1Var = new ys1(list);
                }
                this.b = ys1Var;
                break;
        }
    }
}
