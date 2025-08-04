package defpackage;

import android.location.Location;
import android.os.Looper;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class yd9 implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ be9 b;

    public /* synthetic */ yd9(be9 be9Var, int i) {
        this.a = i;
        this.b = be9Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        av7 av7Var;
        String strD;
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        int i = 3;
        boolean z2 = true;
        int i2 = 2;
        final be9 be9Var = this.b;
        switch (this.a) {
            case 1:
                av7 av7Var2 = (av7) obj;
                be9Var.getClass();
                long j = av7Var2.c;
                if (j != 0) {
                    ConcurrentHashMap concurrentHashMap2 = be9Var.c;
                    av7 av7Var3 = (av7) concurrentHashMap2.get(Long.valueOf(j));
                    if (av7Var3 != null) {
                        zu7 zu7VarA = av7Var3.a();
                        zu7VarA.f = av7Var2.f;
                        zu7VarA.g = av7Var2.g;
                        zu7VarA.i = av7Var2.i;
                        concurrentHashMap2.put(Long.valueOf(av7Var3.c), new av7(zu7VarA));
                        be9Var.e2();
                        break;
                    }
                } else {
                    be9Var.I0 = av7Var2;
                    be9Var.f2();
                    break;
                }
                break;
            case 2:
                be9Var.w0.getClass();
                dx7 dx7Var = new dx7(new ay7[]{hx7.a, new ay7() { // from class: zd9
                    @Override // defpackage.ay7
                    public final void a(wx7 wx7Var) {
                        be9 be9Var2 = be9Var;
                        av7 av7Var4 = be9Var2.A0;
                        if (av7Var4 == null || !av7Var4.h) {
                            wx7Var.a(Collections.emptyList());
                            return;
                        }
                        be9Var2.w0.getClass();
                        hx7 hx7Var = hx7.a;
                        ar8 ar8Var = ar8.a;
                        ar8 ar8Var2 = (ar8) hx7Var.d(ar8Var);
                        if (ar8Var2 == ar8Var) {
                            wx7Var.a(Collections.emptyList());
                        } else {
                            wx7Var.a(Collections.singletonList(ar8Var2));
                        }
                    }
                }}, 1);
                dd9 dd9Var = new dd9(10);
                int i3 = an5.a;
                fja.D(i3, "bufferSize");
                ho5 ho5Var = new ho5(new cn5(new rn5(dx7Var, dd9Var, i3), new dd9(11)), 1);
                mbe mbeVar = be9Var.D0;
                mbeVar.getClass();
                yhd yhdVarI = ho5Var.m(((nbe) mbeVar).a()).i(de.a());
                pn1 pn1Var = new pn1(new yd9(be9Var, 3), 2, new yd9(be9Var, 5));
                yhdVarI.k(pn1Var);
                be9Var.X.a(pn1Var);
                break;
            case 3:
                List list = (List) obj;
                be9Var.getClass();
                udd.p("be9", "invalidateLiveLocations %s", list);
                ConcurrentHashMap concurrentHashMap3 = be9Var.c;
                Iterator it = concurrentHashMap3.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    dm7 dm7Var = dm7.Z;
                    av7 av7Var4 = be9Var.A0;
                    if (!zHasNext) {
                        ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                        Iterator it2 = list.iterator();
                        while (true) {
                            boolean zHasNext2 = it2.hasNext();
                            ev7 ev7Var = ev7.c;
                            if (!zHasNext2) {
                                final boolean z3 = be9Var.G0.d == 3;
                                be9Var.b2(new rf3() { // from class: ae9
                                    @Override // defpackage.rf3
                                    public final void accept(Object obj2) {
                                        fm7 fm7Var = (fm7) obj2;
                                        fm7Var.b = z3;
                                        fm7Var.m = false;
                                        fm7Var.n = false;
                                        fm7Var.p = 0L;
                                        fm7Var.q = 0L;
                                        fm7Var.r = false;
                                    }
                                });
                                if (concurrentHashMap4.size() == 1) {
                                    av7 av7Var5 = (av7) concurrentHashMap4.values().iterator().next();
                                    if (be9Var.G0.h != av7Var5.c) {
                                        zu7 zu7VarA2 = av7Var5.a();
                                        zu7VarA2.d = ev7Var;
                                        concurrentHashMap4.put(Long.valueOf(av7Var5.c), new av7(zu7VarA2));
                                        be9Var.b2(new bi0(av7Var5, 2));
                                    }
                                }
                                long j2 = be9Var.G0.h;
                                if (j2 != 0 && (av7Var = (av7) concurrentHashMap4.get(Long.valueOf(j2))) != null) {
                                    be9Var.g2(av7Var.c);
                                    if (be9Var.J0 && be9Var.G0.o == -1) {
                                        af9 af9Var = (af9) ((ge9) be9Var.b);
                                        dm7 dm7Var2 = av7Var.a;
                                        af9Var.B(dm7Var2.a, dm7Var2.b, false);
                                    }
                                }
                                be9Var.h2(null);
                                be9Var.e2();
                                break;
                            } else {
                                ((ar8) it2.next()).getClass();
                                if (((av7) concurrentHashMap4.get(0L)) == null && (av7Var4 == null || av7Var4.h || av7Var4.c != 0)) {
                                    if (be9Var.x0 == 0) {
                                        strD = be9Var.z0;
                                    } else {
                                        tf3 tf3VarI = be9Var.B0.i(0L, false);
                                        strD = tf3VarI != null ? tf3VarI.d() : "";
                                    }
                                    zu7 zu7Var = new zu7(dm7Var);
                                    zu7Var.b = 0L;
                                    zu7Var.c = 0L;
                                    zu7Var.j = 0L;
                                    zu7Var.h = true;
                                    zu7Var.e = strD;
                                    zu7Var.k = false;
                                    if (0 != be9Var.G0.h) {
                                        ev7Var = ev7.b;
                                    }
                                    zu7Var.d = ev7Var;
                                    zu7Var.l = "";
                                    av7 av7Var6 = new av7(zu7Var);
                                    concurrentHashMap4.put(0L, av7Var6);
                                    be9Var.L0.c(av7Var6);
                                }
                            }
                        }
                    } else {
                        Map.Entry entry = (Map.Entry) it.next();
                        av7 av7Var7 = (av7) entry.getValue();
                        Long l = (Long) entry.getKey();
                        long jLongValue = l.longValue();
                        if (jLongValue != 0 && av7Var7.h) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    ((ar8) it3.next()).getClass();
                                    if (jLongValue == 0) {
                                        dm7 dm7Var3 = av7Var7.a;
                                        ConcurrentHashMap concurrentHashMap5 = concurrentHashMap3;
                                        boolean zF = ((od) be9Var.Z).f(dm7Var3.a, dm7Var3.b, 1.401298464324817E-45d, 1.401298464324817E-45d);
                                        boolean z4 = av7Var7.k ^ z2;
                                        zu7 zu7VarA3 = av7Var7.a();
                                        zu7VarA3.a = dm7Var;
                                        zu7VarA3.j = 0L;
                                        zu7VarA3.h = z2;
                                        zu7VarA3.k = false;
                                        Long lValueOf = Long.valueOf(av7Var7.c);
                                        av7 av7Var8 = new av7(zu7VarA3);
                                        concurrentHashMap = concurrentHashMap5;
                                        concurrentHashMap.put(lValueOf, av7Var8);
                                        av7 av7Var9 = (av7) concurrentHashMap.get(l);
                                        if (av7Var9 != null && (av7Var9.i || !zF || !z4)) {
                                            be9Var.L0.c(av7Var9);
                                        }
                                        z = true;
                                    }
                                } else {
                                    concurrentHashMap = concurrentHashMap3;
                                    z = false;
                                }
                            }
                            if ((av7Var4 == null || av7Var4.c != jLongValue) && !z) {
                                it.remove();
                            }
                            concurrentHashMap3 = concurrentHashMap;
                            z2 = true;
                        }
                    }
                }
                break;
            case 4:
            default:
                be9Var.getClass();
                be9Var.b2(new jv1(i2, (Boolean) obj));
                be9Var.h2(null);
                break;
            case 5:
                be9Var.getClass();
                Locale locale = Locale.ENGLISH;
                udd.s("be9", "Can't get getActiveLiveLocations for chat " + be9Var.y0, (Throwable) obj);
                break;
            case 6:
                be9Var.K0.c(Boolean.TRUE);
                break;
            case 7:
                be9Var.Y.a(be9Var);
                be9Var.b2(new cv1(be9Var, i, (Boolean) obj));
                be9Var.h2(null);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) throws IOException {
        double d;
        double d2;
        float f;
        List<av7> list;
        av7 av7Var = (av7) obj;
        be9 be9Var = this.b;
        be9Var.getClass();
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            throw new RuntimeException("This thread is main!");
        }
        long j = av7Var.c;
        hm7 hm7Var = be9Var.G0;
        if (j != hm7Var.h || hm7Var.o == -1 || (list = (List) be9Var.o.get(Long.valueOf(j))) == null) {
            d = 1.401298464324817E-45d;
            d2 = 1.401298464324817E-45d;
        } else {
            for (av7 av7Var2 : list) {
                if (av7Var2.j == be9Var.G0.o) {
                    dm7 dm7Var = av7Var2.a;
                    d = dm7Var.a;
                    d2 = dm7Var.b;
                    break;
                }
            }
            d = 1.401298464324817E-45d;
            d2 = 1.401298464324817E-45d;
        }
        if (d == 1.401298464324817E-45d || d2 == 1.401298464324817E-45d) {
            dm7 dm7Var2 = av7Var.a;
            d = dm7Var2.a;
            d2 = dm7Var2.b;
        }
        dm7 dm7Var3 = be9Var.H0;
        String strC = ((od) be9Var.Z).c(d, d2, dm7Var3.a, dm7Var3.b);
        if (av7Var.c == 0 || !be9Var.H0.a()) {
            f = -1.0f;
        } else {
            dm7 dm7Var4 = be9Var.H0;
            float[] fArr = new float[1];
            Location.distanceBetween(d, d2, dm7Var4.a, dm7Var4.b, fArr);
            f = fArr[0];
        }
        zu7 zu7VarA = av7Var.a();
        zu7VarA.f = strC;
        zu7VarA.g = f;
        zu7VarA.i = false;
        return new av7(zu7VarA);
    }
}
