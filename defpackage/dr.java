package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class dr extends taf {
    public static final /* synthetic */ k77[] N0;
    public volatile Map A0;
    public volatile Map B0;
    public volatile ud0 C0;
    public volatile ud0 D0;
    public final e3 E0;
    public final t97 F0;
    public final t97 G0;
    public bq H0;
    public final grd I0;
    public final t0c J0;
    public final l05 K0;
    public final grd L0;
    public final t0c M0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final t97 b;
    public final kp c;
    public final t97 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final km4 z0;

    static {
        hc9 hc9Var = new hc9(dr.class, "updateSelectedTheme", "getUpdateSelectedTheme()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        N0 = new k77[]{hc9Var};
    }

    public dr(t97 t97Var, j2b j2bVar, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8) {
        bq bqVar;
        this.b = t97Var;
        this.c = j2bVar.c;
        this.o = t97Var2;
        this.X = t97Var3;
        this.Y = t97Var4;
        this.Z = t97Var5;
        this.w0 = t97Var6;
        this.x0 = t97Var7;
        this.y0 = t97Var8;
        km4 km4VarN = km4.y0.n(t());
        this.z0 = km4VarN;
        iw4 iw4Var = iw4.a;
        this.A0 = iw4Var;
        this.B0 = iw4Var;
        this.E0 = hwf.t();
        this.F0 = ez3.O(3, new xq(0, t97Var8));
        this.G0 = ez3.O(3, new x2(t97Var8, 2, this));
        bk9 bk9VarR = ((jg8) km4VarN.Y).r();
        if ((bk9VarR instanceof wj9) || (bk9VarR instanceof zj9) || bk9VarR.equals(ak9.b)) {
            bqVar = bq.a;
        } else if (bk9VarR.equals(xj9.b)) {
            bqVar = bq.b;
        } else {
            if (!bk9VarR.equals(yj9.b)) {
                throw new NoWhenBranchMatchedException();
            }
            bqVar = bq.c;
        }
        this.H0 = bqVar;
        List listS0 = o23.s0(bq.X);
        ArrayList arrayList = new ArrayList(q23.H(listS0, 10));
        Iterator it = listS0.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            bq bqVar2 = (bq) it.next();
            if (bqVar2 == this.H0) {
                z = true;
            }
            arrayList.add(new dq(bqVar2, Boolean.valueOf(z)));
        }
        grd grdVarA = hrd.a(arrayList);
        this.I0 = grdVarA;
        this.J0 = new t0c(grdVarA);
        this.K0 = new l05(0);
        grd grdVarA2 = hrd.a(hw4.a);
        this.L0 = grdVarA2;
        this.M0 = new t0c(grdVarA2);
        if (v()) {
            s(true, true);
            s(false, false);
        } else {
            s(false, true);
            s(true, false);
        }
    }

    public final xm8 q(int i, String str) {
        return rp8.a((rp8) this.Z.getValue(), new vo8(i, 0L, 0L, 0L, ((j2b) u()).a.m(), ((j2b) u()).a.s(), 0L, str, bp8.Z, ls8.ACTIVE, ((j2b) u()).a.m(), null, null, null, 0, 0, 0L, null, null, null, false, 0, 0, 2, 0L, 0L, null, 0, 0L, 0, 0, 0L, new ArrayList(), null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.zq
            if (r0 == 0) goto L13
            r0 = r12
            zq r0 = (defpackage.zq) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            zq r0 = new zq
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            dr r11 = r0.o
            defpackage.wx3.H(r12)
            goto L5a
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            defpackage.wx3.H(r12)
            r0.o = r11
            r0.Z = r3
            t97 r12 = r11.y0
            java.lang.Object r12 = r12.getValue()
            pae r12 = (defpackage.pae) r12
            n3a r12 = (defpackage.n3a) r12
            ju3 r12 = r12.b()
            c6 r2 = new c6
            r4 = 8
            r2.<init>(r4, r11)
            c07 r4 = new c07
            r5 = 0
            r4.<init>(r2, r5)
            java.lang.Object r12 = defpackage.xs7.U(r12, r4, r0)
            if (r12 != r1) goto L5a
            return r1
        L5a:
            r5 = r12
            i22 r5 = (defpackage.i22) r5
            android.content.Context r12 = r11.t()
            int r0 = defpackage.ky9.g
            java.lang.String r12 = defpackage.d8.u(r12, r0)
            r0 = -2
            xm8 r7 = r11.q(r0, r12)
            android.content.Context r12 = r11.t()
            int r0 = defpackage.ky9.f
            java.lang.String r12 = defpackage.d8.u(r12, r0)
            r0 = -1
            xm8 r6 = r11.q(r0, r12)
            sj2 r12 = new sj2
            dcf r8 = defpackage.dcf.X
            t97 r0 = r11.x0
            java.lang.Object r0 = r0.getValue()
            r9 = r0
            sw8 r9 = (defpackage.sw8) r9
            km4 r11 = r11.z0
            pda r11 = r11.g()
            c33 r11 = r11.g()
            int r11 = r11.ordinal()
            if (r11 == 0) goto La8
            if (r11 == r3) goto La4
            r0 = 2
            if (r11 != r0) goto L9e
            goto La8
        L9e:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        La4:
            jk9 r11 = defpackage.jk9.b
        La6:
            r10 = r11
            goto Lab
        La8:
            kk9 r11 = defpackage.kk9.b
            goto La6
        Lab:
            r4 = r12
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void s(boolean z, boolean z2) {
        taf.n(this, ((n3a) ((pae) this.y0.getValue())).b(), null, new ar(this, z, z2, null), 2);
    }

    public final Context t() {
        return (Context) this.o.getValue();
    }

    public final g2b u() {
        return (g2b) this.b.getValue();
    }

    public final boolean v() {
        return ((xce) this.X.getValue()).e();
    }

    public final void w() {
        String str = pb6.e0.e;
        jg8 jg8Var = (jg8) this.z0.Y;
        SharedPreferences.Editor editorEdit = jg8Var.s().edit();
        editorEdit.putString("nighttheme", str);
        editorEdit.apply();
        ((hcd) jg8Var.b).g("nighttheme");
        t97 t97Var = this.X;
        xce xceVar = (xce) t97Var.getValue();
        xceVar.A0 = null;
        xceVar.b.c.l("app.night.theme", str);
        jg8 jg8Var2 = (jg8) km4.y0.n(xceVar.a).Y;
        SharedPreferences.Editor editorEdit2 = jg8Var2.s().edit();
        editorEdit2.putString("nighttheme", str);
        editorEdit2.apply();
        ((hcd) jg8Var2.b).g("nighttheme");
        ((xce) t97Var.getValue()).b(true);
    }

    public final void x() {
        String str = x04.e0.e;
        this.c.l("app.theme", str);
        this.z0.l(str);
        ((xce) this.X.getValue()).a(str, true);
    }

    public final void y(boolean z, ud0 ud0Var, g32 g32Var, s16 s16Var) {
        if (hhd.f(ud0Var, g32Var.b)) {
            return;
        }
        s16Var.invoke();
        z();
        taf.n(this, ((n3a) ((pae) this.y0.getValue())).b(), null, new br(g32Var, z, this, null), 2);
    }

    public final void z() {
        qod qodVarN = taf.n(this, ((n3a) ((pae) this.y0.getValue())).b(), null, new cr(this, null), 2);
        this.E0.o1(this, N0[0], qodVarN);
    }
}
