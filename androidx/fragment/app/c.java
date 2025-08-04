package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.c;
import defpackage.ao7;
import defpackage.c83;
import defpackage.cbf;
import defpackage.cy5;
import defpackage.dy5;
import defpackage.ek8;
import defpackage.ex5;
import defpackage.ex9;
import defpackage.fx5;
import defpackage.fx9;
import defpackage.fzd;
import defpackage.hd0;
import defpackage.hr1;
import defpackage.hx5;
import defpackage.id0;
import defpackage.ix9;
import defpackage.j8;
import defpackage.jd0;
import defpackage.jg8;
import defpackage.jx5;
import defpackage.lhd;
import defpackage.lx5;
import defpackage.m7c;
import defpackage.m8;
import defpackage.me4;
import defpackage.mm;
import defpackage.mn;
import defpackage.mod;
import defpackage.mx5;
import defpackage.nc7;
import defpackage.nx5;
import defpackage.nx9;
import defpackage.ob7;
import defpackage.om3;
import defpackage.or3;
import defpackage.ox5;
import defpackage.ox9;
import defpackage.pc7;
import defpackage.px5;
import defpackage.re;
import defpackage.rf0;
import defpackage.rf3;
import defpackage.rl8;
import defpackage.rx5;
import defpackage.sqb;
import defpackage.sx5;
import defpackage.vx5;
import defpackage.w73;
import defpackage.wn6;
import defpackage.wwc;
import defpackage.wx5;
import defpackage.wx9;
import defpackage.xa4;
import defpackage.xx5;
import defpackage.yx5;
import defpackage.zkc;
import defpackage.zx5;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class c {
    public jg8 C;
    public jg8 D;
    public jg8 E;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public FragmentManagerViewModel O;
    public boolean b;
    public ArrayList e;
    public ex9 g;
    public final lx5 q;
    public final lx5 r;
    public final lx5 s;
    public final lx5 t;
    public hx5 w;
    public ek8 x;
    public a y;
    public a z;
    public final ArrayList a = new ArrayList();
    public final f c = new f();
    public ArrayList d = new ArrayList();
    public final jx5 f = new jx5(this);
    public hd0 h = null;
    public final or3 i = new or3(5, this);
    public final AtomicInteger j = new AtomicInteger();
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());
    public final ArrayList n = new ArrayList();
    public final mn o = new mn(this);
    public final CopyOnWriteArrayList p = new CopyOnWriteArrayList();
    public final mx5 u = new mx5(this);
    public int v = -1;
    public final nx5 A = new nx5(this);
    public final om3 B = new om3();
    public ArrayDeque F = new ArrayDeque();
    public final re P = new re(25, this);

    /* JADX WARN: Type inference failed for: r0v16, types: [lx5] */
    /* JADX WARN: Type inference failed for: r0v17, types: [lx5] */
    /* JADX WARN: Type inference failed for: r0v18, types: [lx5] */
    /* JADX WARN: Type inference failed for: r0v19, types: [lx5] */
    public c() {
        final int i = 0;
        this.q = new rf3(this) { // from class: lx5
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.rf3
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        c cVar = this.b;
                        if (cVar.N()) {
                            cVar.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c cVar2 = this.b;
                        if (cVar2.N() && num.intValue() == 80) {
                            cVar2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ea9 ea9Var = (ea9) obj;
                        c cVar3 = this.b;
                        if (cVar3.N()) {
                            cVar3.n(ea9Var.a, false);
                            break;
                        }
                        break;
                    default:
                        pua puaVar = (pua) obj;
                        c cVar4 = this.b;
                        if (cVar4.N()) {
                            cVar4.s(puaVar.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.r = new rf3(this) { // from class: lx5
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.rf3
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        c cVar = this.b;
                        if (cVar.N()) {
                            cVar.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c cVar2 = this.b;
                        if (cVar2.N() && num.intValue() == 80) {
                            cVar2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ea9 ea9Var = (ea9) obj;
                        c cVar3 = this.b;
                        if (cVar3.N()) {
                            cVar3.n(ea9Var.a, false);
                            break;
                        }
                        break;
                    default:
                        pua puaVar = (pua) obj;
                        c cVar4 = this.b;
                        if (cVar4.N()) {
                            cVar4.s(puaVar.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.s = new rf3(this) { // from class: lx5
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.rf3
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        c cVar = this.b;
                        if (cVar.N()) {
                            cVar.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c cVar2 = this.b;
                        if (cVar2.N() && num.intValue() == 80) {
                            cVar2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ea9 ea9Var = (ea9) obj;
                        c cVar3 = this.b;
                        if (cVar3.N()) {
                            cVar3.n(ea9Var.a, false);
                            break;
                        }
                        break;
                    default:
                        pua puaVar = (pua) obj;
                        c cVar4 = this.b;
                        if (cVar4.N()) {
                            cVar4.s(puaVar.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.t = new rf3(this) { // from class: lx5
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.rf3
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        c cVar = this.b;
                        if (cVar.N()) {
                            cVar.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c cVar2 = this.b;
                        if (cVar2.N() && num.intValue() == 80) {
                            cVar2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ea9 ea9Var = (ea9) obj;
                        c cVar3 = this.b;
                        if (cVar3.N()) {
                            cVar3.n(ea9Var.a, false);
                            break;
                        }
                        break;
                    default:
                        pua puaVar = (pua) obj;
                        c cVar4 = this.b;
                        if (cVar4.N()) {
                            cVar4.s(puaVar.a, false);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public static HashSet G(hd0 hd0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < hd0Var.a.size(); i++) {
            a aVar = ((dy5) hd0Var.a.get(i)).b;
            if (aVar != null && hd0Var.g) {
                hashSet.add(aVar);
            }
        }
        return hashSet;
    }

    public static boolean M(a aVar) {
        if (!aVar.U0 || !aVar.V0) {
            Iterator it = aVar.L0.c.e().iterator();
            boolean zM = false;
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (aVar2 != null) {
                    zM = M(aVar2);
                }
                if (zM) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean O(a aVar) {
        if (aVar == null) {
            return true;
        }
        return aVar.V0 && (aVar.J0 == null || O(aVar.M0));
    }

    public static boolean P(a aVar) {
        if (aVar == null) {
            return true;
        }
        c cVar = aVar.J0;
        return aVar.equals(cVar.z) && P(cVar.y);
    }

    public final boolean A(boolean z) {
        boolean zA;
        z(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        zA = false;
                        for (int i = 0; i < size; i++) {
                            zA |= ((sx5) this.a.get(i)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!zA) {
                l0();
                v();
                this.c.b.values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                Y(this.L, this.M);
            } finally {
                d();
            }
        }
    }

    public final void B(sx5 sx5Var, boolean z) {
        if (z && (this.w == null || this.J)) {
            return;
        }
        z(z);
        if (sx5Var.a(this.L, this.M)) {
            this.b = true;
            try {
                Y(this.L, this.M);
            } finally {
                d();
            }
        }
        l0();
        v();
        this.c.b.values().removeAll(Collections.singleton(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x022e A[PHI: r15
  0x022e: PHI (r15v11 int) = (r15v10 int), (r15v13 int) binds: [B:107:0x021b, B:111:0x0225] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(java.util.ArrayList r24, java.util.ArrayList r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.c.C(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final a D(int i) {
        f fVar = this.c;
        ArrayList arrayList = fVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (aVar != null && aVar.N0 == i) {
                return aVar;
            }
        }
        for (e eVar : fVar.b.values()) {
            if (eVar != null) {
                a aVar2 = eVar.c;
                if (aVar2.N0 == i) {
                    return aVar2;
                }
            }
        }
        return null;
    }

    public final a E(String str) {
        f fVar = this.c;
        ArrayList arrayList = fVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (aVar != null && str.equals(aVar.P0)) {
                return aVar;
            }
        }
        for (e eVar : fVar.b.values()) {
            if (eVar != null) {
                a aVar2 = eVar.c;
                if (str.equals(aVar2.P0)) {
                    return aVar2;
                }
            }
        }
        return null;
    }

    public final void F() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            xa4 xa4Var = (xa4) it.next();
            if (xa4Var.e) {
                xa4Var.e = false;
                xa4Var.e();
            }
        }
    }

    public final a H(String str, Bundle bundle) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        a aVarB = this.c.b(string);
        if (aVarB != null) {
            return aVarB;
        }
        k0(new IllegalStateException(me4.j("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup I(a aVar) {
        ViewGroup viewGroup = aVar.X0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (aVar.O0 > 0 && this.x.P()) {
            View viewO = this.x.O(aVar.O0);
            if (viewO instanceof ViewGroup) {
                return (ViewGroup) viewO;
            }
        }
        return null;
    }

    public final nx5 J() {
        a aVar = this.y;
        return aVar != null ? aVar.J0.J() : this.A;
    }

    public final om3 K() {
        a aVar = this.y;
        return aVar != null ? aVar.J0.K() : this.B;
    }

    public final void L(a aVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(aVar);
        }
        if (aVar.Q0) {
            return;
        }
        aVar.Q0 = true;
        aVar.c1 = true ^ aVar.c1;
        i0(aVar);
    }

    public final boolean N() {
        a aVar = this.y;
        if (aVar == null) {
            return true;
        }
        return aVar.p0() && this.y.g0().N();
    }

    public final boolean Q() {
        return this.H || this.I;
    }

    public final void R(int i, boolean z) {
        HashMap map;
        hx5 hx5Var;
        if (this.w == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.v) {
            this.v = i;
            f fVar = this.c;
            Iterator it = fVar.a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = fVar.b;
                if (!zHasNext) {
                    break;
                }
                e eVar = (e) map.get(((a) it.next()).Y);
                if (eVar != null) {
                    eVar.k();
                }
            }
            for (e eVar2 : map.values()) {
                if (eVar2 != null) {
                    eVar2.k();
                    a aVar = eVar2.c;
                    if (aVar.B0 && !aVar.r0()) {
                        fVar.h(eVar2);
                    }
                }
            }
            j0();
            if (this.G && (hx5Var = this.w) != null && this.v == 7) {
                hx5Var.E0.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void S() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.g = false;
        for (a aVar : this.c.f()) {
            if (aVar != null) {
                aVar.L0.S();
            }
        }
    }

    public final boolean T() {
        return U(-1, 0);
    }

    public final boolean U(int i, int i2) {
        A(false);
        z(true);
        a aVar = this.z;
        if (aVar != null && i < 0 && aVar.d0().T()) {
            return true;
        }
        boolean zV = V(this.L, this.M, i, i2);
        if (zV) {
            this.b = true;
            try {
                Y(this.L, this.M);
            } finally {
                d();
            }
        }
        l0();
        v();
        this.c.b.values().removeAll(Collections.singleton(null));
        return zV;
    }

    public final boolean V(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.d.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    hd0 hd0Var = (hd0) this.d.get(size2);
                    if (i >= 0 && i == hd0Var.s) {
                        break;
                    }
                    size2--;
                }
                if (size2 >= 0) {
                    if (z) {
                        while (size2 > 0) {
                            hd0 hd0Var2 = (hd0) this.d.get(size2 - 1);
                            if (i < 0 || i != hd0Var2.s) {
                                break;
                            }
                            size2--;
                        }
                    } else if (size2 != this.d.size() - 1) {
                        size2++;
                    }
                    size = size2;
                } else {
                    size = size2;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((hd0) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void W(Bundle bundle, String str, a aVar) {
        if (aVar.J0 == this) {
            bundle.putString(str, aVar.Y);
        } else {
            k0(new IllegalStateException(me4.h("Fragment ", aVar, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void X(a aVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(aVar);
            int i = aVar.I0;
        }
        boolean z = !aVar.r0();
        if (!aVar.R0 || z) {
            f fVar = this.c;
            synchronized (fVar.a) {
                fVar.a.remove(aVar);
            }
            aVar.A0 = false;
            if (M(aVar)) {
                this.G = true;
            }
            aVar.B0 = true;
            i0(aVar);
        }
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((hd0) arrayList.get(i)).o) {
                if (i2 != i) {
                    C(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((hd0) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                C(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            C(arrayList, arrayList2, i2, size);
        }
    }

    public final void Z(Bundle bundle) {
        mn mnVar;
        int i;
        e eVar;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.w.B0.getClassLoader());
                this.l.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.w.B0.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        f fVar = this.c;
        HashMap map2 = fVar.c;
        map2.clear();
        map2.putAll(map);
        wx5 wx5Var = (wx5) bundle.getParcelable("state");
        if (wx5Var == null) {
            return;
        }
        HashMap map3 = fVar.b;
        map3.clear();
        Iterator it = wx5Var.a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mnVar = this.o;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = fVar.i((String) it.next(), null);
            if (bundleI != null) {
                a aVar = (a) this.O.b.get(((zx5) bundleI.getParcelable("state")).b);
                if (aVar != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        aVar.toString();
                    }
                    eVar = new e(mnVar, fVar, aVar, bundleI);
                } else {
                    eVar = new e(this.o, this.c, this.w.B0.getClassLoader(), J(), bundleI);
                }
                a aVar2 = eVar.c;
                aVar2.b = bundleI;
                aVar2.J0 = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    aVar2.toString();
                }
                eVar.m(this.w.B0.getClassLoader());
                fVar.g(eVar);
                eVar.e = this.v;
            }
        }
        FragmentManagerViewModel fragmentManagerViewModel = this.O;
        fragmentManagerViewModel.getClass();
        Iterator it2 = new ArrayList(fragmentManagerViewModel.b.values()).iterator();
        while (it2.hasNext()) {
            a aVar3 = (a) it2.next();
            if (map3.get(aVar3.Y) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    aVar3.toString();
                    Objects.toString(wx5Var.a);
                }
                this.O.g(aVar3);
                aVar3.J0 = this;
                e eVar2 = new e(mnVar, fVar, aVar3);
                eVar2.e = 1;
                eVar2.k();
                aVar3.B0 = true;
                eVar2.k();
            }
        }
        ArrayList<String> arrayList = wx5Var.b;
        fVar.a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                a aVarB = fVar.b(str3);
                if (aVarB == null) {
                    throw new IllegalStateException(wn6.i("No instantiated fragment for (", str3, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    aVarB.toString();
                }
                fVar.a(aVarB);
            }
        }
        if (wx5Var.c != null) {
            this.d = new ArrayList(wx5Var.c.length);
            int i2 = 0;
            while (true) {
                id0[] id0VarArr = wx5Var.c;
                if (i2 >= id0VarArr.length) {
                    break;
                }
                id0 id0Var = id0VarArr[i2];
                id0Var.getClass();
                hd0 hd0Var = new hd0(this);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int[] iArr = id0Var.a;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    dy5 dy5Var = new dy5();
                    int i5 = i3 + 1;
                    dy5Var.a = iArr[i3];
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(hd0Var);
                        int i6 = iArr[i5];
                    }
                    dy5Var.h = ob7.values()[id0Var.c[i4]];
                    dy5Var.i = ob7.values()[id0Var.o[i4]];
                    int i7 = i3 + 2;
                    dy5Var.c = iArr[i5] != 0;
                    int i8 = iArr[i7];
                    dy5Var.d = i8;
                    int i9 = iArr[i3 + 3];
                    dy5Var.e = i9;
                    int i10 = i3 + 5;
                    int i11 = iArr[i3 + 4];
                    dy5Var.f = i11;
                    i3 += 6;
                    int i12 = iArr[i10];
                    dy5Var.g = i12;
                    hd0Var.b = i8;
                    hd0Var.c = i9;
                    hd0Var.d = i11;
                    hd0Var.e = i12;
                    hd0Var.b(dy5Var);
                    i4++;
                }
                hd0Var.f = id0Var.X;
                hd0Var.h = id0Var.Y;
                hd0Var.g = true;
                hd0Var.i = id0Var.w0;
                hd0Var.j = id0Var.x0;
                hd0Var.k = id0Var.y0;
                hd0Var.l = id0Var.z0;
                hd0Var.m = id0Var.A0;
                hd0Var.n = id0Var.B0;
                hd0Var.o = id0Var.C0;
                hd0Var.s = id0Var.Z;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = id0Var.b;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i13);
                    if (str4 != null) {
                        ((dy5) hd0Var.a.get(i13)).b = fVar.b(str4);
                    }
                    i13++;
                }
                hd0Var.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    hd0Var.toString();
                    PrintWriter printWriter = new PrintWriter(new ao7());
                    hd0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(hd0Var);
                i2++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.j.set(wx5Var.o);
        String str5 = wx5Var.X;
        if (str5 != null) {
            a aVarB2 = fVar.b(str5);
            this.z = aVarB2;
            r(aVarB2);
        }
        ArrayList arrayList3 = wx5Var.Y;
        if (arrayList3 != null) {
            for (int i14 = i; i14 < arrayList3.size(); i14++) {
                this.k.put((String) arrayList3.get(i14), (jd0) wx5Var.Z.get(i14));
            }
        }
        this.F = new ArrayDeque(wx5Var.w0);
    }

    public final e a(a aVar) {
        String str = aVar.f1;
        if (str != null) {
            cy5.c(aVar, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            aVar.toString();
        }
        e eVarG = g(aVar);
        aVar.J0 = this;
        f fVar = this.c;
        fVar.g(eVarG);
        if (!aVar.R0) {
            fVar.a(aVar);
            aVar.B0 = false;
            if (aVar.Y0 == null) {
                aVar.c1 = false;
            }
            if (M(aVar)) {
                this.G = true;
            }
        }
        return eVarG;
    }

    public final Bundle a0() {
        ArrayList arrayList;
        id0[] id0VarArr;
        Bundle bundle = new Bundle();
        F();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        f fVar = this.c;
        fVar.getClass();
        HashMap map = fVar.b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (e eVar : map.values()) {
            if (eVar != null) {
                a aVar = eVar.c;
                fVar.i(aVar.Y, eVar.o());
                arrayList2.add(aVar.Y);
                if (Log.isLoggable("FragmentManager", 2)) {
                    aVar.toString();
                    Objects.toString(aVar.b);
                }
            }
        }
        HashMap map2 = this.c.c;
        if (!map2.isEmpty()) {
            f fVar2 = this.c;
            synchronized (fVar2.a) {
                try {
                    if (fVar2.a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(fVar2.a.size());
                        Iterator it = fVar2.a.iterator();
                        while (it.hasNext()) {
                            a aVar2 = (a) it.next();
                            arrayList.add(aVar2.Y);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                aVar2.toString();
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.d.size();
            if (size > 0) {
                id0VarArr = new id0[size];
                for (int i = 0; i < size; i++) {
                    id0VarArr[i] = new id0((hd0) this.d.get(i));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(this.d.get(i));
                    }
                }
            } else {
                id0VarArr = null;
            }
            wx5 wx5Var = new wx5();
            wx5Var.X = null;
            ArrayList arrayList3 = new ArrayList();
            wx5Var.Y = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            wx5Var.Z = arrayList4;
            wx5Var.a = arrayList2;
            wx5Var.b = arrayList;
            wx5Var.c = id0VarArr;
            wx5Var.o = this.j.get();
            a aVar3 = this.z;
            if (aVar3 != null) {
                wx5Var.X = aVar3.Y;
            }
            arrayList3.addAll(this.k.keySet());
            arrayList4.addAll(this.k.values());
            wx5Var.w0 = new ArrayList(this.F);
            bundle.putParcelable("state", wx5Var);
            for (String str : this.l.keySet()) {
                bundle.putBundle(rf0.h("result_", str), (Bundle) this.l.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(rf0.h("fragment_", str2), (Bundle) map2.get(str2));
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(hx5 hx5Var, ek8 ek8Var, a aVar) {
        if (this.w != null) {
            throw new IllegalStateException("Already attached");
        }
        this.w = hx5Var;
        this.x = ek8Var;
        this.y = aVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (aVar != 0) {
            copyOnWriteArrayList.add(new px5(aVar));
        } else if (hx5Var instanceof xx5) {
            copyOnWriteArrayList.add(hx5Var);
        }
        if (this.y != null) {
            l0();
        }
        if (hx5Var instanceof fx9) {
            ex9 ex9VarE = hx5Var.E0.E();
            this.g = ex9VarE;
            ex9VarE.a(aVar != 0 ? aVar : hx5Var, this.i);
        }
        if (aVar != 0) {
            FragmentManagerViewModel fragmentManagerViewModel = aVar.J0.O;
            HashMap map = fragmentManagerViewModel.c;
            FragmentManagerViewModel fragmentManagerViewModel2 = (FragmentManagerViewModel) map.get(aVar.Y);
            if (fragmentManagerViewModel2 == null) {
                fragmentManagerViewModel2 = new FragmentManagerViewModel(fragmentManagerViewModel.e);
                map.put(aVar.Y, fragmentManagerViewModel2);
            }
            this.O = fragmentManagerViewModel2;
        } else if (hx5Var instanceof cbf) {
            this.O = (FragmentManagerViewModel) new fzd(hx5Var.E0.v(), FragmentManagerViewModel.h).a(m7c.a(FragmentManagerViewModel.class));
        } else {
            this.O = new FragmentManagerViewModel(false);
        }
        this.O.g = Q();
        this.c.d = this.O;
        hx5 hx5Var2 = this.w;
        if ((hx5Var2 instanceof zkc) && aVar == 0) {
            mm mmVarY = hx5Var2.y();
            mmVarY.f("android:support:fragments", new w73(2, (vx5) this));
            Bundle bundleC = mmVarY.c("android:support:fragments");
            if (bundleC != null) {
                Z(bundleC);
            }
        }
        hx5 hx5Var3 = this.w;
        if (hx5Var3 instanceof m8) {
            c83 c83Var = hx5Var3.E0.w0;
            String strH = rf0.h("FragmentManager:", aVar != 0 ? wn6.l(new StringBuilder(), aVar.Y, ":") : "");
            vx5 vx5Var = (vx5) this;
            this.C = c83Var.c(hr1.g(strH, "StartActivityForResult"), new j8(1), new lhd(15, vx5Var));
            this.D = c83Var.c(hr1.g(strH, "StartIntentSenderForResult"), new j8(2), new mod(16, vx5Var));
            this.E = c83Var.c(hr1.g(strH, "RequestPermissions"), new j8(0), new wwc(12, vx5Var));
        }
        hx5 hx5Var4 = this.w;
        if (hx5Var4 instanceof ix9) {
            hx5Var4.r0(this.q);
        }
        hx5 hx5Var5 = this.w;
        if (hx5Var5 instanceof wx9) {
            hx5Var5.u0(this.r);
        }
        hx5 hx5Var6 = this.w;
        if (hx5Var6 instanceof nx9) {
            hx5Var6.s0(this.s);
        }
        hx5 hx5Var7 = this.w;
        if (hx5Var7 instanceof ox9) {
            hx5Var7.t0(this.t);
        }
        hx5 hx5Var8 = this.w;
        if ((hx5Var8 instanceof rl8) && aVar == 0) {
            hx5Var8.q0(this.u);
        }
    }

    public final fx5 b0(a aVar) {
        e eVar = (e) this.c.b.get(aVar.Y);
        if (eVar != null) {
            a aVar2 = eVar.c;
            if (aVar2.equals(aVar)) {
                if (aVar2.a > -1) {
                    return new fx5(eVar.o());
                }
                return null;
            }
        }
        k0(new IllegalStateException(me4.h("Fragment ", aVar, " is not currently in the FragmentManager")));
        throw null;
    }

    public final void c(a aVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(aVar);
        }
        if (aVar.R0) {
            aVar.R0 = false;
            if (aVar.A0) {
                return;
            }
            this.c.a(aVar);
            if (Log.isLoggable("FragmentManager", 2)) {
                aVar.toString();
            }
            if (M(aVar)) {
                this.G = true;
            }
        }
    }

    public final void c0() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.C0.removeCallbacks(this.P);
                    this.w.C0.post(this.P);
                    l0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(a aVar, boolean z) {
        ViewGroup viewGroupI = I(aVar);
        if (viewGroupI == null || !(viewGroupI instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupI).setDrawDisappearingViewsLast(!z);
    }

    public final HashSet e() {
        xa4 xa4Var;
        HashSet hashSet = new HashSet();
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((e) it.next()).c.X0;
            if (viewGroup != null) {
                K();
                Object tag = viewGroup.getTag(sqb.special_effects_controller_view_tag);
                if (tag instanceof xa4) {
                    xa4Var = (xa4) tag;
                } else {
                    xa4Var = new xa4(viewGroup);
                    viewGroup.setTag(sqb.special_effects_controller_view_tag, xa4Var);
                }
                hashSet.add(xa4Var);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e0(java.lang.String r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.util.Map r0 = r3.m
            java.lang.Object r0 = r0.get(r4)
            rx5 r0 = (defpackage.rx5) r0
            if (r0 == 0) goto L1a
            ob7 r1 = defpackage.ob7.o
            pc7 r2 = r0.a
            ob7 r2 = r2.d
            boolean r1 = r2.a(r1)
            if (r1 == 0) goto L1a
            r0.b(r4, r5)
            goto L1f
        L1a:
            java.util.Map r3 = r3.l
            r3.put(r4, r5)
        L1f:
            java.lang.String r3 = "FragmentManager"
            r4 = 2
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L2b
            java.util.Objects.toString(r5)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.c.e0(java.lang.String, android.os.Bundle):void");
    }

    public final HashSet f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        xa4 xa4Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((hd0) arrayList.get(i)).a.iterator();
            while (it.hasNext()) {
                a aVar = ((dy5) it.next()).b;
                if (aVar != null && (viewGroup = aVar.X0) != null) {
                    K();
                    Object tag = viewGroup.getTag(sqb.special_effects_controller_view_tag);
                    if (tag instanceof xa4) {
                        xa4Var = (xa4) tag;
                    } else {
                        xa4Var = new xa4(viewGroup);
                        viewGroup.setTag(sqb.special_effects_controller_view_tag, xa4Var);
                    }
                    hashSet.add(xa4Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0(String str, nc7 nc7Var, yx5 yx5Var) {
        pc7 pc7VarR = nc7Var.R();
        if (pc7VarR.d == ob7.a) {
            return;
        }
        ox5 ox5Var = new ox5(this, str, yx5Var, pc7VarR);
        rx5 rx5Var = (rx5) this.m.put(str, new rx5(pc7VarR, yx5Var, ox5Var));
        if (rx5Var != null) {
            rx5Var.a.f(rx5Var.c);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(yx5Var);
        }
        pc7VarR.a(ox5Var);
    }

    public final e g(a aVar) {
        String str = aVar.Y;
        f fVar = this.c;
        e eVar = (e) fVar.b.get(str);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this.o, fVar, aVar);
        eVar2.m(this.w.B0.getClassLoader());
        eVar2.e = this.v;
        return eVar2;
    }

    public final void g0(a aVar, ob7 ob7Var) {
        if (aVar.equals(this.c.b(aVar.Y)) && (aVar.K0 == null || aVar.J0 == this)) {
            aVar.g1 = ob7Var;
            return;
        }
        throw new IllegalArgumentException("Fragment " + aVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void h(a aVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(aVar);
        }
        if (aVar.R0) {
            return;
        }
        aVar.R0 = true;
        if (aVar.A0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                aVar.toString();
            }
            f fVar = this.c;
            synchronized (fVar.a) {
                fVar.a.remove(aVar);
            }
            aVar.A0 = false;
            if (M(aVar)) {
                this.G = true;
            }
            i0(aVar);
        }
    }

    public final void h0(a aVar) {
        if (aVar != null) {
            if (!aVar.equals(this.c.b(aVar.Y)) || (aVar.K0 != null && aVar.J0 != this)) {
                throw new IllegalArgumentException("Fragment " + aVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        a aVar2 = this.z;
        this.z = aVar;
        r(aVar2);
        r(this.z);
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && (this.w instanceof ix9)) {
            k0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null) {
                aVar.onConfigurationChanged(configuration);
                if (z) {
                    aVar.L0.i(true, configuration);
                }
            }
        }
    }

    public final void i0(a aVar) {
        ViewGroup viewGroupI = I(aVar);
        if (viewGroupI != null) {
            ex5 ex5Var = aVar.b1;
            if ((ex5Var == null ? 0 : ex5Var.e) + (ex5Var == null ? 0 : ex5Var.d) + (ex5Var == null ? 0 : ex5Var.c) + (ex5Var == null ? 0 : ex5Var.b) > 0) {
                if (viewGroupI.getTag(sqb.visible_removing_fragment_view_tag) == null) {
                    viewGroupI.setTag(sqb.visible_removing_fragment_view_tag, aVar);
                }
                a aVar2 = (a) viewGroupI.getTag(sqb.visible_removing_fragment_view_tag);
                ex5 ex5Var2 = aVar.b1;
                boolean z = ex5Var2 != null ? ex5Var2.a : false;
                if (aVar2.b1 == null) {
                    return;
                }
                aVar2.b0().a = z;
            }
        }
    }

    public final boolean j() {
        if (this.v < 1) {
            return false;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null) {
                if (!aVar.Q0 ? aVar.L0.j() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void j0() {
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            a aVar = eVar.c;
            if (aVar.Z0) {
                if (this.b) {
                    this.K = true;
                } else {
                    aVar.Z0 = false;
                    eVar.k();
                }
            }
        }
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        boolean zK;
        boolean z;
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (a aVar : this.c.f()) {
            if (aVar != null && O(aVar)) {
                if (aVar.Q0) {
                    zK = false;
                } else {
                    if (aVar.U0 && aVar.V0) {
                        aVar.x0(menu, menuInflater);
                        z = true;
                    } else {
                        z = false;
                    }
                    zK = z | aVar.L0.k(menu, menuInflater);
                }
                if (zK) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(aVar);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                a aVar2 = (a) this.e.get(i);
                if (arrayList == null || !arrayList.contains(aVar2)) {
                    aVar2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z2;
    }

    public final void k0(IllegalStateException illegalStateException) {
        illegalStateException.getMessage();
        PrintWriter printWriter = new PrintWriter(new ao7());
        hx5 hx5Var = this.w;
        try {
            if (hx5Var != null) {
                hx5Var.E0.dump("  ", null, printWriter, new String[0]);
            } else {
                w("  ", null, printWriter, new String[0]);
            }
            throw illegalStateException;
        } catch (Exception unused) {
            throw illegalStateException;
        }
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.J = true;
        A(true);
        x();
        hx5 hx5Var = this.w;
        boolean z = hx5Var instanceof cbf;
        f fVar = this.c;
        if (z) {
            zIsChangingConfigurations = fVar.d.f;
        } else {
            Context context = hx5Var.B0;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.k.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((jd0) it.next()).a.iterator();
                while (it2.hasNext()) {
                    fVar.d.f((String) it2.next(), false);
                }
            }
        }
        u(-1);
        hx5 hx5Var2 = this.w;
        if (hx5Var2 instanceof wx9) {
            hx5Var2.z0(this.r);
        }
        hx5 hx5Var3 = this.w;
        if (hx5Var3 instanceof ix9) {
            hx5Var3.w0(this.q);
        }
        hx5 hx5Var4 = this.w;
        if (hx5Var4 instanceof nx9) {
            hx5Var4.x0(this.s);
        }
        hx5 hx5Var5 = this.w;
        if (hx5Var5 instanceof ox9) {
            hx5Var5.y0(this.t);
        }
        hx5 hx5Var6 = this.w;
        if ((hx5Var6 instanceof rl8) && this.y == null) {
            hx5Var6.v0(this.u);
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            this.i.e();
            this.g = null;
        }
        jg8 jg8Var = this.C;
        if (jg8Var != null) {
            jg8Var.C();
            this.D.C();
            this.E.C();
        }
    }

    public final void l0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.i.f(true);
                    if (Log.isLoggable("FragmentManager", 3)) {
                        toString();
                    }
                } else {
                    boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && P(this.y);
                    if (Log.isLoggable("FragmentManager", 3)) {
                        toString();
                    }
                    this.i.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(boolean z) {
        if (z && (this.w instanceof wx9)) {
            k0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null) {
                aVar.onLowMemory();
                if (z) {
                    aVar.L0.m(true);
                }
            }
        }
    }

    public final void n(boolean z, boolean z2) {
        if (z2 && (this.w instanceof nx9)) {
            k0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null && z2) {
                aVar.L0.n(z, true);
            }
        }
    }

    public final void o() {
        Iterator it = this.c.e().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.E0(aVar.q0());
                aVar.L0.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.v < 1) {
            return false;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null) {
                if (!aVar.Q0 ? (aVar.U0 && aVar.V0 && aVar.H0(menuItem)) ? true : aVar.L0.p(menuItem) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v < 1) {
            return;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null && !aVar.Q0) {
                aVar.L0.q();
            }
        }
    }

    public final void r(a aVar) {
        if (aVar != null) {
            if (aVar.equals(this.c.b(aVar.Y))) {
                aVar.J0.getClass();
                boolean zP = P(aVar);
                Boolean bool = aVar.z0;
                if (bool == null || bool.booleanValue() != zP) {
                    aVar.z0 = Boolean.valueOf(zP);
                    vx5 vx5Var = aVar.L0;
                    vx5Var.l0();
                    vx5Var.r(vx5Var.z);
                }
            }
        }
    }

    public final void s(boolean z, boolean z2) {
        if (z2 && (this.w instanceof ox9)) {
            k0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (a aVar : this.c.f()) {
            if (aVar != null && z2) {
                aVar.L0.s(z, true);
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean zT;
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (a aVar : this.c.f()) {
            if (aVar != null && O(aVar)) {
                if (aVar.Q0) {
                    zT = false;
                } else {
                    if (aVar.U0 && aVar.V0) {
                        aVar.J0(menu);
                        z = true;
                    } else {
                        z = false;
                    }
                    zT = aVar.L0.t(menu) | z;
                }
                if (zT) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        a aVar = this.y;
        if (aVar != null) {
            sb.append(aVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            hx5 hx5Var = this.w;
            if (hx5Var != null) {
                sb.append(hx5Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (e eVar : this.c.b.values()) {
                if (eVar != null) {
                    eVar.e = i;
                }
            }
            R(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((xa4) it.next()).h();
            }
            this.b = false;
            A(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v() {
        if (this.K) {
            this.K = false;
            j0();
        }
    }

    public final void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strG = hr1.g(str, "    ");
        f fVar = this.c;
        fVar.getClass();
        String str2 = str + "    ";
        HashMap map = fVar.b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (e eVar : map.values()) {
                printWriter.print(str);
                if (eVar != null) {
                    a aVar = eVar.c;
                    printWriter.println(aVar);
                    aVar.a0(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = fVar.a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                a aVar2 = (a) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(aVar2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                a aVar3 = (a) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(aVar3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                hd0 hd0Var = (hd0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(hd0Var.toString());
                hd0Var.g(strG, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.j.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (sx5) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void x() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((xa4) it.next()).h();
        }
    }

    public final void y(sx5 sx5Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (!this.J) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (Q()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(sx5Var);
                    c0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(boolean z) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.w == null) {
            if (!this.J) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.w.C0.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && Q()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }
}
