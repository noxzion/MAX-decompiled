package defpackage;

import android.util.SparseArray;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class nqe implements zs {
    public final int a;
    public final gs4 b;
    public final j93 c;
    public final iqe d;
    public final gf6 e;
    public final k4f f;
    public final s39 g;
    public final pv0 h;
    public long i;
    public final /* synthetic */ oqe j;

    public nqe(oqe oqeVar, int i, j93 j93Var, iqe iqeVar, gf6 gf6Var, k4f k4fVar, s39 s39Var, pv0 pv0Var) {
        this.j = oqeVar;
        this.a = i;
        this.b = (gs4) ((hs4) j93Var.a.get(i)).a.get(0);
        this.c = j93Var;
        this.d = iqeVar;
        this.e = gf6Var;
        this.f = k4fVar;
        this.g = s39Var;
        this.h = pv0Var;
    }

    public final void a(xu5 xu5Var) throws ExportException {
        xu5 xu5Var2;
        boolean z;
        int iR = pfa.r(xu5Var.n);
        oqe oqeVar = this.j;
        oyb.k(((qjc) ((SparseArray) oqeVar.m.b).get(iR)) == null);
        stf stfVar = oqeVar.m;
        SparseArray sparseArray = ((lqe) ((ArrayList) stfVar.a).get(this.a)).a;
        oyb.k(oze.l(sparseArray, iR));
        xu5 xu5Var3 = (xu5) sparseArray.get(iR);
        String str = xu5Var.n;
        boolean zH = c49.h(str);
        j93 j93Var = this.c;
        if (zH) {
            stfVar.I(1, new y50(xu5Var3, xu5Var, this.d, this.b, j93Var.c.a, this.e, oqeVar.d, oqeVar.o, this.g));
            return;
        }
        if (c49.k(str)) {
            boolean z2 = this.d.d == 1;
            z23 z23Var = xu5Var3.A;
            if (z23Var == null || !z23Var.e()) {
                z23Var = z23.h;
            }
            if (z2 && z23.g(z23Var)) {
                z23Var = z23.h;
            }
            uu5 uu5VarA = xu5Var3.a();
            uu5VarA.z = z23Var;
            xu5Var2 = new xu5(uu5VarA);
        } else {
            if (!c49.i(str)) {
                throw ExportException.e(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            uu5 uu5VarA2 = xu5Var.a();
            z23 z23Var2 = xu5Var.A;
            if (z23Var2 == null || !z23Var2.e()) {
                z23Var2 = z23.h;
            }
            uu5VarA2.z = z23Var2;
            xu5Var2 = new xu5(uu5VarA2);
        }
        xu5 xu5Var4 = xu5Var2;
        lk9 lk9Var = j93Var.b;
        ws6 ws6Var = j93Var.c.b;
        xle xleVar = new xle(2, this);
        ArrayList arrayList = (ArrayList) stfVar.a;
        if (arrayList.size() < 2) {
            z = false;
        } else {
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (oze.l(((lqe) arrayList.get(i2)).a, 2)) {
                    i++;
                }
            }
            z = i > 1;
        }
        stfVar.I(2, new n8f(oqeVar.a, xu5Var4, this.d, lk9Var, ws6Var, this.f, oqeVar.d, oqeVar.o, xleVar, this.g, this.h, oqeVar.h, z));
    }

    @Override // defpackage.zs
    public final void b(int i) {
        if (i <= 0) {
            d(ExportException.a(new IllegalStateException("AssetLoader instances must provide at least 1 track."), MultiFileUploader.MSG_TRY_UPLOAD_NEXT));
            return;
        }
        synchronized (this.j.l) {
            stf stfVar = this.j.m;
            ((lqe) ((ArrayList) stfVar.a).get(this.a)).b = i;
        }
    }

    @Override // defpackage.zs
    public final ojc c(xu5 xu5Var) {
        synchronized (this.j.l) {
            try {
                if (!this.j.m.w()) {
                    return null;
                }
                final int iR = pfa.r(xu5Var.n);
                SparseArray sparseArray = (SparseArray) this.j.m.c;
                oyb.k(oze.l(sparseArray, iR));
                int i = 0;
                if (((Boolean) sparseArray.get(iR)).booleanValue()) {
                    stf stfVar = this.j.m;
                    oyb.j("Primary track can only be queried after all tracks are added.", stfVar.w());
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) stfVar.a;
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        if (oze.l(((lqe) arrayList.get(i2)).a, iR)) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 == this.a) {
                        a(xu5Var);
                    }
                } else {
                    e(iR);
                }
                qjc qjcVar = (qjc) ((SparseArray) this.j.m.b).get(iR);
                if (qjcVar == null) {
                    return null;
                }
                final ob6 ob6VarJ = qjcVar.j(this.b, xu5Var, this.a);
                mx9 mx9Var = new mx9() { // from class: mqe
                    @Override // defpackage.mx9
                    public final void b(gs4 gs4Var, long j, xu5 xu5Var2, boolean z) {
                        int i3 = iR;
                        ob6 ob6Var = ob6VarJ;
                        nqe nqeVar = this.a;
                        if (nqeVar.j.c) {
                            synchronized (nqeVar.j.l) {
                                try {
                                    if (!nqeVar.j.m.J(nqeVar.a) || i3 != 2) {
                                        if (!((hs4) nqeVar.c.a.get(nqeVar.a)).b) {
                                            boolean z2 = true;
                                            oyb.j("MediaItem duration required for sequence looping could not be extracted.", j != -9223372036854775807L);
                                            nqeVar.i += j;
                                            synchronized (nqeVar.j.q) {
                                                if (z) {
                                                    try {
                                                        oqe oqeVar = nqeVar.j;
                                                        oqeVar.v--;
                                                    } finally {
                                                    }
                                                }
                                                if (nqeVar.j.v != 0) {
                                                    z2 = false;
                                                }
                                                if (nqeVar.i > nqeVar.j.u || z2) {
                                                    oqe oqeVar2 = nqeVar.j;
                                                    oqeVar2.u = Math.max(nqeVar.i, oqeVar2.u);
                                                    for (int i4 = 0; i4 < nqeVar.j.k.size(); i4++) {
                                                        ((fyc) nqeVar.j.k.get(i4)).j(nqeVar.j.u, z2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        ob6Var.b(gs4Var, j, xu5Var2, z);
                    }
                };
                fyc fycVar = (fyc) this.j.k.get(this.a);
                fycVar.getClass();
                oyb.d(iR == 1 || iR == 2);
                HashMap map = fycVar.i;
                oyb.d(map.get(Integer.valueOf(iR)) == null);
                map.put(Integer.valueOf(iR), mx9Var);
                SparseArray sparseArray2 = (SparseArray) this.j.m.o;
                sparseArray2.put(iR, Integer.valueOf(oze.l(sparseArray2, iR) ? 1 + ((Integer) sparseArray2.get(iR)).intValue() : 1));
                stf stfVar2 = this.j.m;
                int i3 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) stfVar2.a;
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (oze.l(((lqe) arrayList2.get(i)).a, iR)) {
                        i3++;
                    }
                    i++;
                }
                if (((Integer) ((SparseArray) stfVar2.o).get(iR)).intValue() == i3) {
                    this.j.g();
                    this.j.j.a(2, qjcVar).b();
                }
                return ob6VarJ;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zs
    public final void d(ExportException exportException) {
        oqe oqeVar = this.j;
        oqeVar.g();
        oqeVar.j.b(exportException, 4, 2, 0).b();
    }

    public final void e(int i) {
        oqe oqeVar = this.j;
        oyb.k(((qjc) ((SparseArray) oqeVar.m.b).get(i)) == null);
        stf stfVar = oqeVar.m;
        SparseArray sparseArray = ((lqe) ((ArrayList) stfVar.a).get(this.a)).a;
        oyb.k(oze.l(sparseArray, i));
        stfVar.I(i, new dx4((xu5) sparseArray.get(i), this.d, oqeVar.o, this.g, oqeVar.h));
    }

    @Override // defpackage.zs
    public final void f(long j) {
    }

    @Override // defpackage.zs
    public final boolean g(int i, xu5 xu5Var) {
        boolean zH;
        int iR = pfa.r(xu5Var.n);
        synchronized (this.j.l) {
            try {
                stf stfVar = this.j.m;
                int i2 = this.a;
                stfVar.getClass();
                int iR2 = pfa.r(xu5Var.n);
                SparseArray sparseArray = ((lqe) ((ArrayList) stfVar.a).get(i2)).a;
                boolean z = true;
                oyb.k(!oze.l(sparseArray, iR2));
                sparseArray.put(iR2, xu5Var);
                if (this.j.m.w()) {
                    stf stfVar2 = this.j.m;
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) stfVar2.a;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        SparseArray sparseArray2 = ((lqe) arrayList.get(i3)).a;
                        if (oze.l(sparseArray2, 1)) {
                            i4 = 1;
                        }
                        if (sparseArray2.indexOfKey(2) >= 0) {
                            i5 = 1;
                        }
                        i3++;
                    }
                    int i6 = i4 + i5;
                    ad9 ad9Var = this.j.o;
                    if (ad9Var.r != 2) {
                        oyb.j("The track count cannot be changed after adding track formats.", ad9Var.e.size() == 0);
                        ad9Var.w = i6;
                    }
                    ((AtomicInteger) this.g.e).set(i6);
                }
                zH = h(i, xu5Var);
                if (!zH && pfa.r(xu5Var.n) == 2) {
                    pfa.v(this.j.o, this.b.g.b, xu5Var);
                }
                SparseArray sparseArray3 = (SparseArray) this.j.m.c;
                if (oze.l(sparseArray3, iR)) {
                    if (zH != ((Boolean) sparseArray3.get(iR)).booleanValue()) {
                        z = false;
                    }
                    oyb.k(z);
                } else {
                    sparseArray3.put(iR, Boolean.valueOf(zH));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zH;
    }

    public final boolean h(int i, xu5 xu5Var) {
        boolean z = (i & 1) != 0;
        int iR = pfa.r(xu5Var.n);
        if (!z) {
            return true;
        }
        oqe oqeVar = this.j;
        if (iR == 1) {
            return pfa.C(xu5Var, this.c, this.a, this.d, oqeVar.d, oqeVar.o);
        }
        if (iR == 2) {
            if (pfa.D(xu5Var, this.c, this.a, this.d, oqeVar.d, oqeVar.o)) {
                return true;
            }
            v58 v58Var = this.b.a.e;
            if (v58Var.a > 0 && !v58Var.g) {
                return true;
            }
        }
        return false;
    }
}
