package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.core.CameraUnavailableException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class lr1 implements hu1 {
    public ww1 A0;
    public final LinkedHashMap B0;
    public int C0;
    public final fr1 D0;
    public final ope E0;
    public final bv1 F0;
    public final boolean G0;
    public final boolean H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public s39 L0;
    public final s30 M0;
    public final s39 N0;
    public final HashSet O0;
    public ft1 P0;
    public final Object Q0;
    public boolean R0;
    public final si4 S0;
    public final mod T0;
    public final h4e U0;
    public final nu7 V0;
    public volatile int W0 = 3;
    public final b2b X;
    public final nu7 Y;
    public final zq1 Z;
    public final x3a a;
    public final ku1 b;
    public final ryc c;
    public final vd6 o;
    public final kr1 w0;
    public final or1 x0;
    public CameraDevice y0;
    public int z0;

    public lr1(Context context, ku1 ku1Var, String str, or1 or1Var, ope opeVar, bv1 bv1Var, Executor executor, Handler handler, si4 si4Var, long j) throws CameraUnavailableException {
        b2b b2bVar = new b2b(22);
        this.X = b2bVar;
        this.z0 = 0;
        new AtomicInteger(0);
        this.B0 = new LinkedHashMap();
        this.C0 = 0;
        this.I0 = false;
        this.J0 = false;
        this.K0 = true;
        this.O0 = new HashSet();
        this.P0 = it1.a;
        this.Q0 = new Object();
        this.R0 = false;
        nu7 nu7Var = new nu7();
        nu7Var.b = this;
        nu7Var.a = null;
        this.V0 = nu7Var;
        this.b = ku1Var;
        this.E0 = opeVar;
        this.F0 = bv1Var;
        vd6 vd6Var = new vd6(handler);
        this.o = vd6Var;
        ryc rycVar = new ryc(executor);
        this.c = rycVar;
        this.w0 = new kr1(this, rycVar, vd6Var, j);
        this.a = new x3a(str);
        ((vb9) b2bVar.b).i(new bi7(gu1.CLOSED));
        nu7 nu7Var2 = new nu7();
        nu7Var2.a = bv1Var;
        vb9 vb9Var = new vb9();
        nu7Var2.b = vb9Var;
        vb9Var.i(new t80(5, null));
        this.Y = nu7Var2;
        s30 s30Var = new s30();
        s30Var.b = new Object();
        s30Var.c = new LinkedHashSet();
        s30Var.o = new LinkedHashSet();
        s30Var.X = new LinkedHashSet();
        s30Var.Y = new ut1(s30Var);
        s30Var.a = rycVar;
        this.M0 = s30Var;
        this.S0 = si4Var;
        try {
            et1 et1VarA = ku1Var.a(str);
            zq1 zq1Var = new zq1(et1VarA, vd6Var, rycVar, new nfc(7, this), or1Var.j);
            this.Z = zq1Var;
            this.x0 = or1Var;
            or1Var.t(zq1Var);
            or1Var.h.m((vb9) nu7Var2.b);
            this.T0 = mod.y(et1VarA);
            this.A0 = z();
            this.N0 = new s39(rycVar, vd6Var, handler, s30Var, or1Var.j, zf4.a);
            this.G0 = or1Var.j.i(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.H0 = or1Var.j.i(LegacyCameraSurfaceCleanupQuirk.class);
            fr1 fr1Var = new fr1(this, str);
            this.D0 = fr1Var;
            u5g u5gVar = new u5g(6, this);
            synchronized (bv1Var.b) {
                e07.p("Camera is already registered: " + this, !bv1Var.e.containsKey(this));
                bv1Var.e.put(this, new zu1(rycVar, u5gVar, fr1Var));
            }
            ku1Var.a.b0(rycVar, fr1Var);
            this.U0 = new h4e(context, str, ku1Var, new xhd());
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUnavailableException(e);
        }
    }

    public static String v(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    public static String w(s39 s39Var) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        s39Var.getClass();
        sb.append(s39Var.hashCode());
        return sb.toString();
    }

    public static String x(mye myeVar) {
        return myeVar.g() + myeVar.hashCode();
    }

    public final void A(boolean z) {
        if (!z) {
            this.w0.e.b = -1L;
        }
        this.w0.a();
        this.V0.i();
        toString();
        F(8);
        try {
            ku1 ku1Var = this.b;
            ku1Var.a.Z(this.x0.a, this.c, t());
        } catch (CameraAccessExceptionCompat e) {
            e.getMessage();
            toString();
            if (e.a == 10001) {
                E(3, new u80(e, 7), true);
                return;
            }
            nu7 nu7Var = this.V0;
            if (((lr1) nu7Var.b).W0 != 8) {
                ((lr1) nu7Var.b).toString();
                return;
            }
            ((lr1) nu7Var.b).toString();
            nu7Var.i();
            ul7 ul7Var = new ul7();
            ul7Var.c = nu7Var;
            ul7Var.b = new AtomicBoolean(false);
            ul7Var.a = ((lr1) nu7Var.b).o.schedule(new gr1(ul7Var, 0), 2000L, TimeUnit.MILLISECONDS);
            nu7Var.a = ul7Var;
        } catch (SecurityException e2) {
            e2.getMessage();
            toString();
            F(7);
            this.w0.b();
        }
    }

    public final void B() {
        int i = 9;
        boolean z = false;
        e07.p(null, this.W0 == 9);
        b2d b2dVarS = this.a.s();
        if (!b2dVarS.l || !b2dVarS.k) {
            toString();
            return;
        }
        if (!this.F0.e(this.y0.getId(), this.E0.B(this.y0.getId()))) {
            int i2 = this.E0.b;
            toString();
            return;
        }
        HashMap map = new HashMap();
        Collection<c2d> collectionT = this.a.t();
        Collection collectionU = this.a.u();
        z80 z80Var = pzd.a;
        ArrayList arrayList = new ArrayList(collectionU);
        Iterator it = collectionT.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c2d c2dVar = (c2d) it.next();
            ia3 ia3Var = c2dVar.g.b;
            z80 z80Var2 = pzd.a;
            if (ia3Var.l(z80Var2) && c2dVar.b().size() != 1) {
                String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(c2dVar.b().size()));
                break;
            }
            if (c2dVar.g.b.l(z80Var2)) {
                int i3 = 0;
                for (c2d c2dVar2 : collectionT) {
                    if (((pye) arrayList.get(i3)).t() == rye.Y) {
                        e07.p("MeteringRepeating should contain a surface", !c2dVar2.b().isEmpty());
                        map.put((xc4) c2dVar2.b().get(0), 1L);
                    } else if (c2dVar2.g.b.l(z80Var2) && !c2dVar2.b().isEmpty()) {
                        map.put((xc4) c2dVar2.b().get(0), (Long) c2dVar2.g.b.h(z80Var2));
                    }
                    i3++;
                }
            }
        }
        ww1 ww1Var = this.A0;
        synchronized (ww1Var.a) {
            ww1Var.l = map;
        }
        ww1 ww1Var2 = this.A0;
        c2d c2dVarB = b2dVarS.b();
        CameraDevice cameraDevice = this.y0;
        cameraDevice.getClass();
        s39 s39Var = this.N0;
        ct0.a(ww1Var2.l(c2dVarB, cameraDevice, new q7e((xe6) s39Var.e, (xe6) s39Var.f, (s30) s39Var.d, (Executor) s39Var.a, (ScheduledExecutorService) s39Var.b, (Handler) s39Var.c)), new qe4(this, ww1Var2, z, i), this.c);
    }

    public final void C() {
        if (this.L0 != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.L0.getClass();
            sb.append(this.L0.hashCode());
            String string = sb.toString();
            x3a x3aVar = this.a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) x3aVar.b;
            if (linkedHashMap.containsKey(string)) {
                nye nyeVar = (nye) linkedHashMap.get(string);
                nyeVar.e = false;
                if (!nyeVar.f) {
                    linkedHashMap.remove(string);
                }
            }
            StringBuilder sb2 = new StringBuilder("MeteringRepeating");
            this.L0.getClass();
            sb2.append(this.L0.hashCode());
            String string2 = sb2.toString();
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) x3aVar.b;
            if (linkedHashMap2.containsKey(string2)) {
                nye nyeVar2 = (nye) linkedHashMap2.get(string2);
                nyeVar2.f = false;
                if (!nyeVar2.e) {
                    linkedHashMap2.remove(string2);
                }
            }
            s39 s39Var = this.L0;
            cs6 cs6Var = (cs6) s39Var.a;
            if (cs6Var != null) {
                cs6Var.a();
            }
            s39Var.a = null;
            this.L0 = null;
        }
    }

    public final void D() {
        c2d c2dVar;
        List listUnmodifiableList;
        e07.p(null, this.A0 != null);
        toString();
        ww1 ww1Var = this.A0;
        synchronized (ww1Var.a) {
            c2dVar = ww1Var.f;
        }
        synchronized (ww1Var.a) {
            listUnmodifiableList = Collections.unmodifiableList(ww1Var.b);
        }
        ww1 ww1VarZ = z();
        this.A0 = ww1VarZ;
        ww1VarZ.n(c2dVar);
        this.A0.j(listUnmodifiableList);
        if (hr1.t(this.W0) != 8) {
            ww1Var.h();
            toString();
        } else if (this.G0 && ww1Var.h()) {
            toString();
            F(6);
        }
        if (this.H0 && ww1Var.h()) {
            toString();
            this.I0 = true;
        }
        ww1Var.a();
        ch7 ch7VarM = ww1Var.m();
        rf0.n(this.W0);
        toString();
        this.B0.put(ww1Var, ch7VarM);
        ct0.a(ch7VarM, new otf(this, ww1Var, false), pa2.j());
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0132 A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:28:0x0089, B:30:0x0090, B:32:0x009a, B:46:0x00cf, B:50:0x00d5, B:52:0x00db, B:54:0x00df, B:56:0x00ef, B:59:0x00f7, B:61:0x00fb, B:62:0x010a, B:64:0x0110, B:66:0x0122, B:75:0x0150, B:76:0x0153, B:67:0x0132, B:69:0x0136, B:71:0x013a, B:34:0x00a2, B:36:0x00b7, B:40:0x00be, B:42:0x00c5), top: B:119:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(int r11, defpackage.u80 r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr1.E(int, u80, boolean):void");
    }

    public final void F(int i) {
        E(i, null, true);
    }

    public final ArrayList G(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            boolean z = this.K0;
            String strX = x(myeVar);
            Class<?> cls = myeVar.getClass();
            c2d c2dVar = z ? myeVar.n : myeVar.o;
            pye pyeVar = myeVar.f;
            va0 va0Var = myeVar.g;
            arrayList2.add(new s80(strX, cls, c2dVar, pyeVar, va0Var != null ? va0Var.a : null, va0Var, myeVar.c() == null ? null : nzd.J(myeVar)));
        }
        return arrayList2;
    }

    public final void H(ArrayList arrayList) {
        Size size;
        boolean zIsEmpty = this.a.t().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            s80 s80Var = (s80) it.next();
            if (!this.a.B(s80Var.a)) {
                x3a x3aVar = this.a;
                String str = s80Var.a;
                c2d c2dVar = s80Var.c;
                pye pyeVar = s80Var.d;
                va0 va0Var = s80Var.f;
                List list = s80Var.g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) x3aVar.b;
                nye nyeVar = (nye) linkedHashMap.get(str);
                if (nyeVar == null) {
                    nyeVar = new nye(c2dVar, pyeVar, va0Var, list);
                    linkedHashMap.put(str, nyeVar);
                }
                nyeVar.e = true;
                x3aVar.N(str, c2dVar, pyeVar, va0Var, list);
                arrayList2.add(s80Var.a);
                if (s80Var.b == b3b.class && (size = s80Var.e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        TextUtils.join(", ", arrayList2);
        toString();
        if (zIsEmpty) {
            this.Z.y(true);
            zq1 zq1Var = this.Z;
            synchronized (zq1Var.d) {
                zq1Var.p++;
            }
        }
        q();
        L();
        K();
        D();
        if (this.W0 == 9) {
            B();
        } else {
            int iT = hr1.t(this.W0);
            if (iT == 2 || iT == 3) {
                I(false);
            } else if (iT != 4) {
                toString();
            } else {
                F(7);
                if (!this.B0.isEmpty() && !this.J0 && this.z0 == 0) {
                    e07.p("Camera Device should be open if session close is not complete", this.y0 != null);
                    F(9);
                    B();
                }
            }
        }
        if (rational != null) {
            this.Z.h.e = rational;
        }
    }

    public final void I(boolean z) {
        toString();
        if (this.F0.d(this)) {
            A(z);
        } else {
            toString();
            F(4);
        }
    }

    public final void J(boolean z) {
        toString();
        if (this.D0.b && this.F0.d(this)) {
            A(z);
        } else {
            toString();
            F(4);
        }
    }

    public final void K() {
        x3a x3aVar = this.a;
        x3aVar.getClass();
        b2d b2dVar = new b2d();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) x3aVar.b).entrySet()) {
            nye nyeVar = (nye) entry.getValue();
            if (nyeVar.f && nyeVar.e) {
                String str = (String) entry.getKey();
                b2dVar.a(nyeVar.a);
                arrayList.add(str);
            }
        }
        arrayList.toString();
        boolean z = b2dVar.l && b2dVar.k;
        zq1 zq1Var = this.Z;
        if (!z) {
            zq1Var.x = 1;
            zq1Var.h.n = 1;
            zq1Var.n.c = 1;
            this.A0.n(zq1Var.s());
            return;
        }
        int i = b2dVar.b().g.c;
        zq1Var.x = i;
        zq1Var.h.n = i;
        zq1Var.n.c = i;
        b2dVar.a(zq1Var.s());
        this.A0.n(b2dVar.b());
    }

    public final void L() {
        Iterator it = this.a.u().iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((Boolean) ((pye) it.next()).d(pye.q0, Boolean.FALSE)).booleanValue();
        }
        this.Z.l.c = zBooleanValue;
    }

    @Override // defpackage.hu1
    public final void b(ft1 ft1Var) {
        if (ft1Var == null) {
            ft1Var = it1.a;
        }
        ft1Var.v();
        this.P0 = ft1Var;
        synchronized (this.Q0) {
        }
    }

    @Override // defpackage.lye
    public final void c(mye myeVar) {
        myeVar.getClass();
        this.c.execute(new cr1(this, x(myeVar), this.K0 ? myeVar.n : myeVar.o, myeVar.f, myeVar.g, myeVar.c() == null ? null : nzd.J(myeVar), 0));
    }

    @Override // defpackage.lye
    public final void e(mye myeVar) {
        myeVar.getClass();
        this.c.execute(new cr1(this, x(myeVar), this.K0 ? myeVar.n : myeVar.o, myeVar.f, myeVar.g, myeVar.c() == null ? null : nzd.J(myeVar), 2));
    }

    @Override // defpackage.hu1
    public final ns9 f() {
        return this.X;
    }

    @Override // defpackage.hu1
    public final ot1 g() {
        return this.Z;
    }

    @Override // defpackage.hu1
    public final ft1 h() {
        return this.P0;
    }

    @Override // defpackage.lye
    public final void i(mye myeVar) {
        myeVar.getClass();
        this.c.execute(new cr1(this, x(myeVar), this.K0 ? myeVar.n : myeVar.o, myeVar.f, myeVar.g, myeVar.c() == null ? null : nzd.J(myeVar), 1));
    }

    @Override // defpackage.hu1
    public final void j(boolean z) {
        this.c.execute(new t50(this, z, 7));
    }

    @Override // defpackage.hu1
    public final void k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        zq1 zq1Var = this.Z;
        synchronized (zq1Var.d) {
            zq1Var.p++;
        }
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            String strX = x(myeVar);
            HashSet hashSet = this.O0;
            if (!hashSet.contains(strX)) {
                hashSet.add(strX);
                myeVar.v();
                myeVar.t();
            }
        }
        try {
            this.c.execute(new br1(this, new ArrayList(G(arrayList)), 1));
        } catch (RejectedExecutionException unused) {
            toString();
            zq1Var.q();
        }
    }

    @Override // defpackage.hu1
    public final void l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(G(arrayList2));
        Iterator it = new ArrayList(arrayList2).iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            String strX = x(myeVar);
            HashSet hashSet = this.O0;
            if (hashSet.contains(strX)) {
                myeVar.w();
                hashSet.remove(strX);
            }
        }
        this.c.execute(new br1(this, arrayList3, 0));
    }

    @Override // defpackage.lye
    public final void m(mye myeVar) {
        myeVar.getClass();
        this.c.execute(new dr1(this, 2, x(myeVar)));
    }

    @Override // defpackage.hu1
    public final void o(boolean z) {
        this.K0 = z;
    }

    @Override // defpackage.hu1
    public final fu1 p() {
        return this.x0;
    }

    public final void q() {
        s39 s39Var;
        x3a x3aVar = this.a;
        c2d c2dVarB = x3aVar.s().b();
        pw1 pw1Var = c2dVarB.g;
        int size = Collections.unmodifiableList(pw1Var.a).size();
        int size2 = c2dVarB.b().size();
        if (c2dVarB.b().isEmpty()) {
            return;
        }
        if (!Collections.unmodifiableList(pw1Var.a).isEmpty()) {
            if (size2 == 1 && size == 1) {
                C();
                return;
            }
            if (size >= 2) {
                C();
                return;
            } else {
                if (this.L0 == null || y()) {
                    return;
                }
                C();
                return;
            }
        }
        if (this.L0 == null) {
            this.L0 = new s39(this.x0.b, this.S0, new ar1(this, 2));
        }
        if (!y() || (s39Var = this.L0) == null) {
            return;
        }
        String strW = w(s39Var);
        s39 s39Var2 = this.L0;
        c2d c2dVar = (c2d) s39Var2.b;
        rye ryeVar = rye.Y;
        List listSingletonList = Collections.singletonList(ryeVar);
        LinkedHashMap linkedHashMap = (LinkedHashMap) x3aVar.b;
        nye nyeVar = (nye) linkedHashMap.get(strW);
        r39 r39Var = (r39) s39Var2.c;
        if (nyeVar == null) {
            nyeVar = new nye(c2dVar, r39Var, null, listSingletonList);
            linkedHashMap.put(strW, nyeVar);
        }
        nyeVar.e = true;
        x3aVar.N(strW, c2dVar, r39Var, null, listSingletonList);
        s39 s39Var3 = this.L0;
        c2d c2dVar2 = (c2d) s39Var3.b;
        List listSingletonList2 = Collections.singletonList(ryeVar);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) x3aVar.b;
        nye nyeVar2 = (nye) linkedHashMap2.get(strW);
        if (nyeVar2 == null) {
            nyeVar2 = new nye(c2dVar2, (r39) s39Var3.c, null, listSingletonList2);
            linkedHashMap2.put(strW, nyeVar2);
        }
        nyeVar2.f = true;
    }

    public final void r() {
        ArrayList<pw1> arrayList;
        e07.p("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + rf0.q(this.W0) + " (error: " + v(this.z0) + ")", this.W0 == 5 || this.W0 == 2 || (this.W0 == 7 && this.z0 != 0));
        D();
        ww1 ww1Var = this.A0;
        synchronized (ww1Var.a) {
            try {
                if (ww1Var.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(ww1Var.b);
                    ww1Var.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (pw1 pw1Var : arrayList) {
                Iterator it = pw1Var.e.iterator();
                while (it.hasNext()) {
                    ((ps1) it.next()).a(pw1Var.a());
                }
            }
        }
    }

    public final void s() {
        e07.p(null, this.W0 == 2 || this.W0 == 5);
        e07.p(null, this.B0.isEmpty());
        if (!this.I0) {
            u();
            return;
        }
        if (this.J0) {
            toString();
            return;
        }
        if (!this.D0.b) {
            this.I0 = false;
            u();
            toString();
        } else {
            toString();
            vn1 vn1VarF = hwf.f(new ar1(this, 1));
            this.J0 = true;
            vn1VarF.b.c(new b(26, this), this.c);
        }
    }

    public final CameraDevice.StateCallback t() {
        ArrayList arrayList = new ArrayList(this.a.s().b().c);
        arrayList.add((ut1) this.M0.Y);
        arrayList.add(this.w0);
        return lp.j(arrayList);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.x0.a);
    }

    public final void u() {
        e07.p(null, this.W0 == 2 || this.W0 == 5);
        e07.p(null, this.B0.isEmpty());
        this.y0 = null;
        if (this.W0 == 5) {
            F(3);
            return;
        }
        this.b.a.g0(this.D0);
        F(1);
    }

    public final boolean y() {
        int i;
        ArrayList arrayList = new ArrayList();
        synchronized (this.Q0) {
            try {
                i = this.E0.b == 2 ? 1 : 0;
            } finally {
            }
        }
        x3a x3aVar = this.a;
        x3aVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) x3aVar.b).entrySet()) {
            if (((nye) entry.getValue()).e) {
                arrayList2.add((nye) entry.getValue());
            }
        }
        for (nye nyeVar : Collections.unmodifiableCollection(arrayList2)) {
            List list = nyeVar.d;
            if (list == null || list.get(0) != rye.Y) {
                if (nyeVar.c == null || nyeVar.d == null) {
                    nyeVar.toString();
                    return false;
                }
                c2d c2dVar = nyeVar.a;
                pye pyeVar = nyeVar.b;
                for (xc4 xc4Var : c2dVar.b()) {
                    h4e h4eVar = this.U0;
                    int inputFormat = pyeVar.getInputFormat();
                    xa0 xa0VarB = xa0.b(i, inputFormat, xc4Var.h, h4eVar.i(inputFormat));
                    int inputFormat2 = pyeVar.getInputFormat();
                    Size size = xc4Var.h;
                    va0 va0Var = nyeVar.c;
                    arrayList.add(new k80(xa0VarB, inputFormat2, size, va0Var.b, nyeVar.d, va0Var.d, (Range) pyeVar.d(pye.p0, null)));
                }
            }
        }
        this.L0.getClass();
        HashMap map = new HashMap();
        s39 s39Var = this.L0;
        map.put((r39) s39Var.c, Collections.singletonList((Size) s39Var.d));
        try {
            this.U0.g(i, arrayList, map, false, false);
            toString();
            return true;
        } catch (IllegalArgumentException unused) {
            toString();
            return false;
        }
    }

    public final ww1 z() {
        ww1 ww1Var;
        synchronized (this.Q0) {
            ww1Var = new ww1(this.T0, this.x0.j, false);
        }
        return ww1Var;
    }
}
