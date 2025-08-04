package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class vrf implements View.OnApplyWindowInsetsListener {
    public final u12 a;
    public nsf b;

    public vrf(View view, u12 u12Var) {
        nsf nsfVarB;
        this.a = u12Var;
        WeakHashMap weakHashMap = eaf.a;
        nsf nsfVarA = u9f.a(view);
        if (nsfVarA != null) {
            nsfVarB = (Build.VERSION.SDK_INT >= 30 ? new dsf(nsfVarA) : new csf(nsfVarA)).b();
        } else {
            nsfVarB = null;
        }
        this.b = nsfVarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        lsf lsfVar;
        if (!view.isLaidOut()) {
            this.b = nsf.f(view, windowInsets);
            return wrf.i(view, windowInsets);
        }
        nsf nsfVarF = nsf.f(view, windowInsets);
        if (this.b == null) {
            WeakHashMap weakHashMap = eaf.a;
            this.b = u9f.a(view);
        }
        if (this.b == null) {
            this.b = nsfVarF;
            return wrf.i(view, windowInsets);
        }
        u12 u12VarJ = wrf.j(view);
        if (u12VarJ != null && Objects.equals((WindowInsets) u12VarJ.b, windowInsets)) {
            return wrf.i(view, windowInsets);
        }
        nsf nsfVar = this.b;
        int i = 1;
        int i2 = 0;
        while (true) {
            lsfVar = nsfVarF.a;
            if (i > 256) {
                break;
            }
            if (!lsfVar.f(i).equals(nsfVar.a.f(i))) {
                i2 |= i;
            }
            i <<= 1;
        }
        if (i2 == 0) {
            return wrf.i(view, windowInsets);
        }
        nsf nsfVar2 = this.b;
        asf asfVar = new asf(i2, (i2 & 8) != 0 ? lsfVar.f(8).d > nsfVar2.a.f(8).d ? wrf.e : wrf.f : wrf.g, 160L);
        asfVar.a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(asfVar.a.a());
        qy6 qy6VarF = lsfVar.f(i2);
        qy6 qy6VarF2 = nsfVar2.a.f(i2);
        int iMin = Math.min(qy6VarF.a, qy6VarF2.a);
        int i3 = qy6VarF.b;
        int i4 = qy6VarF2.b;
        int iMin2 = Math.min(i3, i4);
        int i5 = qy6VarF.c;
        int i6 = qy6VarF2.c;
        int iMin3 = Math.min(i5, i6);
        int i7 = qy6VarF.d;
        int i8 = i2;
        int i9 = qy6VarF2.d;
        s5c s5cVar = new s5c(qy6.b(iMin, iMin2, iMin3, Math.min(i7, i9)), qy6.b(Math.max(qy6VarF.a, qy6VarF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)), false, 11);
        wrf.f(view, asfVar, windowInsets, false);
        duration.addUpdateListener(new urf(asfVar, nsfVarF, nsfVar2, i8, view));
        duration.addListener(new eh(asfVar, 6, view));
        afa.a(view, new kuf(6, view, asfVar, s5cVar, duration, false));
        this.b = nsfVarF;
        return wrf.i(view, windowInsets);
    }
}
