package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import com.facebook.animated.gif.GifImage;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class h54 implements wm4 {
    public final x3a a;
    public final ScheduledExecutorService b;
    public final ExecutorService c;
    public final b69 d;
    public final mxa e;
    public final fv3 f;
    public final o3e g;
    public final o3e h;
    public final o3e i;
    public final o3e j;
    public final o3e k;
    public final o3e l;

    public h54(x3a x3aVar, aue aueVar, wyc wycVar, RealtimeSinceBootClock realtimeSinceBootClock, mxa mxaVar, fv3 fv3Var, xe xeVar, xe xeVar2, uz3 uz3Var, uz3 uz3Var2, uz3 uz3Var3, uz3 uz3Var4) {
        this.a = x3aVar;
        this.b = aueVar;
        this.c = wycVar;
        this.d = realtimeSinceBootClock;
        this.e = mxaVar;
        this.f = fv3Var;
        this.g = xeVar;
        this.h = xeVar2;
        this.i = uz3Var;
        this.k = uz3Var3;
        this.j = uz3Var2;
        this.l = uz3Var4;
    }

    @Override // defpackage.wm4
    public final Drawable a(b13 b13Var) {
        GifImage gifImage;
        stf stfVar;
        rm0 e06Var;
        j54 j54Var;
        ii5 ii5Var = null;
        if (!(b13Var instanceof z03)) {
            return null;
        }
        z03 z03Var = (z03) b13Var;
        synchronized (z03Var) {
            stf stfVar2 = z03Var.o;
            gifImage = stfVar2 == null ? null : (GifImage) stfVar2.a;
        }
        synchronized (z03Var) {
            stfVar = z03Var.o;
        }
        stfVar.getClass();
        Bitmap.Config config = gifImage != null ? gifImage.a : null;
        GifImage gifImage2 = (GifImage) stfVar.a;
        ue ueVarR = this.a.r(stfVar, new Rect(0, 0, gifImage2.k(), gifImage2.h()));
        za6 za6Var = new za6(ueVarR);
        int iIntValue = ((Integer) this.g.get()).intValue();
        if (iIntValue == 1) {
            e06Var = new e06(new j8e(new cg(stfVar.hashCode(), false), this.f), true);
        } else if (iIntValue == 2) {
            e06Var = new e06(new j8e(new cg(stfVar.hashCode(), false), this.f), false);
        } else if (iIntValue != 3) {
            e06Var = new oa2();
        } else {
            gz5 gz5Var = new gz5();
            gz5Var.a = -1;
            e06Var = gz5Var;
        }
        o3e o3eVar = this.i;
        te teVar = new te(e06Var, ueVarR, ((Boolean) o3eVar.get()).booleanValue());
        int iIntValue2 = ((Integer) this.h.get()).intValue();
        mxa mxaVar = this.e;
        if (iIntValue2 > 0) {
            ii5Var = new ii5(iIntValue2, 0);
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            ExecutorService executorService = this.c;
            j54 j54Var2 = new j54();
            j54Var2.a = mxaVar;
            j54Var2.b = teVar;
            j54Var2.c = config;
            j54Var2.o = executorService;
            j54Var2.X = new SparseArray();
            j54Var = j54Var2;
        } else {
            j54Var = null;
        }
        lm0 lm0Var = new lm0(this.e, e06Var, za6Var, teVar, ((Boolean) o3eVar.get()).booleanValue(), ((Boolean) o3eVar.get()).booleanValue() ? new bfe((String) stfVar.b, za6Var, teVar, new cz5(mxaVar, ((Integer) this.k.get()).intValue(), ((Integer) this.l.get()).intValue()), ((Boolean) this.j.get()).booleanValue()) : ii5Var, j54Var);
        b69 b69Var = this.d;
        ScheduledExecutorService scheduledExecutorService = this.b;
        wf wfVar = new wf();
        wfVar.c = lm0Var;
        wfVar.a = false;
        wfVar.Z = new re(1, wfVar);
        wfVar.Y = lm0Var;
        wfVar.o = b69Var;
        wfVar.X = scheduledExecutorService;
        return new se(wfVar);
    }

    @Override // defpackage.wm4
    public final boolean b(b13 b13Var) {
        return b13Var instanceof z03;
    }
}
