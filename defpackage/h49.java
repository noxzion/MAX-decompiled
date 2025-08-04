package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class h49 extends m18 {
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final r7e i;

    public h49(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        super(t97Var6, t97Var3);
        this.e = t97Var;
        this.f = t97Var2;
        this.g = t97Var4;
        this.h = t97Var5;
        this.i = new r7e(new xq(21, t97Var));
    }

    @Override // defpackage.m18
    public final gr8 a() {
        List list = (List) ((AtomicReference) this.c).get();
        jw6 jw6Var = new jw6();
        int size = list.size();
        iw6[] iw6VarArr = new iw6[size];
        for (int i = 0; i < size; i++) {
            g49 g49Var = (g49) list.get(i);
            iw6 iw6Var = new iw6();
            try {
                iw6Var.a = g49Var.a;
                iw6Var.b = g49Var.b.toString();
                CharSequence charSequence = g49Var.c;
                String string = charSequence != null ? charSequence.toString() : null;
                String str = "";
                if (string == null) {
                    string = "";
                }
                iw6Var.c = string;
                iw6Var.d = g49Var.d;
                Object[] objArr = g49Var.e;
                if (objArr != null) {
                    iw6Var.q = (mw6[]) objArr;
                }
                String str2 = g49Var.g;
                if (str2 == null) {
                    str2 = "";
                }
                iw6Var.e = str2;
                iw6Var.f = g49Var.h;
                iw6Var.g = g49Var.i;
                iw6Var.h = g49Var.j;
                iw6Var.i = g49Var.k;
                iw6Var.j = g49Var.l;
                iw6Var.k = g49Var.m;
                iw6Var.l = g49Var.n;
                Long l = g49Var.o;
                iw6Var.m = l != null ? l.longValue() : -1L;
                String str3 = g49Var.r;
                if (str3 == null) {
                    str3 = "";
                }
                iw6Var.n = str3;
                byte[] bArr = g49Var.s;
                if (bArr == null) {
                    bArr = iu7.o;
                }
                iw6Var.o = bArr;
                CharSequence charSequence2 = g49Var.f;
                String string2 = charSequence2 != null ? charSequence2.toString() : null;
                if (string2 != null) {
                    str = string2;
                }
                iw6Var.p = str;
                iw6Var.r = g49Var.p;
                iw6Var.s = g49Var.q.toString();
                iw6Var.t = g49Var.u;
            } catch (Throwable th) {
                udd.s(g49.class.getName(), "toProto error", th);
            }
            iw6VarArr[i] = iw6Var;
        }
        jw6Var.a = iw6VarArr;
        return jw6Var;
    }

    @Override // defpackage.m18
    public final dy b() {
        return (dy) this.i.getValue();
    }

    @Override // defpackage.m18
    public final Boolean e(byte[] bArr) {
        Object kccVar;
        e13 e13VarD;
        File file = new File(((mg5) ((bf5) this.e.getValue())).c(), "chats_v1");
        try {
            kccVar = Boolean.valueOf(file.exists() ? file.delete() : false);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Object obj = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = obj;
        }
        if (((Boolean) kccVar).booleanValue()) {
            String strC = c();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Y, strC, "prev file " + file + " deleted!", null);
            }
        }
        long jNanoTime = System.nanoTime();
        String strC2 = c();
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.Y, strC2, "loadData start", null);
        }
        el8 el8Var = ((fr6) this.f.getValue()).f;
        try {
            try {
                jw6 jw6Var = (jw6) gr8.mergeFrom(new jw6(), bArr);
                int length = jw6Var.a.length;
                ArrayList arrayList = new ArrayList(length);
                Object[] objArrCopyOf = length == 0 ? swb.b : new Object[length];
                iw6[] iw6VarArr = jw6Var.a;
                int i = 0;
                int i2 = 0;
                while (i2 < iw6VarArr.length) {
                    int i3 = i2 + 1;
                    try {
                        g49 g49VarB = fja.b(iw6VarArr[i2], new e98(7, this));
                        arrayList.add(g49VarB);
                        String str = g49VarB.r;
                        if (str == null) {
                            i2 = i3;
                        } else {
                            vb0 vb0Var = bz9.a;
                            tr6 tr6VarB = bz9.b(str, dz9.a, 4);
                            int i4 = i + 1;
                            if (objArrCopyOf.length < i4) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, (objArrCopyOf.length * 3) / 2));
                            }
                            objArrCopyOf[i] = tr6VarB;
                            zm0 zm0VarD = ((fr6) this.f.getValue()).d(tr6VarB, this);
                            byte[] bArr2 = g49VarB.s;
                            if (bArr2 != null) {
                                ((en0) this.h.getValue()).getClass();
                                Bitmap bitmapA = en0.a(bArr2);
                                if (bitmapA != null && mn0.d(bitmapA) != 0 && (e13VarD = el8Var.d(zm0VarD, e13.o0(CloseableStaticBitmap.of(bitmapA, ((g0b) ((t97) this.b).getValue()).a(), et6.d, 0)))) != null) {
                                    e13VarD.close();
                                }
                            }
                            i2 = i3;
                            i = i4;
                        }
                    } catch (ArrayIndexOutOfBoundsException e) {
                        throw new NoSuchElementException(e.getMessage());
                    }
                }
                ((AtomicReference) this.c).set(arrayList);
                for (int i5 = 0; i5 < i; i5++) {
                    ((fr6) this.f.getValue()).f((tr6) objArrCopyOf[i5], this);
                }
                String strC3 = c();
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    tn7 tn7Var = tn7.Y;
                    int i6 = zp4.o;
                    fn6Var3.d(tn7Var, strC3, "loadData finish ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
                }
                return Boolean.TRUE;
            } catch (InterruptedException e2) {
                throw e2;
            } catch (Throwable th2) {
                udd.s(c(), "fail to parse", th2);
                Boolean bool = Boolean.FALSE;
                String strC4 = c();
                fn6 fn6Var4 = udd.e;
                if (fn6Var4 != null && fn6Var4.c()) {
                    tn7 tn7Var2 = tn7.Y;
                    int i7 = zp4.o;
                    fn6Var4.d(tn7Var2, strC4, "loadData finish ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
                }
                return bool;
            }
        } catch (Throwable th3) {
            String strC5 = c();
            fn6 fn6Var5 = udd.e;
            if (fn6Var5 != null && fn6Var5.c()) {
                tn7 tn7Var3 = tn7.Y;
                int i8 = zp4.o;
                fn6Var5.d(tn7Var3, strC5, "loadData finish ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
            }
            throw th3;
        }
    }
}
