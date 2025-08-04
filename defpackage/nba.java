package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class nba {
    public static mba b;
    public static mba c;
    public static final Handler a = new Handler(Looper.getMainLooper(), new lba());
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static void a(mba mbaVar, jba jbaVar) {
        WeakReference weakReference;
        kba kbaVar;
        if (mbaVar == null || (weakReference = mbaVar.b) == null || (kbaVar = (kba) weakReference.get()) == null) {
            return;
        }
        a.removeCallbacksAndMessages(kbaVar);
        kbaVar.a.d(jbaVar);
    }

    public static void b(kba kbaVar, jba jbaVar) {
        AtomicBoolean atomicBoolean = d;
        if (atomicBoolean.compareAndSet(false, true)) {
            atomicBoolean.set(false);
            mba mbaVar = b;
            if (mbaVar != null ? hhd.f(mbaVar.b.get(), kbaVar) : false) {
                a(b, jbaVar);
                return;
            }
            mba mbaVar2 = c;
            if (mbaVar2 != null ? hhd.f(mbaVar2.b.get(), kbaVar) : false) {
                a(c, jbaVar);
            }
        }
    }

    public static void c(mba mbaVar) {
        tba tbaVar;
        if (hhd.f(mbaVar != null ? mbaVar.a : null, qba.b)) {
            return;
        }
        Handler handler = a;
        handler.removeCallbacksAndMessages(mbaVar);
        if (mbaVar == null || (tbaVar = mbaVar.a) == null) {
            tbaVar = rba.b;
        }
        handler.sendMessageDelayed(Message.obtain(handler, 0, mbaVar), tbaVar.a);
    }

    public static void d() {
        kba kbaVar;
        hca hcaVar;
        int i = 20;
        mba mbaVar = c;
        if (mbaVar != null) {
            b = mbaVar;
            b7e b7eVar = null;
            c = null;
            WeakReference weakReference = mbaVar.b;
            if (weakReference == null || (kbaVar = (kba) weakReference.get()) == null) {
                b = null;
                return;
            }
            k40 k40Var = kbaVar.a;
            b7e b7eVar2 = (b7e) k40Var.X;
            if (b7eVar2 != null) {
                b7eVar2.d();
            } else {
                WeakReference weakReference2 = (WeakReference) k40Var.c;
                if (b7eVar2 == null) {
                    ViewGroup viewGroup = (ViewGroup) weakReference2.get();
                    Context context = viewGroup != null ? viewGroup.getContext() : null;
                    if (context != null) {
                        fca fcaVar = (fca) k40Var.o;
                        ViewGroup viewGroup2 = (ViewGroup) weakReference2.get();
                        Context context2 = viewGroup2 != null ? viewGroup2.getContext() : null;
                        if (context2 == null) {
                            hcaVar = null;
                        } else {
                            hcaVar = new hca(context2, null);
                            hcaVar.setTitle(fcaVar.b);
                            hcaVar.setCaption(fcaVar.c);
                            hcaVar.setLeftElement(fcaVar.a);
                            eca ecaVar = fcaVar.o;
                            hcaVar.setRightElement(ecaVar);
                            if (ecaVar instanceof cca) {
                                hcaVar.setRightBtnAction$snackbar_release(null);
                            } else {
                                hcaVar.setRightBtnAction$snackbar_release(new eu5(i, k40Var));
                            }
                        }
                        if (hcaVar != null) {
                            b7eVar = new b7e(context);
                            l7c l7cVar = new l7c();
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            pba pbaVar = ((fca) k40Var.o).X;
                            int i2 = pbaVar.a;
                            layoutParams.gravity = (i2 & 1) != 0 ? 48 : 80;
                            if ((i2 & 1) != 0) {
                                layoutParams.topMargin = pbaVar.b;
                            } else {
                                layoutParams.bottomMargin = pbaVar.c;
                            }
                            b7eVar.setLayoutParams(layoutParams);
                            if (b7eVar.isAttachedToWindow()) {
                                b7eVar.requestApplyInsets();
                            } else {
                                b7eVar.addOnAttachStateChangeListener(new q40(b7eVar, 6, b7eVar));
                            }
                            int i3 = e87.a;
                            k40Var.b = e87.b(e87.c);
                            w48 w48Var = new w48(k40Var, 15, context);
                            WeakHashMap weakHashMap = eaf.a;
                            t9f.u(b7eVar, w48Var);
                            b7eVar.addView(hcaVar);
                            float f = 12;
                            b7eVar.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(0 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                            b7eVar.setClipToPadding(false);
                            b7eVar.setClipChildren(false);
                            b7eVar.setClipToOutline(false);
                            b7eVar.setElevation(10.0f);
                            b7eVar.setCallback(new j8e(k40Var, l7cVar, hcaVar, b7eVar));
                            l7cVar.a = afa.a(b7eVar, new vp6(20, b7eVar, b7eVar));
                            k40Var.X = b7eVar;
                        }
                    }
                    b7eVar2 = b7eVar;
                }
                if (b7eVar2 != null) {
                    ViewGroup viewGroup3 = (ViewGroup) weakReference2.get();
                    if (viewGroup3 != null) {
                        viewGroup3.addView(b7eVar2);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) weakReference2.get();
                    if (viewGroup4 != null) {
                        viewGroup4.addOnAttachStateChangeListener((ck) k40Var.Z);
                    }
                }
            }
            if (d.compareAndSet(true, false)) {
                mba mbaVar2 = b;
                if (mbaVar2 != null ? hhd.f(mbaVar2.b.get(), (kba) k40Var.w0) : false) {
                    c(b);
                }
            }
        }
    }
}
