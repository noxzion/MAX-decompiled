package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ys1 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ys1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                break;
            case 1:
                p7e p7eVar = (p7e) this.b;
                p7eVar.k(cameraCaptureSession);
                p7eVar.a((q7e) p7eVar);
                break;
            default:
                super.onActive(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onCaptureQueueEmpty(cameraCaptureSession);
                }
                break;
            case 1:
                p7e p7eVar = (p7e) this.b;
                p7eVar.k(cameraCaptureSession);
                p7eVar.b((q7e) p7eVar);
                break;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                break;
            case 1:
                p7e p7eVar = (p7e) this.b;
                p7eVar.k(cameraCaptureSession);
                p7eVar.c(p7eVar);
                break;
            default:
                super.onClosed(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        sn1 sn1Var;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((p7e) this.b).k(cameraCaptureSession);
                    p7e p7eVar = (p7e) this.b;
                    p7eVar.d(p7eVar);
                    synchronized (((p7e) this.b).a) {
                        e07.o(((p7e) this.b).h, "OpenCaptureSession completer should not null");
                        p7e p7eVar2 = (p7e) this.b;
                        sn1Var = p7eVar2.h;
                        p7eVar2.h = null;
                    }
                    sn1Var.d(new IllegalStateException("onConfigureFailed"));
                    return;
                } catch (Throwable th) {
                    synchronized (((p7e) this.b).a) {
                        e07.o(((p7e) this.b).h, "OpenCaptureSession completer should not null");
                        p7e p7eVar3 = (p7e) this.b;
                        sn1 sn1Var2 = p7eVar3.h;
                        p7eVar3.h = null;
                        sn1Var2.d(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        sn1 sn1Var;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((p7e) this.b).k(cameraCaptureSession);
                    p7e p7eVar = (p7e) this.b;
                    p7eVar.e((q7e) p7eVar);
                    synchronized (((p7e) this.b).a) {
                        e07.o(((p7e) this.b).h, "OpenCaptureSession completer should not null");
                        p7e p7eVar2 = (p7e) this.b;
                        sn1Var = p7eVar2.h;
                        p7eVar2.h = null;
                    }
                    sn1Var.b(null);
                    return;
                } catch (Throwable th) {
                    synchronized (((p7e) this.b).a) {
                        e07.o(((p7e) this.b).h, "OpenCaptureSession completer should not null");
                        p7e p7eVar3 = (p7e) this.b;
                        sn1 sn1Var2 = p7eVar3.h;
                        p7eVar3.h = null;
                        sn1Var2.b(null);
                        throw th;
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    ((ewf) this.b).j = ImageWriter.newInstance(inputSurface, 1);
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                break;
            case 1:
                p7e p7eVar = (p7e) this.b;
                p7eVar.k(cameraCaptureSession);
                p7eVar.f((q7e) p7eVar);
                break;
            default:
                super.onReady(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onSurfacePrepared(cameraCaptureSession, surface);
                }
                break;
            case 1:
                p7e p7eVar = (p7e) this.b;
                p7eVar.k(cameraCaptureSession);
                p7eVar.h((q7e) p7eVar, surface);
                break;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                break;
        }
    }

    public ys1(List list) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof zs1)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }
}
