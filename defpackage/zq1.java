package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageWriter;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Size;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class zq1 implements ot1 {
    public final xq1 b;
    public final Executor c;
    public final Object d = new Object();
    public final et1 e;
    public final nfc f;
    public final y1d g;
    public final bp5 h;
    public final pd i;
    public final ene j;
    public final ud k;
    public final ewf l;
    public final ew0 m;
    public final w30 n;
    public final s5c o;
    public int p;
    public aq6 q;
    public volatile boolean r;
    public volatile int s;
    public final nfc t;
    public final kp0 u;
    public final AtomicLong v;
    public volatile ch7 w;
    public int x;
    public long y;
    public final wq1 z;

    public zq1(et1 et1Var, vd6 vd6Var, ryc rycVar, nfc nfcVar, xe6 xe6Var) {
        y1d y1dVar = new y1d();
        this.g = y1dVar;
        this.p = 0;
        this.r = false;
        this.s = 2;
        this.v = new AtomicLong(0L);
        this.w = as6.c;
        this.x = 1;
        this.y = 0L;
        wq1 wq1Var = new wq1();
        wq1Var.b = new HashSet();
        wq1Var.c = new ArrayMap();
        this.z = wq1Var;
        this.e = et1Var;
        this.f = nfcVar;
        this.c = rycVar;
        this.o = new s5c(rycVar);
        xq1 xq1Var = new xq1(rycVar);
        this.b = xq1Var;
        y1dVar.b.c = this.x;
        y1dVar.b.b(new ow1(xq1Var));
        y1dVar.b.b(wq1Var);
        this.k = new ud(this, rycVar);
        this.h = new bp5(this, vd6Var, rycVar, xe6Var);
        pd pdVar = new pd();
        pdVar.a = false;
        tvf tvfVar = new tvf(pdVar);
        pdVar.b = this;
        pdVar.c = rycVar;
        uvf uvfVarB = pd.b(et1Var);
        pdVar.Y = uvfVarB;
        zvf zvfVar = new zvf(uvfVarB.b(), uvfVarB.c());
        pdVar.o = zvfVar;
        zvfVar.f(1.0f);
        pdVar.X = new vb9(r90.e(zvfVar));
        p(tvfVar);
        this.i = pdVar;
        this.j = new ene(this, et1Var, rycVar);
        this.l = new ewf(et1Var);
        this.t = new nfc(xe6Var);
        this.u = new kp0(xe6Var, 2);
        this.m = new ew0(this, rycVar);
        this.n = new w30(this, et1Var, xe6Var, rycVar, vd6Var);
    }

    public static int t(et1 et1Var, int i) {
        int[] iArr = (int[]) et1Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return w(i, iArr) ? i : w(1, iArr) ? 1 : 0;
    }

    public static boolean w(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean x(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof s9e) && (l = (Long) ((s9e) tag).a.get("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    public final long A() {
        this.y = this.v.getAndIncrement();
        ((lr1) this.f.b).K();
        return this.y;
    }

    @Override // defpackage.ot1
    public final void a() {
        s5c s5cVar = this.o;
        s5cVar.getClass();
        ((Executor) s5cVar.b).execute(new z8f(s5cVar, 0));
    }

    @Override // defpackage.ot1
    public final ch7 b(float f) {
        ch7 as6Var;
        r90 r90VarE;
        if (!v()) {
            return new as6(1, new CameraControl$OperationCanceledException("Camera is not active."));
        }
        pd pdVar = this.i;
        synchronized (((zvf) pdVar.o)) {
            try {
                ((zvf) pdVar.o).e(f);
                r90VarE = r90.e((zvf) pdVar.o);
            } catch (IllegalArgumentException e) {
                as6Var = new as6(1, e);
            }
        }
        pdVar.h(r90VarE);
        as6Var = hwf.f(new rvf(pdVar, r90VarE, 1));
        return ct0.A(as6Var);
    }

    @Override // defpackage.ot1
    public final void c(ia3 ia3Var) {
        ew0 ew0Var = this.m;
        mv4 mv4VarP = lv1.q(ia3Var).p();
        synchronized (ew0Var.X) {
            mv4 mv4Var = (mv4) ew0Var.Z;
            mv4Var.getClass();
            ha3 ha3Var = ha3.o;
            for (z80 z80Var : mv4VarP.f()) {
                ((fc9) mv4Var.b).g(z80Var, ha3Var, mv4VarP.h(z80Var));
            }
        }
        ct0.A(hwf.f(new rq1(ew0Var, 0))).c(new lc(5), pa2.j());
    }

    @Override // defpackage.ot1
    public final ch7 d(float f) {
        ch7 as6Var;
        r90 r90VarE;
        if (!v()) {
            return new as6(1, new CameraControl$OperationCanceledException("Camera is not active."));
        }
        pd pdVar = this.i;
        synchronized (((zvf) pdVar.o)) {
            try {
                ((zvf) pdVar.o).f(f);
                r90VarE = r90.e((zvf) pdVar.o);
            } catch (IllegalArgumentException e) {
                as6Var = new as6(1, e);
            }
        }
        pdVar.h(r90VarE);
        as6Var = hwf.f(new rvf(pdVar, r90VarE, 0));
        return ct0.A(as6Var);
    }

    @Override // defpackage.ot1
    public final Rect e() {
        Rect rect = (Rect) this.e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // defpackage.ot1
    public final void f(int i) {
        if (v()) {
            this.s = i;
            ewf ewfVar = this.l;
            boolean z = true;
            if (this.s != 1 && this.s != 0) {
                z = false;
            }
            ewfVar.d = z;
            this.w = ct0.A(hwf.f(new rgc(22, this)));
        }
    }

    @Override // defpackage.ot1
    public final void g(aq6 aq6Var) {
        this.q = aq6Var;
    }

    @Override // defpackage.ot1
    public final ch7 h(ws4 ws4Var) {
        if (!v()) {
            return new as6(1, new CameraControl$OperationCanceledException("Camera is not active."));
        }
        bp5 bp5Var = this.h;
        bp5Var.getClass();
        return ct0.A(hwf.f(new b52(bp5Var, ws4Var)));
    }

    @Override // defpackage.ot1
    public final ch7 i(final ArrayList arrayList, final int i, final int i2) {
        if (!v()) {
            return new as6(1, new CameraControl$OperationCanceledException("Camera is not active."));
        }
        final int i3 = this.s;
        j36 j36VarA = j36.a(ct0.A(this.w));
        au auVar = new au() { // from class: uq1
            @Override // defpackage.au
            public final ch7 apply(Object obj) {
                w30 w30Var = this.a.n;
                int i4 = i2;
                int i5 = i;
                int i6 = i3;
                yr1 yr1VarE = w30Var.e(i5, i6, i4);
                j36 j36VarA2 = j36.a(yr1VarE.a(i6));
                ph0 ph0Var = new ph0(yr1VarE, (ArrayList) arrayList, i6, 1);
                j36VarA2.getClass();
                Executor executor = yr1VarE.b;
                oy1 oy1VarN = ct0.N(j36VarA2, ph0Var, executor);
                oy1VarN.c(new b(29, yr1VarE), executor);
                return ct0.A(oy1VarN);
            }
        };
        Executor executor = this.c;
        j36VarA.getClass();
        return ct0.N(j36VarA, auVar, executor);
    }

    @Override // defpackage.ot1
    public final void j(y1d y1dVar) throws Exception {
        HashMap map;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        ewf ewfVar = this.l;
        et1 et1Var = ewfVar.a;
        while (true) {
            fwf fwfVar = ewfVar.b;
            if (fwfVar.g()) {
                break;
            } else {
                ((lr6) fwfVar.d()).close();
            }
        }
        cs6 cs6Var = ewfVar.i;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (cs6Var != null) {
            yic yicVar = ewfVar.g;
            if (yicVar != null) {
                ct0.A(cs6Var.e).c(new rw1(yicVar, 2), pa2.A());
                ewfVar.g = null;
            }
            cs6Var.a();
            ewfVar.i = null;
        }
        ImageWriter imageWriter = ewfVar.j;
        if (imageWriter != null) {
            imageWriter.close();
            ewfVar.j = null;
        }
        boolean z = ewfVar.c;
        w30 w30Var = y1dVar.b;
        if (z) {
            w30Var.c = 1;
            return;
        }
        if (ewfVar.f) {
            w30Var.c = 1;
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) et1Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            e.getMessage();
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            map = new HashMap();
        } else {
            map = new HashMap();
            for (int i : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new d63(true));
                    map.put(Integer.valueOf(i), inputSizes[0]);
                }
            }
        }
        if (ewfVar.e && !map.isEmpty() && map.containsKey(34) && (streamConfigurationMap = (StreamConfigurationMap) et1Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) != null) {
            for (int i2 : validOutputFormatsForInput) {
                if (i2 == 256) {
                    Size size = (Size) map.get(34);
                    d39 d39Var = new d39(size.getWidth(), size.getHeight(), 34, 9);
                    ewfVar.h = d39Var.b;
                    ewfVar.g = new yic(d39Var);
                    d39Var.j(new xle(22, ewfVar), pa2.u());
                    cs6 cs6Var2 = new cs6(ewfVar.g.getSurface(), new Size(ewfVar.g.getWidth(), ewfVar.g.getHeight()), 34);
                    ewfVar.i = cs6Var2;
                    yic yicVar2 = ewfVar.g;
                    ch7 ch7VarA = ct0.A(cs6Var2.e);
                    Objects.requireNonNull(yicVar2);
                    ch7VarA.c(new rw1(yicVar2, 2), pa2.A());
                    y1dVar.b(ewfVar.i, zq4.d, -1);
                    sw1 sw1Var = ewfVar.h;
                    w30Var.b(sw1Var);
                    ArrayList arrayList = y1dVar.e;
                    if (!arrayList.contains(sw1Var)) {
                        arrayList.add(sw1Var);
                    }
                    ys1 ys1Var = new ys1(2, ewfVar);
                    ArrayList arrayList2 = y1dVar.d;
                    if (!arrayList2.contains(ys1Var)) {
                        arrayList2.add(ys1Var);
                    }
                    y1dVar.g = new InputConfiguration(ewfVar.g.getWidth(), ewfVar.g.getHeight(), ewfVar.g.f());
                    return;
                }
            }
        }
        w30Var.c = 1;
    }

    @Override // defpackage.ot1
    public final ch7 k(boolean z) {
        ch7 ch7VarF;
        if (!v()) {
            return new as6(1, new CameraControl$OperationCanceledException("Camera is not active."));
        }
        ene eneVar = this.j;
        if (eneVar.c) {
            ene.b(eneVar.b, Integer.valueOf(z ? 1 : 0));
            ch7VarF = hwf.f(new eb4(eneVar, z, 5));
        } else {
            ch7VarF = new as6(1, new IllegalStateException("No flash unit"));
        }
        return ct0.A(ch7VarF);
    }

    @Override // defpackage.ot1
    public final ch7 l(int i, int i2) {
        if (!v()) {
            return new as6(1, new CameraControl$OperationCanceledException("Camera is not active."));
        }
        int i3 = this.s;
        j36 j36VarA = j36.a(ct0.A(this.w));
        vq1 vq1Var = new vq1(this, i, i3, i2);
        Executor executor = this.c;
        j36VarA.getClass();
        return ct0.N(j36VarA, vq1Var, executor);
    }

    @Override // defpackage.ot1
    public final ia3 m() {
        js1 js1Var;
        ew0 ew0Var = this.m;
        synchronized (ew0Var.X) {
            mv4 mv4Var = (mv4) ew0Var.Z;
            mv4Var.getClass();
            js1Var = new js1(7, hga.a((fc9) mv4Var.b));
        }
        return js1Var;
    }

    @Override // defpackage.ot1
    public final void n() {
        ew0 ew0Var = this.m;
        synchronized (ew0Var.X) {
            ew0Var.Z = new mv4(6);
        }
        ct0.A(hwf.f(new rq1(ew0Var, 1))).c(new lc(5), pa2.j());
    }

    @Override // defpackage.ot1
    public final void o() {
        s5c s5cVar = this.o;
        s5cVar.getClass();
        ((Executor) s5cVar.b).execute(new z8f(s5cVar, 1));
    }

    public final void p(yq1 yq1Var) {
        ((HashSet) this.b.b).add(yq1Var);
    }

    public final void q() {
        synchronized (this.d) {
            try {
                int i = this.p;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.p = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(boolean z) {
        this.r = z;
        if (!z) {
            w30 w30Var = new w30();
            w30Var.c = this.x;
            w30Var.b = true;
            fc9 fc9VarC = fc9.c();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            fc9VarC.j(js1.Q(key), Integer.valueOf(t(this.e, 1)));
            fc9VarC.j(js1.Q(CaptureRequest.FLASH_MODE), 0);
            w30Var.c(new js1(7, hga.a(fc9VarC)));
            z(Collections.singletonList(w30Var.d()));
        }
        A();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.c2d s() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq1.s():c2d");
    }

    public final int u(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (w(i, iArr)) {
            return i;
        }
        if (w(4, iArr)) {
            return 4;
        }
        return w(1, iArr) ? 1 : 0;
    }

    public final boolean v() {
        int i;
        synchronized (this.d) {
            i = this.p;
        }
        return i > 0;
    }

    public final void y(boolean z) {
        r90 r90VarE;
        bp5 bp5Var = this.h;
        if (z != bp5Var.d) {
            bp5Var.d = z;
            if (!bp5Var.d) {
                bp5Var.b();
            }
        }
        pd pdVar = this.i;
        if (pdVar.a != z) {
            pdVar.a = z;
            if (!z) {
                synchronized (((zvf) pdVar.o)) {
                    ((zvf) pdVar.o).f(1.0f);
                    r90VarE = r90.e((zvf) pdVar.o);
                }
                pdVar.h(r90VarE);
                ((uvf) pdVar.Y).l();
                ((zq1) pdVar.b).A();
            }
        }
        ene eneVar = this.j;
        if (eneVar.e != z) {
            eneVar.e = z;
            if (!z) {
                if (eneVar.g) {
                    eneVar.g = false;
                    eneVar.a.r(false);
                    ene.b(eneVar.b, 0);
                }
                sn1 sn1Var = eneVar.f;
                if (sn1Var != null) {
                    sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
                    eneVar.f = null;
                }
            }
        }
        ud udVar = this.k;
        if (z != udVar.b) {
            udVar.b = z;
            if (!z) {
                og0 og0Var = (og0) udVar.c;
                synchronized (og0Var.c) {
                    og0Var.b = 0;
                }
            }
        }
        ew0 ew0Var = this.m;
        ew0Var.getClass();
        ((Executor) ew0Var.o).execute(new t50(ew0Var, z, 6));
        if (z) {
            return;
        }
        this.q = null;
        ((AtomicInteger) this.o.c).set(0);
    }

    public final void z(List list) {
        int iC;
        int iB;
        ws1 ws1Var;
        nfc nfcVar = this.f;
        nfcVar.getClass();
        list.getClass();
        lr1 lr1Var = (lr1) nfcVar.b;
        lr1Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pw1 pw1Var = (pw1) it.next();
            HashSet hashSet = new HashSet();
            fc9.c();
            ArrayList arrayList2 = new ArrayList();
            nc9.a();
            hashSet.addAll(pw1Var.a);
            fc9 fc9VarE = fc9.e(pw1Var.b);
            arrayList2.addAll(pw1Var.e);
            ArrayMap arrayMap = new ArrayMap();
            s9e s9eVar = pw1Var.g;
            for (String str : s9eVar.a.keySet()) {
                arrayMap.put(str, s9eVar.a.get(str));
            }
            nc9 nc9Var = new nc9(arrayMap);
            ws1 ws1Var2 = (pw1Var.c != 5 || (ws1Var = pw1Var.h) == null) ? null : ws1Var;
            if (Collections.unmodifiableList(pw1Var.a).isEmpty() && pw1Var.f) {
                if (hashSet.isEmpty()) {
                    x3a x3aVar = lr1Var.a;
                    x3aVar.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : ((LinkedHashMap) x3aVar.b).entrySet()) {
                        nye nyeVar = (nye) entry.getValue();
                        if (nyeVar.f && nyeVar.e) {
                            arrayList3.add(((nye) entry.getValue()).a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        pw1 pw1Var2 = ((c2d) it2.next()).g;
                        List listUnmodifiableList = Collections.unmodifiableList(pw1Var2.a);
                        if (!listUnmodifiableList.isEmpty()) {
                            if (pw1Var2.b() != 0 && (iB = pw1Var2.b()) != 0) {
                                fc9VarE.j(pye.t0, Integer.valueOf(iB));
                            }
                            if (pw1Var2.c() != 0 && (iC = pw1Var2.c()) != 0) {
                                fc9VarE.j(pye.u0, Integer.valueOf(iC));
                            }
                            Iterator it3 = listUnmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((xc4) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            hga hgaVarA = hga.a(fc9VarE);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            s9e s9eVar2 = s9e.b;
            ArrayMap arrayMap2 = new ArrayMap();
            Map map = nc9Var.a;
            for (String str2 : map.keySet()) {
                arrayMap2.put(str2, map.get(str2));
            }
            arrayList.add(new pw1(arrayList4, hgaVarA, pw1Var.c, pw1Var.d, arrayList5, pw1Var.f, new s9e(arrayMap2), ws1Var2));
        }
        lr1Var.toString();
        lr1Var.A0.j(arrayList);
    }
}
