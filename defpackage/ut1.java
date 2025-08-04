package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ut1 extends CameraDevice.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public ut1(s30 s30Var) {
        this.a = 1;
        this.b = s30Var;
    }

    private final void c(CameraDevice cameraDevice) {
    }

    public void a() {
        ArrayList arrayListL;
        synchronized (((s30) this.b).b) {
            arrayListL = ((s30) this.b).l();
            ((LinkedHashSet) ((s30) this.b).X).clear();
            ((LinkedHashSet) ((s30) this.b).c).clear();
            ((LinkedHashSet) ((s30) this.b).o).clear();
        }
        Iterator it = arrayListL.iterator();
        while (it.hasNext()) {
            q7e q7eVar = (q7e) ((p7e) it.next());
            synchronized (q7eVar.a) {
                try {
                    List list = q7eVar.j;
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((xc4) it2.next()).b();
                        }
                        q7eVar.j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            q7eVar.t.d();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((s30) this.b).b) {
            linkedHashSet.addAll((LinkedHashSet) ((s30) this.b).X);
            linkedHashSet.addAll((LinkedHashSet) ((s30) this.b).c);
        }
        ((Executor) ((s30) this.b).a).execute(new ds1(7, linkedHashSet));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((s30) this.b).b) {
                    linkedHashSet.addAll((LinkedHashSet) ((s30) this.b).X);
                    linkedHashSet.addAll((LinkedHashSet) ((s30) this.b).c);
                }
                ((Executor) ((s30) this.b).a).execute(new n30(i, 6, linkedHashSet));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                break;
        }
    }

    public ut1(ArrayList arrayList) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof vt1)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }
}
