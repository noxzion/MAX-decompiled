package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.webrtc.HardwareVideoEncoderFactory;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;

/* loaded from: classes2.dex */
public final class k40 implements ne8 {
    public Object X;
    public Object Y;
    public Object Z;
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;
    public Object o;
    public Object w0;

    public /* synthetic */ k40(ere ereVar, ViewGroup viewGroup, Object obj, View view, Object obj2, boolean z, Object obj3, int i) {
        this.a = i;
        this.w0 = ereVar;
        this.c = viewGroup;
        this.o = obj;
        this.X = view;
        this.Y = obj2;
        this.b = z;
        this.Z = obj3;
    }

    @Override // defpackage.ne8
    public void a(yfd yfdVar) {
        mfd mfdVar;
        yfd yfdVar2 = (yfd) this.w0;
        if (yfdVar2 == null) {
            return;
        }
        if (!yfdVar2.equals(yfdVar) || this.b) {
            if (((gx0) ((c9) this.o).b).O1) {
                this.b = true;
                return;
            }
            gx0 gx0Var = (gx0) ((c9) this.o).b;
            if (gx0Var.R0) {
                if ((gx0Var.F0 || gx0Var.s()) && (mfdVar = ((gx0) ((vle) this.c).a).Z) != null) {
                    fe1 fe1Var = (fe1) this.Y;
                    mfdVar.d(new rfd(yfdVar, fe1Var != null && fe1Var.u, fe1Var != null && fe1Var.v), false, null, (ax0) this.Z);
                    this.w0 = yfdVar;
                    this.b = false;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.at1 b(defpackage.qu1 r19) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.b(qu1):at1");
    }

    @Override // defpackage.ne8
    public void c(yfd yfdVar) {
        this.w0 = yfdVar;
    }

    public void d(jba jbaVar) {
        a7e callback;
        int iOrdinal = jbaVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
            }
            b7e b7eVar = (b7e) this.X;
            if (b7eVar != null && (callback = b7eVar.getCallback()) != null) {
                ((j8e) callback).y();
            }
            iba ibaVar = (iba) this.Y;
            if (ibaVar != null) {
                ibaVar.J(jbaVar);
                return;
            }
            return;
        }
        b7e b7eVar2 = (b7e) this.X;
        if (b7eVar2 != null) {
            zu4 zu4Var = new zu4(this, 25, jbaVar);
            a7e a7eVar = b7eVar2.o;
            if (a7eVar == null) {
                return;
            }
            j8e j8eVar = (j8e) a7eVar;
            if (((hca) j8eVar.c).getHeight() > 0) {
                b7eVar2.c(j8eVar.p(), j8eVar.q(), new nya(zu4Var, 23, a7eVar), new opd(11), new z6e(b7eVar2, 1));
            }
            b7eVar2.invalidate();
        }
    }

    public void e() {
        if (this.b) {
            return;
        }
        if (((Long) this.Z) != null) {
            ((xwb) this.X).log((String) this.Y, "Duplicate accept event");
        }
        ((fje) ((eje) this.c)).getClass();
        this.Z = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public void f() {
        if (this.b) {
            return;
        }
        Long l = (Long) this.Z;
        if (l == null) {
            ((xwb) this.X).log((String) this.Y, "Data is received but accept event wasn't triggered");
            return;
        }
        ((fje) ((eje) this.c)).getClass();
        ((x41) ((w41) this.o)).c("first_media_received", EventItemValueKt.toEventItemValue(SystemClock.elapsedRealtime() - l.longValue()), new EventItemsMap(Collections.singletonMap("call_type", EventItemValueKt.toEventItemValue((String) this.w0))));
        this.b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            Method dump skipped, instructions count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.g():void");
    }

    public void h() {
        if (((Long) this.Z) == null || this.b) {
            return;
        }
        this.b = true;
        ((i03) ((f03) ((t97) this.Y).getValue())).i("app.audio_onboarding_ended", true);
    }

    public String toString() {
        switch (this.a) {
            case 5:
                return d59.c(this);
            default:
                return super.toString();
        }
    }

    public k40(pd pdVar) {
        this.a = 5;
        this.X = (zk7) pdVar.X;
        xwb xwbVar = (xwb) pdVar.c;
        this.o = xwbVar;
        this.c = (cs9) pdVar.b;
        xwbVar.log("OKRTCSvcFactory", "Is VIDEO HW acceleration enabled ? ".concat(d59.a ^ true ? "yes" : "no"));
        xwbVar.log("OKRTCSvcFactory", "Is Camera2 API enabled ? " + pdVar.a);
        this.b = pdVar.a;
        this.w0 = (Context) pdVar.Y;
        this.Y = new zja(xwbVar);
        this.Z = new nfc(8, xwbVar);
        HardwareVideoEncoderFactory.odklSupportedH264HwCodecPrefixes.clear();
        HardwareVideoEncoderFactory.odklSupportedH264HwCodecPrefixes.addAll((List) pdVar.o);
    }

    public k40(fje fjeVar, w41 w41Var, xwb xwbVar, String str, String str2) {
        this.a = 3;
        this.c = fjeVar;
        this.o = w41Var;
        this.X = xwbVar;
        this.Y = str;
        this.w0 = str2;
    }

    public k40(vle vleVar, c9 c9Var, xwb xwbVar, fe1 fe1Var) {
        this.a = 1;
        this.w0 = null;
        this.b = false;
        this.c = vleVar;
        this.o = c9Var;
        this.X = xwbVar;
        this.Z = new ax0(1, this);
        this.Y = fe1Var;
    }

    public k40(va9 va9Var, ou3 ou3Var, t97 t97Var) {
        this.a = 0;
        this.c = va9Var;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.o = hcdVarB;
        this.X = new s0c(hcdVarB);
        this.Y = t97Var;
        boolean z = ((i03) ((f03) t97Var.getValue())).g.getBoolean("app.audio_onboarding_ended", false);
        this.b = z;
        lhd lhdVar = new lhd(3, this);
        this.w0 = lhdVar;
        if (z) {
            return;
        }
        ((nb9) va9Var).e(lhdVar);
        lp.q(ou3Var.getCoroutineContext()).invokeOnCompletion(new l(11, this));
    }

    public k40(WeakReference weakReference) {
        this.a = 2;
        this.c = weakReference;
        this.o = fca.Z;
        this.Z = new ck(6, this);
        this.w0 = new kba(this);
    }
}
