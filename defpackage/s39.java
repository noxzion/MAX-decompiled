package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.util.Size;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class s39 {
    public Object a;
    public Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;

    public s39(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, jg8 jg8Var) {
        this.a = jg8Var;
        this.b = t97Var;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var2;
    }

    public static void a(y54 y54Var, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setEntrySet = y54Var.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.tp6 b(defpackage.a10 r29, defpackage.o10 r30) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s39.b(a10, o10):tp6");
    }

    public c2d c() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.d;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        y1d y1dVarD = y1d.d((r39) this.c, size);
        y1dVarD.b.c = 1;
        cs6 cs6Var = new cs6(surface);
        this.a = cs6Var;
        ct0.a(ct0.A(cs6Var.e), new qe4(surface, 26, surfaceTexture), pa2.j());
        y1dVarD.b((cs6) this.a, zq4.d, -1);
        z1d z1dVar = (z1d) this.f;
        if (z1dVar != null) {
            z1dVar.b();
        }
        z1d z1dVar2 = new z1d(new fp6(2, this));
        this.f = z1dVar2;
        y1dVarD.f = z1dVar2;
        return y1dVarD.c();
    }

    public cw0 d(String str) {
        return (cw0) ((HashMap) this.a).get(str);
    }

    public cw0 e(String str) {
        HashMap map = (HashMap) this.a;
        cw0 cw0Var = (cw0) map.get(str);
        if (cw0Var != null) {
            return cw0Var;
        }
        SparseArray sparseArray = (SparseArray) this.b;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        cw0 cw0Var2 = new cw0(iKeyAt, str, y54.c);
        map.put(str, cw0Var2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.d).put(iKeyAt, true);
        ((ew0) this.e).q(cw0Var2);
        return cw0Var2;
    }

    public void f(long j) {
        ew0 ew0Var;
        ew0 ew0Var2 = (ew0) this.e;
        ew0Var2.i(j);
        ew0 ew0Var3 = (ew0) this.f;
        if (ew0Var3 != null) {
            ew0Var3.i(j);
        }
        boolean zF = ew0Var2.f();
        SparseArray sparseArray = (SparseArray) this.b;
        HashMap map = (HashMap) this.a;
        if (zF || (ew0Var = (ew0) this.f) == null || !ew0Var.f()) {
            ew0Var2.j(map, sparseArray);
        } else {
            ((ew0) this.f).j(map, sparseArray);
            ew0Var2.a(map);
        }
        ew0 ew0Var4 = (ew0) this.f;
        if (ew0Var4 != null) {
            ew0Var4.k();
            this.f = null;
        }
    }

    public void g(String str) {
        HashMap map = (HashMap) this.a;
        cw0 cw0Var = (cw0) map.get(str);
        if (cw0Var != null && cw0Var.c.isEmpty() && cw0Var.d.isEmpty()) {
            map.remove(str);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.d;
            int i = cw0Var.a;
            boolean z = sparseBooleanArray.get(i);
            ((ew0) this.e).p(cw0Var, z);
            SparseArray sparseArray = (SparseArray) this.b;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.c).put(i, true);
            }
        }
    }

    public synchronized void h(iqe iqeVar) {
        try {
            oyb.k(((AtomicInteger) this.e).getAndDecrement() > 0);
            wx wxVarA = ((iqe) this.f).a();
            if (!oze.a(iqeVar.b, ((iqe) this.d).b)) {
                wxVarA.b(iqeVar.b);
            }
            if (!oze.a(iqeVar.c, ((iqe) this.d).c)) {
                wxVarA.d(iqeVar.c);
            }
            int i = iqeVar.a;
            iqe iqeVar2 = (iqe) this.d;
            if (i != iqeVar2.a) {
                wxVarA.a = i;
            }
            int i2 = iqeVar.d;
            if (i2 != iqeVar2.d) {
                wxVarA.b = i2;
            }
            iqe iqeVarA = wxVarA.a();
            this.f = iqeVarA;
            if (((AtomicInteger) this.e).get() == 0 && !((iqe) this.d).equals((iqe) this.f)) {
                ((h8e) ((zd6) this.c)).d(new ii4(this, 23, iqeVarA));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean i(a10 a10Var, o10 o10Var) {
        if (!a10Var.X && o10Var.n.b()) {
            int i = zp4.o;
            long jM = ((lqc) ((f03) ((t97) this.b).getValue())).m();
            eq4 eq4Var = eq4.MILLISECONDS;
            if (zp4.c(zp4.g(mt0.Q(jM, eq4Var), mt0.Q(o10Var.o, eq4Var)), gpa.a) > 0) {
                return true;
            }
        }
        return false;
    }

    public void j() {
        ((ew0) this.e).h((HashMap) this.a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.c;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.b).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.d).clear();
    }

    public s39(j93 j93Var, qh7 qh7Var, zd6 zd6Var, iqe iqeVar) {
        this.a = j93Var;
        this.b = qh7Var;
        this.c = zd6Var;
        this.d = iqeVar;
        this.f = iqeVar;
        this.e = new AtomicInteger();
    }

    public s39(et1 et1Var, si4 si4Var, ar1 ar1Var) {
        Size size;
        g4e g4eVar = new g4e();
        Size size2 = null;
        this.f = null;
        this.c = new r39();
        this.e = ar1Var;
        Size[] sizeArrO = et1Var.b().o(34);
        if (sizeArrO == null) {
            size = new Size(0, 0);
        } else {
            if (g4eVar.a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                ArrayList arrayList = new ArrayList();
                for (Size size3 : sizeArrO) {
                    if (g4e.c.compare(size3, g4e.b) >= 0) {
                        arrayList.add(size3);
                    }
                }
                sizeArrO = (Size[]) arrayList.toArray(new Size[0]);
            }
            List listAsList = Arrays.asList(sizeArrO);
            Collections.sort(listAsList, new xb4(10));
            Size sizeE = si4Var.e();
            long jMin = Math.min(sizeE.getWidth() * sizeE.getHeight(), 307200L);
            int length = sizeArrO.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Size size4 = sizeArrO[i];
                long width = size4.getWidth() * size4.getHeight();
                if (width == jMin) {
                    size = size4;
                    break;
                } else if (width <= jMin) {
                    i++;
                    size2 = size4;
                } else if (size2 != null) {
                    size = size2;
                }
            }
            size = (Size) listAsList.get(0);
        }
        this.d = size;
        Objects.toString(size);
        this.b = c();
    }

    public s39(File file) {
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        ew0 ew0Var = new ew0(new File(file, "cached_content_index.exi"), 0);
        int i = mze.a;
        this.e = ew0Var;
        this.f = null;
    }

    public s39(ryc rycVar, vd6 vd6Var, Handler handler, s30 s30Var, xe6 xe6Var, xe6 xe6Var2) {
        this.a = rycVar;
        this.b = vd6Var;
        this.c = handler;
        this.d = s30Var;
        this.e = xe6Var;
        this.f = xe6Var2;
    }
}
