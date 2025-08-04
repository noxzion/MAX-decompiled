package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class s49 extends m18 {
    public final int e;
    public final t97 f;
    public final r7e g;

    public s49(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        super(t97Var2, t97Var3);
        this.e = 12;
        this.f = t97Var4;
        this.g = new r7e(new xq(22, t97Var));
    }

    @Override // defpackage.m18
    public final gr8 a() {
        List listN0 = o23.n0((Iterable) ((AtomicReference) this.c).get(), this.e);
        lw6 lw6Var = new lw6();
        int size = listN0.size();
        kw6[] kw6VarArr = new kw6[size];
        for (int i = 0; i < size; i++) {
            r49 r49Var = (r49) listN0.get(i);
            ArrayList arrayListB = ((qhb) this.f.getValue()).b(r49Var.b);
            mw6[] mw6VarArr = arrayListB != null ? (mw6[]) arrayListB.toArray(new mw6[0]) : null;
            kw6 kw6Var = new kw6();
            kw6Var.a = r49Var.a;
            kw6Var.b = r49Var.b.toString();
            kw6Var.c = r49Var.c.a;
            kw6Var.d = z3d.p(r49Var.d);
            if (mw6VarArr != null && mw6VarArr.length != 0) {
                kw6Var.e = mw6VarArr;
            }
            kw6VarArr[i] = kw6Var;
        }
        lw6Var.a = kw6VarArr;
        return lw6Var;
    }

    @Override // defpackage.m18
    public final dy b() {
        return (dy) this.g.getValue();
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.m18
    public final Boolean e(byte[] bArr) {
        long jNanoTime = System.nanoTime();
        String strC = c();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Y, strC, "loadData start", null);
        }
        try {
            try {
                try {
                    lw6 lw6Var = (lw6) gr8.mergeFrom(new lw6(), bArr);
                    ArrayList arrayList = new ArrayList(lw6Var.a.length);
                    kw6[] kw6VarArr = lw6Var.a;
                    int i = 0;
                    while (i < kw6VarArr.length) {
                        int i2 = i + 1;
                        try {
                            kw6 kw6Var = kw6VarArr[i];
                            String str = kw6Var.a;
                            CharSequence charSequenceA = ((qhb) this.f.getValue()).a(kw6Var.b, kw6Var.e);
                            int i3 = kw6Var.c;
                            arrayList.add(new r49(str, charSequenceA, i3 == 0 ? dv3.b : new dv3(i3), z3d.r(kw6Var.d)));
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    }
                    ((AtomicReference) this.c).set(arrayList);
                    String strC2 = c();
                    fn6 fn6Var2 = udd.e;
                    if (fn6Var2 != null && fn6Var2.c()) {
                        tn7 tn7Var = tn7.Y;
                        int i4 = zp4.o;
                        fn6Var2.d(tn7Var, strC2, "loadData finish ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
                    }
                    return Boolean.TRUE;
                } catch (InterruptedException e2) {
                    throw e2;
                }
            } catch (Throwable unused) {
                Boolean bool = Boolean.FALSE;
                String strC3 = c();
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    tn7 tn7Var2 = tn7.Y;
                    int i5 = zp4.o;
                    fn6Var3.d(tn7Var2, strC3, "loadData finish ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
                }
                return bool;
            }
        } catch (Throwable th) {
            String strC4 = c();
            fn6 fn6Var4 = udd.e;
            if (fn6Var4 != null && fn6Var4.c()) {
                tn7 tn7Var3 = tn7.Y;
                int i6 = zp4.o;
                fn6Var4.d(tn7Var3, strC4, "loadData finish ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
            }
            throw th;
        }
    }
}
