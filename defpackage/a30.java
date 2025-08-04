package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class a30 implements yg7 {
    public final Object X;
    public Object Y;
    public Object Z;
    public boolean a;
    public final Object b;
    public Object c;
    public Object o;
    public Object w0;
    public Object x0;
    public Object y0;

    public a30(v2d v2dVar, dja djaVar, dja djaVar2, dja djaVar3, dja djaVar4, dja djaVar5, dja djaVar6, dja djaVar7, dja djaVar8, boolean z) {
        this.b = v2dVar;
        this.c = djaVar;
        this.o = djaVar2;
        this.X = djaVar3;
        this.Y = djaVar4;
        this.Z = djaVar5;
        this.w0 = djaVar6;
        this.x0 = djaVar7;
        this.y0 = djaVar8;
        this.a = z;
    }

    @Override // defpackage.yg7
    public void a(int i, int i2) {
        hda hdaVar = (hda) this.o;
        if (hdaVar == null) {
            return;
        }
        hdaVar.m(i);
        j9e j9eVarI = hdaVar.i();
        c(j9eVarI, i2);
        hdaVar.b(j9eVarI, i2, hdaVar.b.isEmpty());
        j();
    }

    public ox3 b(final hda hdaVar, ViewPager2 viewPager2, u16 u16Var, i26 i26Var) {
        this.o = hdaVar;
        this.Y = u16Var;
        this.Z = i26Var;
        jt5 jt5Var = new jt5(0, this);
        hdaVar.a(jt5Var);
        this.c = jt5Var;
        final int i = 0;
        s16 s16Var = new s16(this) { // from class: it5
            public final /* synthetic */ a30 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        a30 a30Var = this.b;
                        List list = (List) a30Var.w0;
                        if (list != null) {
                            hdaVar.k();
                            ((mu) a30Var.x0).b(list, null);
                        }
                        a30Var.w0 = null;
                        break;
                    default:
                        a30 a30Var2 = this.b;
                        jt5 jt5Var2 = (jt5) a30Var2.c;
                        if (jt5Var2 != null) {
                            hdaVar.l(jt5Var2);
                        }
                        a30Var2.c = null;
                        a30Var2.o = null;
                        mu muVar = (mu) a30Var2.x0;
                        a30Var2.w0 = muVar.f;
                        muVar.b(null, null);
                        break;
                }
                return jue.a;
            }
        };
        final int i2 = 1;
        s16 s16Var2 = new s16(this) { // from class: it5
            public final /* synthetic */ a30 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        a30 a30Var = this.b;
                        List list = (List) a30Var.w0;
                        if (list != null) {
                            hdaVar.k();
                            ((mu) a30Var.x0).b(list, null);
                        }
                        a30Var.w0 = null;
                        break;
                    default:
                        a30 a30Var2 = this.b;
                        jt5 jt5Var2 = (jt5) a30Var2.c;
                        if (jt5Var2 != null) {
                            hdaVar.l(jt5Var2);
                        }
                        a30Var2.c = null;
                        a30Var2.o = null;
                        mu muVar = (mu) a30Var2.x0;
                        a30Var2.w0 = muVar.f;
                        muVar.b(null, null);
                        break;
                }
                return jue.a;
            }
        };
        ox3 ox3Var = new ox3();
        ox3Var.d = hdaVar;
        ox3Var.e = viewPager2;
        ox3Var.a = true;
        ox3Var.b = false;
        ox3Var.f = s16Var;
        ox3Var.g = s16Var2;
        return ox3Var;
    }

    public void c(j9e j9eVar, int i) {
        View view = j9eVar.e;
        gda gdaVar = view instanceof gda ? (gda) view : null;
        sz9 sz9Var = (sz9) ((mu) this.x0).f.get(i);
        if (gdaVar != null) {
            gdaVar.setTabItem(sz9Var);
            return;
        }
        hda hdaVar = (hda) this.o;
        if (hdaVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        gda gdaVar2 = new gda(hdaVar.getContext());
        gdaVar2.setIndicatorVisible(this.a);
        gdaVar2.setTabItem(sz9Var);
        j9eVar.e = gdaVar2;
        l9e l9eVar = j9eVar.g;
        if (l9eVar != null) {
            l9eVar.e();
        }
        j9eVar.g.setOnLongClickListener(new d32(this, gdaVar2, sz9Var, 8));
        int iX = a24.X(13 * dh4.c().getDisplayMetrics().density);
        l9e l9eVar2 = j9eVar.g;
        l9eVar2.setPadding(iX, l9eVar2.getPaddingTop(), iX, l9eVar2.getPaddingBottom());
        l9e l9eVar3 = j9eVar.g;
        afa.a(l9eVar3, new re(23, l9eVar3, this));
    }

    @Override // defpackage.yg7
    public void d(int i, int i2) {
        hda hdaVar = (hda) this.o;
        if (hdaVar == null) {
            return;
        }
        int i3 = i2 + i;
        while (i < i3) {
            j9e j9eVarI = hdaVar.i();
            c(j9eVarI, i);
            hdaVar.b(j9eVarI, i, hdaVar.b.isEmpty());
            i++;
        }
        j();
    }

    @Override // defpackage.yg7
    public void e(int i, int i2) {
        hda hdaVar = (hda) this.o;
        if (hdaVar == null) {
            return;
        }
        if (i == 0 && i2 == hdaVar.getTabCount()) {
            hdaVar.k();
            return;
        }
        int i3 = i2 + i;
        while (i < i3) {
            hdaVar.m(i);
            i++;
        }
        j();
    }

    @Override // defpackage.yg7
    public void f(int i, int i2, Object obj) {
        hda hdaVar = (hda) this.o;
        if (hdaVar == null) {
            return;
        }
        int i3 = i2 + i;
        while (i < i3) {
            j9e j9eVarH = hdaVar.h(i);
            if (j9eVarH != null) {
                sz9 sz9Var = (sz9) ((mu) this.x0).f.get(i);
                View view = j9eVarH.e;
                gda gdaVar = view instanceof gda ? (gda) view : null;
                if (gdaVar != null) {
                    gdaVar.setTabItem(sz9Var);
                }
            }
            i++;
        }
        j();
    }

    public void g(w20 w20Var) {
        h9c h9cVar;
        boolean z;
        npe npeVar;
        if (!this.a || w20Var.equals((w20) this.w0)) {
            return;
        }
        this.w0 = w20Var;
        c54 c54Var = (c54) ((r34) this.c).b;
        c54Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = c54Var.i0;
        if (looper != looperMyLooper) {
            throw new IllegalStateException(c3d.i("Current looper (", looperMyLooper == null ? "null" : looperMyLooper.getThread().getName(), ") is not the playback looper (", looper == null ? "null" : looper.getThread().getName(), ")"));
        }
        if (w20Var.equals(c54Var.x)) {
            return;
        }
        c54Var.x = w20Var;
        lhd lhdVar = c54Var.s;
        if (lhdVar != null) {
            m28 m28Var = (m28) lhdVar.b;
            synchronized (m28Var.a) {
                h9cVar = m28Var.F0;
            }
            if (h9cVar != null) {
                bc4 bc4Var = (bc4) h9cVar;
                synchronized (bc4Var.c) {
                    z = bc4Var.g.w0;
                }
                if (!z || (npeVar = bc4Var.a) == null) {
                    return;
                }
                ((z45) npeVar).w0.f(26);
            }
        }
    }

    public void h(AudioDeviceInfo audioDeviceInfo) {
        i30 i30Var = (i30) this.x0;
        if (oze.a(audioDeviceInfo, i30Var == null ? null : i30Var.a)) {
            return;
        }
        i30 i30Var2 = audioDeviceInfo != null ? new i30(audioDeviceInfo) : null;
        this.x0 = i30Var2;
        g(w20.b((Context) this.b, (k20) this.y0, i30Var2));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.CharSequence, pz9] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(java.util.List r24) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a30.i(java.util.List):void");
    }

    public void j() {
        hda hdaVar = (hda) this.o;
        if (hdaVar == null) {
            return;
        }
        int tabCount = hdaVar.getTabCount();
        mu muVar = (mu) this.x0;
        if (muVar.f.isEmpty() || tabCount == 0) {
            return;
        }
        int i = tabCount - 1;
        Iterator it = muVar.f.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((sz9) it.next()).c == 1) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 <= i) {
            i = i2;
        }
        if (i < 0 || i == hdaVar.getSelectedTabPosition()) {
            return;
        }
        hdaVar.o(hdaVar.h(i), true);
    }

    public a30(ExecutorService executorService, int i) {
        boolean z = (i & 1) != 0;
        executorService = (i & 2) != 0 ? tp2.a.c().a() : executorService;
        xr7 xr7VarB = tp2.a.b();
        this.a = z;
        this.b = xr7VarB;
        this.X = new jc9();
        this.x0 = new mu(this, new qe4(executorService, 4, new w04(6)));
    }

    public a30(Context context, r34 r34Var, k20 k20Var, i30 i30Var) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = r34Var;
        this.y0 = k20Var;
        this.x0 = i30Var;
        Handler handlerP = oze.p(null);
        this.o = handlerP;
        int i = oze.a;
        this.X = i >= 23 ? new y20(this) : null;
        this.Y = i >= 21 ? new an(1, this) : null;
        w20 w20Var = w20.c;
        String str = oze.c;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.Z = uriFor != null ? new z20(this, handlerP, applicationContext.getContentResolver(), uriFor) : null;
    }
}
