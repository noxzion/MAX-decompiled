package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;

/* loaded from: classes2.dex */
public final class tz0 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public tz0(CallAnalyticsSender callAnalyticsSender, ez2 ez2Var, fje fjeVar) {
        this.b = callAnalyticsSender;
        this.c = ez2Var;
        this.d = fjeVar;
        this.a = true;
        this.h = new nfc(5, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List a(java.util.Collection r6, defpackage.raf r7, defpackage.u81 r8) {
        /*
            r5 = this;
            boolean r0 = r8.g
            raf r1 = defpackage.raf.a
            hw4 r2 = defpackage.hw4.a
            if (r0 != 0) goto Ld
            if (r7 != r1) goto Ld
        La:
            r8 = r2
            goto L7d
        Ld:
            raf r3 = defpackage.raf.c
            if (r0 == 0) goto L2a
            if (r7 != r3) goto L2a
            b65 r4 = r8.e
            boolean r4 = r4 instanceof defpackage.a65
            if (r4 == 0) goto L2a
            lg7 r8 = defpackage.hwf.c()
            r8.addAll(r6)
            u91 r0 = defpackage.u91.a
            r8.add(r0)
            lg7 r8 = defpackage.hwf.a(r8)
            goto L7d
        L2a:
            boolean r4 = r8.l
            if (r0 == 0) goto L6a
            if (r7 != r3) goto L6a
            if (r4 != 0) goto L6a
            lg7 r0 = defpackage.hwf.c()
            r0.addAll(r6)
            ete r1 = r8.b
            if (r1 == 0) goto L65
            boolean r1 = r1 instanceof defpackage.uk1
            if (r1 == 0) goto L65
            boolean r1 = r5.a
            if (r1 == 0) goto L65
            java.lang.Object r1 = r5.e
            u81 r1 = (defpackage.u81) r1
            b65 r1 = r1.e
            boolean r1 = r1 instanceof defpackage.x55
            if (r1 != 0) goto L65
            t91 r1 = new t91
            java.lang.String r8 = r8.k
            if (r8 == 0) goto L5a
            java.lang.String r8 = defpackage.at7.W(r8)
            goto L5b
        L5a:
            r8 = 0
        L5b:
            if (r8 != 0) goto L5f
            java.lang.String r8 = ""
        L5f:
            r1.<init>(r8)
            r0.add(r1)
        L65:
            lg7 r8 = defpackage.hwf.a(r0)
            goto L7d
        L6a:
            if (r0 == 0) goto L79
            if (r7 != r1) goto L79
            if (r4 != 0) goto L74
            boolean r0 = r5.a
            if (r0 != 0) goto L79
        L74:
            boolean r8 = r8.o
            if (r8 == 0) goto L79
            goto La
        L79:
            java.util.List r8 = defpackage.o23.s0(r6)
        L7d:
            int r7 = r7.ordinal()
            r0 = 1
            r1 = 0
            if (r7 == 0) goto Lae
            if (r7 == r0) goto Lbd
            r6 = 2
            if (r7 != r6) goto La8
            lg7 r6 = defpackage.hwf.c()
            java.lang.Object r5 = r5.d
            t97 r5 = (defpackage.t97) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.util.ArrayList r5 = defpackage.au7.a(r8, r5, r0, r1)
            r6.addAll(r5)
            lg7 r2 = defpackage.hwf.a(r6)
            goto Lbd
        La8:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        Lae:
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto Lb5
            goto Lbd
        Lb5:
            int r5 = r6.size()
            java.util.ArrayList r2 = defpackage.au7.a(r8, r5, r0, r1)
        Lbd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz0.a(java.util.Collection, raf, u81):java.util.List");
    }

    public hmd b(Map map, ws7 ws7Var, List list, le1 le1Var) {
        s91 s91Var;
        u81 u81Var = (u81) this.e;
        bga bgaVarF = null;
        if (u81Var.s) {
            return null;
        }
        if (u81Var.q == hy7.b) {
            b65 b65Var = u81Var.e;
            if (!((b65Var instanceof v55) || (b65Var instanceof u55) || (b65Var instanceof w55)) && !u81Var.g) {
                if ((((raf) this.f) == raf.a) && (s91Var = (s91) map.get(le1Var)) != null) {
                    bgaVarF = au7.f(s91Var, true, u81Var.m, false);
                }
            }
        }
        return new hmd(list, ws7Var, bgaVarF);
    }

    public ws7 c(raf rafVar, Map map, le1 le1Var) {
        ws7 ws7Var;
        Object next;
        y11 y11Var = ((u81) this.e).f;
        Object obj = null;
        if (y11Var != null) {
            Long l = y11Var.a;
            ws7Var = new ws7(y11Var.c, y11Var.b, l != null ? new le1(l.longValue(), 0) : null, false, false, false, false, null, false, false, 3, null, null);
        } else {
            ws7Var = null;
        }
        u81 u81Var = (u81) this.e;
        Map map2 = (Map) this.i;
        s91 s91Var = (s91) map2.get((le1) this.h);
        if (s91Var == null && (s91Var = (s91) map2.get(u81Var.p)) == null) {
            Iterator it = map2.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                le1 le1Var2 = (le1) next;
                if (!hhd.f(le1Var2, u81Var.h != null ? r10.a.getId() : null)) {
                    break;
                }
            }
            s91Var = (s91) map2.get(next);
            if (s91Var == null) {
                s91Var = (s91) o23.W(map2.values());
            }
        }
        u81 u81Var2 = (u81) this.e;
        if (u81Var2.i.a() || rafVar == raf.c) {
            return null;
        }
        raf rafVar2 = raf.a;
        t97 t97Var = (t97) this.c;
        boolean z = u81Var2.g;
        if (!z && rafVar == rafVar2 && le1Var == null) {
            Iterator it2 = map.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (!((s91) next2).A0) {
                    obj = next2;
                    break;
                }
            }
            s91 s91Var2 = (s91) obj;
            if (s91Var2 != null) {
                return au7.e(s91Var2, (u81) this.e, (xk1) t97Var.getValue());
            }
        } else if (!z && rafVar == rafVar2) {
            Iterator it3 = map.values().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (!hhd.f(((s91) next3).a, le1Var)) {
                    obj = next3;
                    break;
                }
            }
            s91 s91Var3 = (s91) obj;
            if (s91Var3 != null) {
                return au7.e(s91Var3, (u81) this.e, (xk1) t97Var.getValue());
            }
        } else if (s91Var != null) {
            return au7.e(s91Var, (u81) this.e, (xk1) t97Var.getValue());
        }
        return ws7Var;
    }

    public tz0(t97 t97Var, ync yncVar) {
        this.b = yncVar;
        this.c = t97Var;
        this.d = ez3.O(3, new nl1(3, this));
        this.e = new u81();
        this.f = raf.a;
        this.a = true;
        this.i = iw4.a;
    }
}
