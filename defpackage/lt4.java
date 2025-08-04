package defpackage;

import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;

/* loaded from: classes.dex */
public final class lt4 {
    public final Object a;
    public volatile Object b;
    public volatile Object c;

    public /* synthetic */ lt4(Object obj) {
        this.a = obj;
    }

    public void a() {
        String strH0;
        az3 az3Var;
        kj kjVar = (kj) this.a;
        xwb xwbVar = (xwb) kjVar.a.b;
        Integer num = kjVar.c;
        if (((Integer) this.b) != null) {
            iu7.f(16);
            String string = Long.toString(r3.intValue() & 4294967295L, 16);
            strH0 = h0e.h0(string, string.length() > 6 ? 8 : 6, '0');
        } else {
            strH0 = null;
        }
        az3 az3Var2 = ((kj) this.a).d;
        Boolean boolValueOf = az3Var2 != null ? Boolean.valueOf(az3Var2.b()) : null;
        xwbVar.log("AniSend", kjVar + ": isReady: v=" + num + " bgColor=" + strH0 + "} connected=" + boolValueOf + " senderThread=" + ((kj) this.a).e);
        Integer num2 = ((kj) this.a).c;
        if (num2 == null) {
            return;
        }
        if (num2.intValue() != 1 && (((Integer) this.b) == null || ((kj) this.a).e == null || (az3Var = ((kj) this.a).d) == null || !az3Var.b())) {
            return;
        }
        ((kj) this.a).g = null;
        Integer num3 = (Integer) this.b;
        if (num3 != null) {
            ((kj) this.a).c(num3.intValue());
        }
        if (((Double[]) this.c) != null) {
            kj kjVar2 = (kj) this.a;
            lt4 lt4Var = kjVar2.g;
            Integer num4 = kjVar2.c;
            if (lt4Var != null) {
                lt4Var.c = null;
                return;
            }
            if (num4 != null) {
                throw null;
            }
            IllegalStateException illegalStateException = new IllegalStateException("AnimojiSender has neither version nor startup data");
            xwb xwbVar2 = (xwb) kjVar2.a.b;
            String message = illegalStateException.getMessage();
            if (message == null) {
                message = "animoji error";
            }
            xwbVar2.reportException("AniSend", message, illegalStateException);
            lt4 lt4Var2 = new lt4(kjVar2);
            lt4Var2.c = null;
            kjVar2.g = lt4Var2;
        }
    }

    public void b(jh7 jh7Var) {
        ((yf6) this.a).execute(new mzf(this, 0, jh7Var));
    }

    public CharSequence c(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        vue vueVar;
        ite[] iteVarArr;
        te teVar = (te) this.b;
        teVar.getClass();
        boolean z2 = charSequence instanceof amd;
        if (z2) {
            ((amd) charSequence).a();
        }
        if (z2) {
            vueVar = new vue((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    vueVar = new vue((Spannable) charSequence);
                } else if (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, ite.class) > i2) {
                    vueVar = null;
                } else {
                    vueVar = new vue();
                    vueVar.a = false;
                    vueVar.b = new SpannableString(charSequence);
                }
            } finally {
                if (z2) {
                    ((amd) charSequence).b();
                }
            }
        }
        if (vueVar != null && (iteVarArr = (ite[]) vueVar.b.getSpans(i, i2, ite.class)) != null && iteVarArr.length > 0) {
            for (ite iteVar : iteVarArr) {
                int spanStart = vueVar.b.getSpanStart(iteVar);
                int spanEnd = vueVar.b.getSpanEnd(iteVar);
                if (spanStart != i2) {
                    vueVar.removeSpan(iteVar);
                }
                i = Math.min(spanStart, i);
                i2 = Math.max(spanEnd, i2);
            }
        }
        if (i != i2 && i < charSequence.length()) {
            if (i3 != Integer.MAX_VALUE && vueVar != null) {
                i3 -= ((ite[]) vueVar.b.getSpans(0, vueVar.b.length(), ite.class)).length;
            }
            vue vueVar2 = (vue) teVar.c(charSequence, i, i2, i3, z, new otf(vueVar, (qr4) teVar.b));
            if (vueVar2 != null) {
                Spannable spannable = vueVar2.b;
                if (z2) {
                    ((amd) charSequence).b();
                }
                return spannable;
            }
            if (!z2) {
                return charSequence;
            }
        } else if (!z2) {
            return charSequence;
        }
        return charSequence;
    }

    public lt4(Looper looper, ta6 ta6Var, String str) {
        this.a = new yf6(looper);
        this.b = ta6Var;
        a24.k(str);
        this.c = new ih7(ta6Var, str);
    }
}
