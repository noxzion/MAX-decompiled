package defpackage;

import android.text.Spanned;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class fj {
    public final AtomicReference a = new AtomicReference(bqc.b);
    public final HashMap b;

    static {
        m7c.a(fj.class).b();
    }

    public fj() {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.b = new HashMap();
    }

    public final List a(CharSequence charSequence) {
        if ((charSequence instanceof Spanned) && charSequence.length() != 0) {
            HashMap map = this.b;
            if (!map.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                int length = charSequence.length();
                Object[] spans = null;
                try {
                    Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
                    if (spanned != null) {
                        spans = spanned.getSpans(0, length, ite.class);
                    }
                } catch (Throwable unused) {
                }
                ite[] iteVarArr = (ite[]) spans;
                if (iteVarArr != null) {
                    for (ite iteVar : iteVarArr) {
                        try {
                            hr1.r(map.get(charSequence.subSequence(((Spanned) charSequence).getSpanStart(iteVar), ((Spanned) charSequence).getSpanEnd(iteVar)).toString()));
                        } catch (Throwable unused2) {
                        }
                    }
                }
                return o23.m0(arrayList, new zo4(7));
            }
        }
        return hw4.a;
    }
}
