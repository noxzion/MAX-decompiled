package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class er1 extends CameraDevice.StateCallback {
    public final /* synthetic */ sn1 a;
    public final /* synthetic */ lr1 b;

    public er1(lr1 lr1Var, sn1 sn1Var) {
        this.b = lr1Var;
        this.a = sn1Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.b.toString();
        this.a.b(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.b.toString();
        this.a.b(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        this.b.toString();
        this.a.b(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        lr1 lr1Var = this.b;
        lr1Var.toString();
        ww1 ww1Var = new ww1(lr1Var.T0, new xe6(Collections.emptyList()), false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        cs6 cs6Var = new cs6(surface);
        ct0.A(cs6Var.e).c(new dr1(surface, 0, surfaceTexture), pa2.j());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        fc9 fc9VarC = fc9.c();
        ArrayList arrayList = new ArrayList();
        nc9 nc9VarA = nc9.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        zq4 zq4Var = zq4.d;
        pb5 pb5VarA = ra0.a(cs6Var);
        pb5VarA.Y = zq4Var;
        linkedHashSet.add(pb5VarA.a());
        lr1Var.toString();
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        hga hgaVarA = hga.a(fc9VarC);
        ArrayList arrayList10 = new ArrayList(arrayList);
        s9e s9eVar = s9e.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = nc9VarA.a;
        for (Iterator it = map.keySet().iterator(); it.hasNext(); it = it) {
            String str = (String) it.next();
            arrayMap.put(str, map.get(str));
        }
        c2d c2dVar = new c2d(arrayList5, arrayList6, arrayList7, arrayList8, new pw1(arrayList9, hgaVarA, 1, false, arrayList10, false, new s9e(arrayMap), null), null, null, 0, null);
        s39 s39Var = lr1Var.N0;
        j36 j36VarA = j36.a(hwf.f(new n36(ww1Var.l(c2dVar, cameraDevice, new q7e((xe6) s39Var.e, (xe6) s39Var.f, (s30) s39Var.d, (Executor) s39Var.a, (ScheduledExecutorService) s39Var.b, (Handler) s39Var.c)), 0)));
        j9 j9Var = new j9(ww1Var, 10, cs6Var);
        j36VarA.getClass();
        ryc rycVar = lr1Var.c;
        oy1 oy1VarN = ct0.N(j36VarA, j9Var, rycVar);
        Objects.requireNonNull(cameraDevice);
        oy1VarN.c(new b(27, cameraDevice), rycVar);
    }
}
