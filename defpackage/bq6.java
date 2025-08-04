package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class bq6 extends mye {
    public static final zp6 A = new zp6();
    public final int p;
    public final AtomicReference q;
    public final int r;
    public int s;
    public Rational t;
    public wnc u;
    public y1d v;
    public s86 w;
    public z9e x;
    public z1d y;
    public final c9 z;

    public bq6(cq6 cq6Var) {
        super(cq6Var);
        this.q = new AtomicReference(null);
        this.s = -1;
        this.t = null;
        this.z = new c9(12, this);
        cq6 cq6Var2 = (cq6) this.f;
        z80 z80Var = cq6.b;
        if (cq6Var2.l(z80Var)) {
            this.p = ((Integer) cq6Var2.h(z80Var)).intValue();
        } else {
            this.p = 1;
        }
        this.r = ((Integer) cq6Var2.d(cq6.x0, 0)).intValue();
        this.u = new wnc((aq6) cq6Var2.d(cq6.z0, null));
    }

    public static boolean I(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void F(boolean z) {
        z9e z9eVar;
        gt0.i();
        z1d z1dVar = this.y;
        if (z1dVar != null) {
            z1dVar.b();
            this.y = null;
        }
        s86 s86Var = this.w;
        if (s86Var != null) {
            s86Var.k();
            this.w = null;
        }
        if (z || (z9eVar = this.x) == null) {
            return;
        }
        z9eVar.b();
        this.x = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b2, code lost:
    
        if (r7.intValue() == 4101) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.y1d G(java.lang.String r19, defpackage.cq6 r20, defpackage.va0 r21) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq6.G(java.lang.String, cq6, va0):y1d");
    }

    public final int H() {
        int iIntValue;
        synchronized (this.q) {
            iIntValue = this.s;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((cq6) this.f).d(cq6.c, 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final void J(Executor executor, lv1 lv1Var) {
        int iRound;
        int i;
        int i2;
        int i3;
        int iIntValue;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            pa2.A().execute(new px4((Object) this, executor, (Object) lv1Var, 9));
            return;
        }
        gt0.i();
        if (H() == 3 && this.u.a == null) {
            throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
        }
        hu1 hu1VarC = c();
        Rect rect = null;
        if (hu1VarC == null) {
            lv1Var.y(new ImageCaptureException("Not bound to a valid Camera [" + this + "]", null));
            return;
        }
        z9e z9eVar = this.x;
        Objects.requireNonNull(z9eVar);
        Rect rect2 = this.i;
        va0 va0Var = this.g;
        Size size = va0Var != null ? va0Var.a : null;
        Objects.requireNonNull(size);
        if (rect2 != null) {
            rect = rect2;
        } else {
            Rational rational = this.t;
            if (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) {
                rect = new Rect(0, 0, size.getWidth(), size.getHeight());
            } else {
                hu1 hu1VarC2 = c();
                Objects.requireNonNull(hu1VarC2);
                int iH = h(hu1VarC2, false);
                Rational rational2 = new Rational(this.t.getDenominator(), this.t.getNumerator());
                if (!hqe.c(iH)) {
                    rational2 = this.t;
                }
                if (rational2 != null && rational2.floatValue() > 0.0f && !rational2.isNaN()) {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    float f = width;
                    float f2 = height;
                    float f3 = f / f2;
                    int numerator = rational2.getNumerator();
                    int denominator = rational2.getDenominator();
                    if (rational2.floatValue() > f3) {
                        int iRound2 = Math.round((f / numerator) * denominator);
                        i3 = (height - iRound2) / 2;
                        i2 = iRound2;
                        iRound = width;
                        i = 0;
                    } else {
                        iRound = Math.round((f2 / denominator) * numerator);
                        i = (width - iRound) / 2;
                        i2 = height;
                        i3 = 0;
                    }
                    rect = new Rect(i, i3, iRound + i, i2 + i3);
                }
                Objects.requireNonNull(rect);
            }
        }
        Matrix matrix = this.j;
        int iH2 = h(hu1VarC, false);
        cq6 cq6Var = (cq6) this.f;
        z80 z80Var = cq6.y0;
        if (cq6Var.l(z80Var)) {
            iIntValue = ((Integer) cq6Var.h(z80Var)).intValue();
        } else {
            int i4 = this.p;
            if (i4 == 0) {
                iIntValue = 100;
            } else {
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException(rf0.f(i4, "CaptureMode ", " is invalid"));
                }
                iIntValue = 95;
            }
        }
        fb0 fb0Var = new fb0(executor, lv1Var, rect, matrix, iH2, iIntValue, this.p, Collections.unmodifiableList(this.v.e));
        gt0.i();
        z9eVar.a.offer(fb0Var);
        z9eVar.c();
    }

    public final void K() {
        synchronized (this.q) {
            try {
                if (this.q.get() != null) {
                    return;
                }
                d().f(H());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mye
    public final pye f(boolean z, sye syeVar) {
        A.getClass();
        cq6 cq6Var = zp6.a;
        ia3 ia3VarA = syeVar.a(cq6Var.t(), this.p);
        if (z) {
            ia3VarA = ia3.s(ia3VarA, cq6Var);
        }
        if (ia3VarA == null) {
            return null;
        }
        return new cq6(hga.a(((hp6) l(ia3VarA)).b));
    }

    @Override // defpackage.mye
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.mye
    public final oye l(ia3 ia3Var) {
        return new hp6(fc9.e(ia3Var), 1);
    }

    @Override // defpackage.mye
    public final void s() {
        e07.o(c(), "Attached camera cannot be null");
        if (H() == 3) {
            hu1 hu1VarC = c();
            if ((hu1VarC != null ? hu1VarC.p().g() : -1) != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
            }
        }
    }

    @Override // defpackage.mye
    public final void t() {
        K();
        d().g(this.u);
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // defpackage.mye
    public final pye u(fu1 fu1Var, oye oyeVar) {
        Object objH;
        Object objH2;
        Object objH3;
        if (fu1Var.p().i(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            ia3 ia3VarO = oyeVar.o();
            z80 z80Var = cq6.w0;
            Object objH4 = Boolean.TRUE;
            hga hgaVar = (hga) ia3VarO;
            hgaVar.getClass();
            try {
                objH4 = hgaVar.h(z80Var);
            } catch (IllegalArgumentException unused) {
            }
            if (!bool.equals(objH4)) {
                ((fc9) oyeVar.o()).j(cq6.w0, Boolean.TRUE);
            }
        }
        ia3 ia3VarO2 = oyeVar.o();
        Boolean bool2 = Boolean.TRUE;
        z80 z80Var2 = cq6.w0;
        Object objH5 = Boolean.FALSE;
        hga hgaVar2 = (hga) ia3VarO2;
        hgaVar2.getClass();
        try {
            objH5 = hgaVar2.h(z80Var2);
        } catch (IllegalArgumentException unused2) {
        }
        boolean zEquals = bool2.equals(objH5);
        Object objH6 = null;
        if (zEquals) {
            if (c() != null) {
                c().h().v();
            }
            try {
                objH3 = hgaVar2.h(cq6.X);
            } catch (IllegalArgumentException unused3) {
                objH3 = null;
            }
            Integer num = (Integer) objH3;
            z = num == null || num.intValue() == 256;
            if (!z) {
                ((fc9) ia3VarO2).j(cq6.w0, Boolean.FALSE);
            }
        }
        ia3 ia3VarO3 = oyeVar.o();
        z80 z80Var3 = cq6.X;
        hga hgaVar3 = (hga) ia3VarO3;
        hgaVar3.getClass();
        try {
            objH = hgaVar3.h(z80Var3);
        } catch (IllegalArgumentException unused4) {
            objH = null;
        }
        Integer num2 = (Integer) objH;
        if (num2 != null) {
            if (c() != null) {
                c().h().v();
            }
            ((fc9) oyeVar.o()).j(qq6.z, Integer.valueOf(z ? 35 : num2.intValue()));
        } else {
            ia3 ia3VarO4 = oyeVar.o();
            z80 z80Var4 = cq6.Y;
            hga hgaVar4 = (hga) ia3VarO4;
            hgaVar4.getClass();
            try {
                objH2 = hgaVar4.h(z80Var4);
            } catch (IllegalArgumentException unused5) {
                objH2 = null;
            }
            if (Objects.equals(objH2, 1)) {
                ((fc9) oyeVar.o()).j(qq6.z, 4101);
                ((fc9) oyeVar.o()).j(qq6.A, zq4.c);
            } else if (z) {
                ((fc9) oyeVar.o()).j(qq6.z, 35);
            } else {
                ia3 ia3VarO5 = oyeVar.o();
                z80 z80Var5 = br6.I;
                hga hgaVar5 = (hga) ia3VarO5;
                hgaVar5.getClass();
                try {
                    objH6 = hgaVar5.h(z80Var5);
                } catch (IllegalArgumentException unused6) {
                }
                List list = (List) objH6;
                if (list == null) {
                    ((fc9) oyeVar.o()).j(qq6.z, 256);
                } else if (I(256, list)) {
                    ((fc9) oyeVar.o()).j(qq6.z, 256);
                } else if (I(35, list)) {
                    ((fc9) oyeVar.o()).j(qq6.z, 35);
                }
            }
        }
        return oyeVar.r();
    }

    @Override // defpackage.mye
    public final void w() {
        wnc wncVar = this.u;
        wncVar.c();
        wncVar.b();
        z9e z9eVar = this.x;
        if (z9eVar != null) {
            z9eVar.b();
        }
    }

    @Override // defpackage.mye
    public final va0 x(ia3 ia3Var) {
        this.v.a(ia3Var);
        Object[] objArr = {this.v.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        uwb uwbVarA = this.g.a();
        uwbVarA.e = ia3Var;
        return uwbVarA.i();
    }

    @Override // defpackage.mye
    public final va0 y(va0 va0Var, va0 va0Var2) {
        y1d y1dVarG = G(e(), (cq6) this.f, va0Var);
        this.v = y1dVarG;
        Object[] objArr = {y1dVarG.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        p();
        return va0Var;
    }

    @Override // defpackage.mye
    public final void z() {
        wnc wncVar = this.u;
        wncVar.c();
        wncVar.b();
        z9e z9eVar = this.x;
        if (z9eVar != null) {
            z9eVar.b();
        }
        F(false);
        d().g(null);
    }
}
