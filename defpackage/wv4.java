package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.Spannable;

/* loaded from: classes2.dex */
public final class wv4 implements fu4 {
    public final Context a;
    public final r7e b;
    public final cv4 c;
    public final jj7 d = new jj7(8);
    public final r7e e;
    public final r7e f;

    public wv4(Context context, t97 t97Var) {
        this.a = context;
        final int i = 0;
        this.b = new r7e(new s16(this) { // from class: vv4
            public final /* synthetic */ wv4 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                mv4 mv4Var;
                switch (i) {
                    case 0:
                        try {
                            mv4Var = new mv4(this.b.a.getResources());
                        } catch (Exception unused) {
                            mv4Var = null;
                        }
                        return new ou4(mv4Var);
                    default:
                        wv4 wv4Var = this.b;
                        return new xu4((ou4) wv4Var.b.getValue(), wv4Var.d, wv4Var.c, wv4Var.e);
                }
            }
        });
        this.c = new cv4(context);
        this.e = new r7e(new zu4(this, t97Var, 1));
        final int i2 = 1;
        this.f = new r7e(new s16(this) { // from class: vv4
            public final /* synthetic */ wv4 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                mv4 mv4Var;
                switch (i2) {
                    case 0:
                        try {
                            mv4Var = new mv4(this.b.a.getResources());
                        } catch (Exception unused) {
                            mv4Var = null;
                        }
                        return new ou4(mv4Var);
                    default:
                        wv4 wv4Var = this.b;
                        return new xu4((ou4) wv4Var.b.getValue(), wv4Var.d, wv4Var.c, wv4Var.e);
                }
            }
        });
    }

    @Override // defpackage.fu4
    public final pj5 a() {
        return ((bv4) this.e.getValue()).e;
    }

    @Override // defpackage.fu4
    public final void b(Activity activity) {
        ((bv4) this.e.getValue()).b(activity);
    }

    public final hnd c(String str) {
        nv4 nv4VarA = ((ou4) this.b.getValue()).a(str, 0, str.length());
        if (nv4VarA == null) {
            return null;
        }
        cv4 cv4Var = this.c;
        cv4Var.getClass();
        return new hnd(nv4VarA, a24.X(28 * dh4.c().getDisplayMetrics().density), new it4(this.d, cv4Var, (bv4) this.e.getValue()));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List d(java.lang.CharSequence r14) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wv4.d(java.lang.CharSequence):java.util.List");
    }

    public final Spannable e(int i, CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        int length = charSequence.length();
        xu4 xu4Var = (xu4) this.f.getValue();
        xu4Var.getClass();
        Spannable spannableNewSpannable = charSequence instanceof Spannable ? (Spannable) charSequence : Spannable.Factory.getInstance().newSpannable(charSequence);
        gvf gvfVar = new gvf(spannableNewSpannable);
        int iB = 0;
        while (iB < length) {
            int iS = gvfVar.s(iB);
            xld[] xldVarArr = (xld[]) gvfVar.b;
            xld xldVar = iS < 0 ? null : xldVarArr[iS];
            if (xldVar == null) {
                int iS2 = gvfVar.s(iB);
                int i2 = (iS2 < 0 || iS2 > xldVarArr.length + (-1)) ? -1 : xldVarArr[iS2 + 1].a;
                if (i2 == -1) {
                    i2 = length;
                }
                nv4 nv4VarA = xu4Var.a.a(spannableNewSpannable, iB, i2);
                if (nv4VarA != null) {
                    bv4 bv4Var = (bv4) xu4Var.d.getValue();
                    cv4 cv4Var = xu4Var.c;
                    jj7 jj7Var = xu4Var.b;
                    it4 it4Var = new it4(jj7Var, cv4Var, bv4Var);
                    kr7 kr7Var = (kr7) jj7Var.c;
                    fmd fmdVar = (fmd) kr7Var.c(nv4VarA);
                    if (fmdVar == null) {
                        fmdVar = new fmd(0);
                        kr7Var.d(nv4VarA, fmdVar);
                    }
                    hnd hndVar = (hnd) fmdVar.c(i);
                    if (hndVar == null) {
                        hndVar = new hnd(nv4VarA, i, it4Var);
                        fmdVar.d(i, hndVar);
                    }
                    spannableNewSpannable.setSpan(new yu4(hndVar), iB, nv4VarA.b() + iB, 33);
                    iB += nv4VarA.b();
                } else {
                    iB++;
                }
            } else {
                iB = xldVar.b;
            }
        }
        return spannableNewSpannable;
    }
}
