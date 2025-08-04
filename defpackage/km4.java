package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Size;
import android.view.ViewGroup;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class km4 implements pz3, Provider {
    public static final s59 y0 = new s59();
    public static volatile km4 z0;
    public Object X;
    public Object Y;
    public Object Z;
    public Object a;
    public Object b;
    public Object c;
    public Object o;
    public Object w0;
    public Object x0;

    public km4(Context context) {
        r7e r7eVar = new r7e(new b5(context, 29));
        this.b = new o58(context, 1);
        this.c = new v4b(context);
        this.o = new ud(context);
        ul7 ul7Var = new ul7();
        ul7Var.a = z3d.N(rda.a, qda.a);
        ul7Var.b = r7eVar;
        ul7Var.c = ez3.O(3, new q6e(5, ul7Var));
        this.X = ul7Var;
        this.Y = new jg8(r7eVar);
        grd grdVarA = hrd.a(g());
        this.Z = grdVarA;
        this.w0 = hrd.a(0);
        this.x0 = new t0c(grdVarA);
        this.a = "Chroma";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.km4 r6, long r7, defpackage.j4a r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof defpackage.im4
            if (r0 == 0) goto L13
            r0 = r10
            im4 r0 = (defpackage.im4) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            im4 r0 = new im4
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r7 = r0.Y
            j4a r9 = r0.X
            km4 r6 = r0.o
            defpackage.wx3.H(r10)
        L2c:
            r3 = r7
            r5 = r9
            goto L4d
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            defpackage.wx3.H(r10)
            r0.o = r6
            r0.X = r9
            r0.Y = r7
            r0.x0 = r3
            java.lang.Object r10 = r6.c
            lz2 r10 = (defpackage.lz2) r10
            java.lang.Object r10 = r10.a(r7, r0)
            if (r10 != r1) goto L2c
            goto L77
        L4d:
            java.lang.Object r6 = r6.Z
            t97 r6 = (defpackage.t97) r6
            java.lang.Object r6 = r6.getValue()
            pk r6 = (defpackage.pk) r6
            gy9 r6 = (defpackage.gy9) r6
            boolean r7 = r6.o(r3)
            if (r7 != 0) goto L60
            goto L75
        L60:
            bm4 r7 = new bm4
            g2b r8 = r6.z()
            j2b r8 = (defpackage.j2b) r8
            i03 r8 = r8.a
            long r1 = r8.n()
            r0 = r7
            r0.<init>(r1, r3, r5)
            defpackage.gy9.w(r6, r7)
        L75:
            jue r1 = defpackage.jue.a
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km4.a(km4, long, j4a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void c(ViewGroup viewGroup, pda pdaVar) {
        myc.J(myc.R(hhd.Q(new es(8, viewGroup), new o8(0), new p8(0, pdaVar)), new p8(1, pdaVar)));
    }

    public static /* synthetic */ void d(km4 km4Var, ViewGroup viewGroup) {
        pda pdaVarG = km4Var.g();
        km4Var.getClass();
        c(viewGroup, pdaVarG);
    }

    public ib0 b() {
        String strG = ((String) this.a) == null ? " mimeType" : "";
        if (((Integer) this.b) == null) {
            strG = strG.concat(" profile");
        }
        if (((kje) this.c) == null) {
            strG = hr1.g(strG, " inputTimebase");
        }
        if (((Size) this.o) == null) {
            strG = hr1.g(strG, " resolution");
        }
        if (((Integer) this.X) == null) {
            strG = hr1.g(strG, " colorFormat");
        }
        if (((jb0) this.Y) == null) {
            strG = hr1.g(strG, " dataSpace");
        }
        if (((Integer) this.Z) == null) {
            strG = hr1.g(strG, " frameRate");
        }
        if (((Integer) this.w0) == null) {
            strG = hr1.g(strG, " IFrameInterval");
        }
        if (((Integer) this.x0) == null) {
            strG = hr1.g(strG, " bitrate");
        }
        if (strG.isEmpty()) {
            return new ib0((String) this.a, ((Integer) this.b).intValue(), (kje) this.c, (Size) this.o, ((Integer) this.X).intValue(), (jb0) this.Y, ((Integer) this.Z).intValue(), ((Integer) this.w0).intValue(), ((Integer) this.x0).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    public otf e() {
        return (otf) this.x0;
    }

    public void f(xm8 xm8Var, int i, int i2) {
        s78 s78VarE = ((t78) this.x0).e();
        vo8 vo8Var = xm8Var.a;
        long j = vo8Var.c;
        if (s78VarE.d == vo8Var.x0) {
            if (s78VarE.c.containsAll((Set) this.w0)) {
                if (i > 0) {
                    long j2 = s78VarE.b;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                if (i2 > 0) {
                    long j3 = s78VarE.a;
                    if (j3 != 0) {
                        j = j3;
                    }
                }
            }
        }
        i22 i22Var = (i22) this.Z;
        yhd yhdVarL = ((gy9) ((pk) this.X)).L(new dt(i22Var.b.a, Long.valueOf(j), (Set) this.w0, Integer.valueOf(i), Integer.valueOf(i2)), cnc.d);
        lce lceVar = (lce) this.Y;
        lceVar.getClass();
        eb2 eb2Var = (eb2) yhdVarL.j(new ice(lceVar, 2, 0)).e();
        List listC = eb2Var.c();
        ((to8) this.a).g(i22Var.a, ((j2b) ((g2b) this.o)).a.s(), listC);
        t52 t52Var = (t52) this.c;
        t52Var.getClass();
        vo8 vo8Var2 = xm8Var.a;
        long j4 = vo8Var2.b;
        Set set = (Set) this.w0;
        long j5 = vo8Var2.o;
        long j6 = i22Var.a;
        t52Var.h(j6, false, new m52(t52Var, set, eb2Var, i2, j4, i, j5, j6));
    }

    public pda g() {
        pda pdaVarT = ((ul7) this.X).t(j());
        return pdaVarT == null ? rda.a : pdaVarT;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new vxe((Context) ((Provider) this.b).get(), (b39) ((Provider) this.c).get(), (a15) ((Provider) this.a).get(), (i37) ((Provider) this.o).get(), (Executor) ((Provider) this.X).get(), (m7e) ((Provider) this.Y).get(), (eye) ((Provider) this.Z).get(), (eye) ((Provider) this.w0).get(), (a03) ((Provider) this.x0).get());
    }

    @Override // defpackage.pz3
    public List h(long j, rg6 rg6Var, int i, int i2, long j2, long j3) {
        if (!(rg6Var instanceof xm8)) {
            udd.s("km4", "item must be instanceof Message", null);
            return Collections.emptyList();
        }
        xm8 xm8Var = (xm8) rg6Var;
        if (i2 > 0) {
            f(xm8Var, i2, 0);
        }
        if (i > 0) {
            f(xm8Var, 0, i);
        }
        return ((pz3) this.b).h(j, rg6Var, i, i2, j2, j3);
    }

    public boolean i() {
        bk9 bk9VarR = ((jg8) this.Y).r();
        if (bk9VarR instanceof wj9) {
            if (((int) ((Math.log10(gwf.i(((Number) ((grd) ((ud) this.o).c).getValue()).floatValue(), 0.0f, 10000.0f)) / 4) * 100)) > ((wj9) bk9VarR).b) {
                return false;
            }
        } else {
            if (bk9VarR instanceof zj9) {
                return ((zj9) bk9VarR).b();
            }
            if (bk9VarR.equals(ak9.b)) {
                if (((c33) ((grd) ((v4b) this.c).b).getValue()) != c33.b) {
                    return false;
                }
            } else if (!bk9VarR.equals(yj9.b)) {
                if (bk9VarR.equals(xj9.b)) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    public String j() {
        boolean zI = i();
        jg8 jg8Var = (jg8) this.Y;
        return zI ? jg8Var.s().getString("nighttheme", "one.me.sdk.design.OneMeThemeDark") : jg8Var.s().getString("maintheme", "one.me.sdk.design.OneMeThemeLight");
    }

    public void k(bk9 bk9Var) {
        jg8 jg8Var = (jg8) this.Y;
        SharedPreferences.Editor editorEdit = jg8Var.s().edit();
        bk9.a.getClass();
        editorEdit.putString("nightmode", y76.o(bk9Var));
        editorEdit.apply();
        ((hcd) jg8Var.b).g("nightmode");
    }

    public void l(String str) {
        ul7 ul7Var;
        pda pdaVarT;
        if (str.equals(g().getName()) || (pdaVarT = (ul7Var = (ul7) this.X).t(str)) == null) {
            return;
        }
        String name = pdaVarT.getName();
        ((ConcurrentHashMap) ((t97) ul7Var.c).getValue()).put(name, pdaVarT);
        Set set = (Set) ul7Var.a;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((pda) it.next()).getName().equals(name)) {
                    String name2 = pdaVarT.getName();
                    jg8 jg8Var = (jg8) this.Y;
                    SharedPreferences.Editor editorEdit = jg8Var.s().edit();
                    editorEdit.putString("maintheme", name2);
                    editorEdit.apply();
                    ((hcd) jg8Var.b).g("maintheme");
                    ((grd) this.Z).m(null, pdaVarT);
                    return;
                }
            }
        }
        ((SharedPreferences) ((t97) ul7Var.b).getValue()).edit();
        throw new el9("An operation is not implemented: Указать тут задачу с кастомными темами");
    }
}
