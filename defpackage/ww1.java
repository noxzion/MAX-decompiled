package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ww1 {
    public p7e d;
    public p7e e;
    public c2d f;
    public int i;
    public vn1 j;
    public sn1 k;
    public final pb8 o;
    public final mod p;
    public final kp0 q;
    public final boolean r;
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();
    public final HashMap g = new HashMap();
    public List h = Collections.emptyList();
    public Map l = new HashMap();
    public final ga3 m = new ga3(5);
    public final ga3 n = new ga3(7);
    public final vw1 c = new vw1(this);

    public ww1(mod modVar, xe6 xe6Var, boolean z) {
        this.i = 1;
        this.i = 2;
        this.p = modVar;
        this.o = new pb8(xe6Var.i(CaptureNoResponseQuirk.class));
        this.q = new kp0(xe6Var, 6);
        this.r = z;
    }

    public static pr1 b(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback pr1Var;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ps1 ps1Var = (ps1) it.next();
            if (ps1Var == null) {
                pr1Var = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                ez3.f0(ps1Var, arrayList2);
                pr1Var = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new pr1(arrayList2);
            }
            arrayList.add(pr1Var);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new pr1(arrayList);
    }

    public static HashMap c(HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (ra0 ra0Var : (List) map.get(num)) {
                x3 x3VarA = SurfaceUtil.a((Surface) map2.get(ra0Var.a));
                if (i == 0) {
                    i = x3VarA.a;
                }
                p20.q();
                int i2 = x3VarA.b;
                int i3 = x3VarA.c;
                String str = ra0Var.c;
                Objects.requireNonNull(str);
                arrayList.add(p20.c(i2, i3, str));
            }
            if (i == 0 || arrayList.isEmpty()) {
                arrayList.size();
            } else {
                List list = null;
                try {
                    list = (List) OutputConfiguration.class.getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, arrayList, Integer.valueOf(i));
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    e.getMessage();
                }
                if (list != null) {
                    for (ra0 ra0Var2 : (List) map.get(num)) {
                        OutputConfiguration outputConfiguration = (OutputConfiguration) list.remove(0);
                        outputConfiguration.addSurface((Surface) map2.get(ra0Var2.a));
                        map3.put(ra0Var2, new fha(outputConfiguration));
                    }
                }
            }
        }
        return map3;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fha fhaVar = (fha) it.next();
            if (!arrayList2.contains(fhaVar.a.d())) {
                arrayList2.add(fhaVar.a.d());
                arrayList3.add(fhaVar);
            }
        }
        return arrayList3;
    }

    public static HashMap g(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ra0 ra0Var = (ra0) it.next();
            if (ra0Var.e > 0 && ra0Var.b.isEmpty()) {
                int i = ra0Var.e;
                List arrayList2 = (List) map.get(Integer.valueOf(i));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(Integer.valueOf(i), arrayList2);
                }
                arrayList2.add(ra0Var);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    public final void a() {
        synchronized (this.a) {
            try {
                int iT = hr1.t(this.i);
                if (iT == 0) {
                    throw new IllegalStateException("close() should not be possible in state: ".concat(rf0.s(this.i)));
                }
                if (iT == 1) {
                    this.i = 8;
                } else if (iT == 2) {
                    e07.o(this.d, "The Opener shouldn't null in state:".concat(rf0.s(this.i)));
                    this.d.p();
                    this.i = 8;
                } else if (iT == 3 || iT == 4) {
                    e07.o(this.d, "The Opener shouldn't null in state:".concat(rf0.s(this.i)));
                    this.d.p();
                    this.i = 6;
                    this.o.d();
                    this.f = null;
                }
            } finally {
            }
        }
    }

    public final void d() {
        if (this.i == 8) {
            return;
        }
        this.i = 8;
        this.e = null;
        sn1 sn1Var = this.k;
        if (sn1Var != null) {
            sn1Var.b(null);
            this.k = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.fha e(defpackage.ra0 r6, java.util.HashMap r7, java.lang.String r8) {
        /*
            r5 = this;
            xc4 r0 = r6.a
            java.lang.Object r0 = r7.get(r0)
            android.view.Surface r0 = (android.view.Surface) r0
            java.lang.String r1 = "Surface in OutputConfig not found in configuredSurfaceMap."
            defpackage.e07.o(r0, r1)
            fha r2 = new fha
            int r3 = r6.e
            r2.<init>(r3, r0)
            hha r0 = r2.a
            if (r8 == 0) goto L1c
            r0.g(r8)
            goto L21
        L1c:
            java.lang.String r8 = r6.c
            r0.g(r8)
        L21:
            r8 = 1
            int r3 = r6.d
            if (r3 != 0) goto L2a
            r0.f(r8)
            goto L30
        L2a:
            if (r3 != r8) goto L30
            r3 = 2
            r0.f(r3)
        L30:
            java.util.List r3 = r6.b
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L58
            r0.b()
            java.util.Iterator r3 = r3.iterator()
        L3f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L58
            java.lang.Object r4 = r3.next()
            xc4 r4 = (defpackage.xc4) r4
            java.lang.Object r4 = r7.get(r4)
            android.view.Surface r4 = (android.view.Surface) r4
            defpackage.e07.o(r4, r1)
            r0.a(r4)
            goto L3f
        L58:
            int r7 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r7 < r1) goto L87
            mod r5 = r5.p
            r5.getClass()
            if (r7 < r1) goto L66
            goto L67
        L66:
            r8 = 0
        L67:
            java.lang.String r7 = "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher."
            defpackage.e07.p(r7, r8)
            java.lang.Object r5 = r5.b
            dr4 r5 = (defpackage.dr4) r5
            android.hardware.camera2.params.DynamicRangeProfiles r5 = r5.b()
            if (r5 == 0) goto L87
            zq4 r6 = r6.f
            java.lang.Long r5 = defpackage.ar4.a(r6, r5)
            if (r5 != 0) goto L82
            java.util.Objects.toString(r6)
            goto L87
        L82:
            long r5 = r5.longValue()
            goto L89
        L87:
            r5 = 1
        L89:
            r0.e(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww1.e(ra0, java.util.HashMap, java.lang.String):fha");
    }

    public final boolean h() {
        boolean z;
        synchronized (this.a) {
            int i = this.i;
            z = i == 5 || i == 4;
        }
        return z;
    }

    public final void i(List list) {
        ws1 ws1Var;
        synchronized (this.a) {
            try {
                if (this.i != 5) {
                    return;
                }
                if (list.isEmpty()) {
                    return;
                }
                try {
                    xq1 xq1Var = new xq1(1);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        pw1 pw1Var = (pw1) it.next();
                        if (!Collections.unmodifiableList(pw1Var.a).isEmpty()) {
                            Iterator it2 = Collections.unmodifiableList(pw1Var.a).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    xc4 xc4Var = (xc4) it2.next();
                                    if (!this.g.containsKey(xc4Var)) {
                                        Objects.toString(xc4Var);
                                        break;
                                    }
                                } else {
                                    if (pw1Var.c == 2) {
                                        z = true;
                                    }
                                    w30 w30Var = new w30(pw1Var);
                                    if (pw1Var.c == 5 && (ws1Var = pw1Var.h) != null) {
                                        w30Var.h = ws1Var;
                                    }
                                    c2d c2dVar = this.f;
                                    if (c2dVar != null) {
                                        w30Var.c(c2dVar.g.b);
                                    }
                                    w30Var.c(pw1Var.b);
                                    pw1 pw1VarD = w30Var.d();
                                    p7e p7eVar = this.e;
                                    p7eVar.f.getClass();
                                    CaptureRequest captureRequestD = r1g.d(pw1VarD, ((CameraCaptureSession) ((b2b) p7eVar.f.b).b).getDevice(), this.g, false, this.q);
                                    if (captureRequestD == null) {
                                        return;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it3 = pw1Var.e.iterator();
                                    while (it3.hasNext()) {
                                        ez3.f0((ps1) it3.next(), arrayList2);
                                    }
                                    xq1Var.a(captureRequestD, arrayList2);
                                    arrayList.add(captureRequestD);
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        if (this.m.i(arrayList, z)) {
                            p7e p7eVar2 = this.e;
                            e07.o(p7eVar2.f, "Need to call openCaptureSession before using this API.");
                            ((CameraCaptureSession) ((b2b) p7eVar2.f.b).b).stopRepeating();
                            xq1Var.c = new uw1(this);
                        }
                        if (this.n.f(arrayList, z)) {
                            xq1Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new pr1(this)));
                        }
                        this.e.i(arrayList, xq1Var);
                    }
                } catch (CameraAccessException e) {
                    e.getMessage();
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(List list) {
        synchronized (this.a) {
            try {
                switch (hr1.t(this.i)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(rf0.s(this.i)));
                    case 1:
                    case 2:
                    case 3:
                        this.b.addAll(list);
                        break;
                    case 4:
                        this.b.addAll(list);
                        this.o.c().c(new ds1(6, this), pa2.j());
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } finally {
            }
        }
    }

    public final void k(c2d c2dVar) {
        synchronized (this.a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (c2dVar == null) {
                return;
            }
            if (this.i != 5) {
                return;
            }
            pw1 pw1Var = c2dVar.g;
            if (Collections.unmodifiableList(pw1Var.a).isEmpty()) {
                try {
                    p7e p7eVar = this.e;
                    e07.o(p7eVar.f, "Need to call openCaptureSession before using this API.");
                    ((CameraCaptureSession) ((b2b) p7eVar.f.b).b).stopRepeating();
                } catch (CameraAccessException e) {
                    e.getMessage();
                    Thread.dumpStack();
                }
                return;
            }
            try {
                p7e p7eVar2 = this.e;
                p7eVar2.f.getClass();
                CaptureRequest captureRequestD = r1g.d(pw1Var, ((CameraCaptureSession) ((b2b) p7eVar2.f.b).b).getDevice(), this.g, true, this.q);
                if (captureRequestD == null) {
                    return;
                }
                this.e.n(captureRequestD, this.o.a(b(pw1Var.e, new CameraCaptureSession.CaptureCallback[0])));
                return;
            } catch (CameraAccessException e2) {
                e2.getMessage();
                Thread.dumpStack();
                return;
            }
            throw th;
        }
    }

    public final ch7 l(c2d c2dVar, CameraDevice cameraDevice, p7e p7eVar) {
        synchronized (this.a) {
            try {
                if (hr1.t(this.i) != 1) {
                    return new as6(1, new IllegalStateException("open() should not allow the state: ".concat(rf0.s(this.i))));
                }
                this.i = 3;
                ArrayList arrayList = new ArrayList(c2dVar.b());
                this.h = arrayList;
                this.d = p7eVar;
                j36 j36VarA = j36.a(p7eVar.o(arrayList));
                xz xzVar = new xz(this, c2dVar, cameraDevice, 2);
                Executor executor = this.d.c;
                j36VarA.getClass();
                oy1 oy1VarN = ct0.N(j36VarA, xzVar, executor);
                ct0.a(oy1VarN, new ea6(7, this), this.d.c);
                return ct0.A(oy1VarN);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0009, B:5:0x000f, B:23:0x006b, B:7:0x0013, B:9:0x0017, B:12:0x001d, B:14:0x003c, B:15:0x0040, B:17:0x0044, B:18:0x004f, B:19:0x0051, B:21:0x0053, B:22:0x0067, B:26:0x006f, B:27:0x007e), top: B:30:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0009, B:5:0x000f, B:23:0x006b, B:7:0x0013, B:9:0x0017, B:12:0x001d, B:14:0x003c, B:15:0x0040, B:17:0x0044, B:18:0x004f, B:19:0x0051, B:21:0x0053, B:22:0x0067, B:26:0x006f, B:27:0x007e), top: B:30:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ch7 m() {
        /*
            r5 = this;
            java.lang.String r0 = "release() should not be possible in state: "
            java.lang.String r1 = "The Opener shouldn't null in state:"
            java.lang.String r2 = "The Opener shouldn't null in state:"
            java.lang.Object r3 = r5.a
            monitor-enter(r3)
            int r4 = r5.i     // Catch: java.lang.Throwable -> L1b
            int r4 = defpackage.hr1.t(r4)     // Catch: java.lang.Throwable -> L1b
            switch(r4) {
                case 0: goto L6f;
                case 1: goto L67;
                case 2: goto L53;
                case 3: goto L1d;
                case 4: goto L13;
                case 5: goto L13;
                case 6: goto L40;
                default: goto L12;
            }     // Catch: java.lang.Throwable -> L1b
        L12:
            goto L6b
        L13:
            p7e r0 = r5.e     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L1d
            r0.j()     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r5 = move-exception
            goto L7f
        L1d:
            r0 = 7
            r5.i = r0     // Catch: java.lang.Throwable -> L1b
            pb8 r0 = r5.o     // Catch: java.lang.Throwable -> L1b
            r0.d()     // Catch: java.lang.Throwable -> L1b
            p7e r0 = r5.d     // Catch: java.lang.Throwable -> L1b
            int r1 = r5.i     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = defpackage.rf0.s(r1)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r2.concat(r1)     // Catch: java.lang.Throwable -> L1b
            defpackage.e07.o(r0, r1)     // Catch: java.lang.Throwable -> L1b
            p7e r0 = r5.d     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.p()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L40
            r5.d()     // Catch: java.lang.Throwable -> L1b
            goto L6b
        L40:
            vn1 r0 = r5.j     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L4f
            uw1 r0 = new uw1     // Catch: java.lang.Throwable -> L1b
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L1b
            vn1 r0 = defpackage.hwf.f(r0)     // Catch: java.lang.Throwable -> L1b
            r5.j = r0     // Catch: java.lang.Throwable -> L1b
        L4f:
            vn1 r5 = r5.j     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            return r5
        L53:
            p7e r0 = r5.d     // Catch: java.lang.Throwable -> L1b
            int r2 = r5.i     // Catch: java.lang.Throwable -> L1b
            java.lang.String r2 = defpackage.rf0.s(r2)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> L1b
            defpackage.e07.o(r0, r1)     // Catch: java.lang.Throwable -> L1b
            p7e r0 = r5.d     // Catch: java.lang.Throwable -> L1b
            r0.p()     // Catch: java.lang.Throwable -> L1b
        L67:
            r0 = 8
            r5.i = r0     // Catch: java.lang.Throwable -> L1b
        L6b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            as6 r5 = defpackage.as6.c
            return r5
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1b
            int r5 = r5.i     // Catch: java.lang.Throwable -> L1b
            java.lang.String r5 = defpackage.rf0.s(r5)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r5 = r0.concat(r5)     // Catch: java.lang.Throwable -> L1b
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L1b
            throw r1     // Catch: java.lang.Throwable -> L1b
        L7f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww1.m():ch7");
    }

    public final void n(c2d c2dVar) {
        synchronized (this.a) {
            try {
                switch (hr1.t(this.i)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(rf0.s(this.i)));
                    case 1:
                    case 2:
                    case 3:
                        this.f = c2dVar;
                        break;
                    case 4:
                        this.f = c2dVar;
                        if (c2dVar != null) {
                            if (this.g.keySet().containsAll(c2dVar.b())) {
                                k(this.f);
                                break;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } finally {
            }
        }
    }
}
