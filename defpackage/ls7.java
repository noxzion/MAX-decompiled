package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import one.me.sdk.richvector.EnhancedAnimatedVectorDrawable;

/* loaded from: classes2.dex */
public final class ls7 extends taf {
    public static final m0a A0;
    public static final m0a x0 = new m0a(l6a.a, new k0a(j6a.c), k6a.g, ":contact-list", k6a.f);
    public static final m0a y0 = new m0a(vtb.oneme_main_calls_title, new k0a(j6a.a), k6a.c, ":call-list", k6a.b);
    public static final m0a z0;
    public final grd X;
    public final t0c Y;
    public final hy5 Z;
    public final ip b;
    public final List c;
    public m0a o;
    public final pj5 w0;

    static {
        final int i = 0;
        z0 = new m0a(vtb.oneme_main_chats_title, new j0a(new k26() { // from class: ks7
            @Override // defpackage.k26
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2;
                int i3;
                ImageView imageView = (ImageView) obj;
                Boolean bool = (Boolean) obj2;
                switch (i) {
                    case 0:
                        boolean zBooleanValue = bool.booleanValue();
                        pda pdaVar = (pda) obj3;
                        Drawable drawable = imageView.getDrawable();
                        EnhancedAnimatedVectorDrawable enhancedAnimatedVectorDrawable = drawable instanceof EnhancedAnimatedVectorDrawable ? (EnhancedAnimatedVectorDrawable) drawable : null;
                        if (enhancedAnimatedVectorDrawable != null) {
                            xs7.P(enhancedAnimatedVectorDrawable, "left_dot", pdaVar.b().g);
                            xs7.P(enhancedAnimatedVectorDrawable, "middle_dot", pdaVar.b().g);
                            xs7.P(enhancedAnimatedVectorDrawable, "right_dot", pdaVar.b().g);
                            if (zBooleanValue) {
                                pdaVar.getIcon().a.a.getClass();
                                i2 = -16745729;
                            } else {
                                i2 = pdaVar.getIcon().a.a.a;
                            }
                            xs7.P(enhancedAnimatedVectorDrawable, "shape", i2);
                        }
                        break;
                    default:
                        boolean zBooleanValue2 = bool.booleanValue();
                        pda pdaVar2 = (pda) obj3;
                        Drawable drawable2 = imageView.getDrawable();
                        EnhancedAnimatedVectorDrawable enhancedAnimatedVectorDrawable2 = drawable2 instanceof EnhancedAnimatedVectorDrawable ? (EnhancedAnimatedVectorDrawable) drawable2 : null;
                        if (enhancedAnimatedVectorDrawable2 != null) {
                            xs7.P(enhancedAnimatedVectorDrawable2, "cutout", pdaVar2.b().g);
                            if (zBooleanValue2) {
                                pdaVar2.getIcon().a.a.getClass();
                                i3 = -16745729;
                            } else {
                                i3 = pdaVar2.getIcon().a.a.a;
                            }
                            xs7.P(enhancedAnimatedVectorDrawable2, "gear", i3);
                        }
                        break;
                }
                return jue.a;
            }
        }, new xz6(10)), k6a.e, ":chat-list", k6a.d);
        final int i2 = 1;
        A0 = new m0a(vtb.oneme_main_settings_title, new j0a(new k26() { // from class: ks7
            @Override // defpackage.k26
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i22;
                int i3;
                ImageView imageView = (ImageView) obj;
                Boolean bool = (Boolean) obj2;
                switch (i2) {
                    case 0:
                        boolean zBooleanValue = bool.booleanValue();
                        pda pdaVar = (pda) obj3;
                        Drawable drawable = imageView.getDrawable();
                        EnhancedAnimatedVectorDrawable enhancedAnimatedVectorDrawable = drawable instanceof EnhancedAnimatedVectorDrawable ? (EnhancedAnimatedVectorDrawable) drawable : null;
                        if (enhancedAnimatedVectorDrawable != null) {
                            xs7.P(enhancedAnimatedVectorDrawable, "left_dot", pdaVar.b().g);
                            xs7.P(enhancedAnimatedVectorDrawable, "middle_dot", pdaVar.b().g);
                            xs7.P(enhancedAnimatedVectorDrawable, "right_dot", pdaVar.b().g);
                            if (zBooleanValue) {
                                pdaVar.getIcon().a.a.getClass();
                                i22 = -16745729;
                            } else {
                                i22 = pdaVar.getIcon().a.a.a;
                            }
                            xs7.P(enhancedAnimatedVectorDrawable, "shape", i22);
                        }
                        break;
                    default:
                        boolean zBooleanValue2 = bool.booleanValue();
                        pda pdaVar2 = (pda) obj3;
                        Drawable drawable2 = imageView.getDrawable();
                        EnhancedAnimatedVectorDrawable enhancedAnimatedVectorDrawable2 = drawable2 instanceof EnhancedAnimatedVectorDrawable ? (EnhancedAnimatedVectorDrawable) drawable2 : null;
                        if (enhancedAnimatedVectorDrawable2 != null) {
                            xs7.P(enhancedAnimatedVectorDrawable2, "cutout", pdaVar2.b().g);
                            if (zBooleanValue2) {
                                pdaVar2.getIcon().a.a.getClass();
                                i3 = -16745729;
                            } else {
                                i3 = pdaVar2.getIcon().a.a.a;
                            }
                            xs7.P(enhancedAnimatedVectorDrawable2, "gear", i3);
                        }
                        break;
                }
                return jue.a;
            }
        }, new xz6(11)), k6a.j, ":settings", k6a.i);
    }

    public ls7(kp kpVar, qp0 qp0Var, String str) {
        Object next;
        this.b = kpVar;
        m0a m0aVar = x0;
        m0a m0aVar2 = y0;
        m0a m0aVar3 = z0;
        List listB = p23.B(m0aVar, m0aVar2, m0aVar3, A0);
        this.c = listB;
        this.o = m0aVar3;
        grd grdVarA = hrd.a(Boolean.valueOf(kpVar.c("app.messages.calls.menu.item", true)));
        this.X = grdVarA;
        this.Y = new t0c(grdVarA);
        this.Z = new hy5(14, this);
        this.w0 = qp0Var.c;
        Iterator it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (hhd.f(((m0a) next).d, str)) {
                    break;
                }
            }
        }
        m0a m0aVar4 = (m0a) next;
        this.o = m0aVar4 != null ? m0aVar4 : m0aVar3;
        ip ipVar = this.b;
        final hy5 hy5Var = this.Z;
        final kp kpVar2 = (kp) ipVar;
        kpVar2.getClass();
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: jp
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                kp kpVar3 = kpVar2;
                kpVar3.getClass();
                if (str2 != null && str2.equals("app.messages.calls.menu.item")) {
                    ((ls7) hy5Var.b).X.m(null, Boolean.valueOf(kpVar3.c("app.messages.calls.menu.item", true)));
                }
            }
        };
        kpVar2.l.put(hy5Var, onSharedPreferenceChangeListener);
        kpVar2.g.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // defpackage.taf
    public final void p() {
        kp kpVar = (kp) this.b;
        x97 x97Var = kpVar.g;
        WeakHashMap weakHashMap = kpVar.l;
        hy5 hy5Var = this.Z;
        x97Var.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) weakHashMap.get(hy5Var));
        weakHashMap.remove(hy5Var);
    }
}
