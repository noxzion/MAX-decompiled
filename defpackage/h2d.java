package defpackage;

import android.accounts.Account;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class h2d implements yx4, s3e {
    public final Object X;
    public final Object Y;
    public Object Z;
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object o;

    public h2d(int i) {
        switch (i) {
            case 3:
                this.a = new le4(0);
                this.b = new le4(0);
                this.c = new le4(0);
                this.o = new le4(0);
                this.X = new le4(0);
                this.Y = new le4(0);
                this.Z = new ygd();
                break;
            default:
                this.a = new AtomicInteger(0);
                this.b = new AtomicInteger(0);
                this.c = new AtomicInteger(0);
                this.o = new AtomicInteger(0);
                this.X = new AtomicInteger(0);
                this.Y = new AtomicInteger(0);
                this.Z = new AtomicInteger(0);
                new ConcurrentHashMap();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zx4 a(int r17) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2d.a(int):zx4");
    }

    public void b() {
        ((le4) this.a).a = -1L;
        ((le4) this.b).a = -1L;
        ((le4) this.c).a = -1L;
        ((le4) this.o).a = -1L;
        ((le4) this.X).a = -1L;
        ((le4) this.Y).a = -1L;
    }

    @Override // defpackage.s3e
    public Object get() {
        g90 g90Var = (g90) this.X;
        int i = g90Var.d;
        Range range = y4e.p;
        Range range2 = (Range) this.Z;
        int iIntValue = !Objects.equals(range2, range) ? ((Integer) range2.clamp(Integer.valueOf(i))).intValue() : i;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(i);
        boolean zEquals = Objects.equals(range2, range);
        Object obj = range2;
        if (!zEquals) {
            obj = "<UNSPECIFIED>";
        }
        String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", numValueOf, numValueOf2, obj);
        Range range3 = ((mb0) this.c).c;
        int i2 = ((zq4) this.Y).b;
        Size size = (Size) this.o;
        int i3 = iIntValue;
        int iC = t2f.c(g90Var.c, i2, g90Var.h, i3, g90Var.d, size.getWidth(), g90Var.e, size.getHeight(), g90Var.f, range3);
        String str = (String) this.a;
        int i4 = g90Var.g;
        jb0 jb0VarA = t2f.a(i4, str);
        km4 km4VarD = ib0.d();
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        km4VarD.a = str;
        kje kjeVar = (kje) this.b;
        if (kjeVar == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        km4VarD.c = kjeVar;
        km4VarD.o = size;
        km4VarD.x0 = Integer.valueOf(iC);
        km4VarD.Z = Integer.valueOf(iIntValue);
        km4VarD.b = Integer.valueOf(i4);
        km4VarD.Y = jb0VarA;
        return km4VarD.b();
    }

    @Override // defpackage.yx4
    public boolean o(int i) {
        return a(i) != null;
    }

    @Override // defpackage.yx4
    public zx4 r(int i) {
        return a(i);
    }

    public h2d(Account account, Set set, String str, String str2) {
        efd efdVar = efd.a;
        this.a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.b = setEmptySet;
        Map mapEmptyMap = Collections.emptyMap();
        this.o = str;
        this.X = str2;
        this.Y = efdVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = mapEmptyMap.values().iterator();
        if (!it.hasNext()) {
            this.c = Collections.unmodifiableSet(hashSet);
        } else {
            hr1.r(it.next());
            throw null;
        }
    }

    public h2d(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, r7e r7eVar) {
        this.a = new g2d(t97Var);
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = r7eVar;
        this.X = t97Var5;
        this.Y = t97Var6;
        this.Z = new r7e(new r9c(1, t97Var4));
    }

    public h2d(String str, kje kjeVar, mb0 mb0Var, Size size, g90 g90Var, zq4 zq4Var, Range range) {
        this.a = str;
        this.b = kjeVar;
        this.c = mb0Var;
        this.o = size;
        this.X = g90Var;
        this.Y = zq4Var;
        this.Z = range;
    }

    public h2d(f2b f2bVar, ArrayList arrayList, Set set, List list) {
        sr1 sr1Var = r3f.o;
        this.Y = new HashMap();
        this.Z = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zq4 zq4Var = (zq4) it.next();
            if (!zq4Var.b()) {
                throw new IllegalArgumentException("Contains non-fully specified DynamicRange: " + zq4Var);
            }
        }
        this.a = f2bVar;
        this.b = new HashSet(arrayList);
        this.o = new HashSet(set);
        this.c = new HashSet(list);
        this.X = sr1Var;
    }
}
